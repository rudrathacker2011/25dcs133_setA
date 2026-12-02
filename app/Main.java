package club.app;

import club.model.BasicMembership;
import club.model.Freezable;
import club.model.FreezeLimitException;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {
    public static void main(String[] args) {
        Membership[] memberships = {
                new BasicMembership("Asha", 3),
                new BasicMembership("Ravi", 1),
                new PremiumMembership("Meera", 6),
                new PremiumMembership("Karan", 12)
        };

        for (int i = 0; i < memberships.length; i++) {
            System.out.println("Created: " + memberships[i].receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException exception) {
            System.out.println("Rejected: " + exception.getMessage());
        }

        handleFreeze(memberships[2], 20);
        handleFreeze(memberships[2], 15);
        handleFreeze(memberships[3], 30);
        handleFreeze(memberships[0], 10);

        System.out.println("Memberships created: " + Membership.getCreated());

        double totalFees = 0;
        for (int i = 0; i < memberships.length; i++) {
            totalFees += memberships[i].totalFee();
        }
        System.out.printf("Total fees: Rs. %.2f%n", totalFees);
    }

    private static void handleFreeze(Membership membership, int days) {
        if (!(membership instanceof Freezable)) {
            System.out.println(
                    membership.getName() + ": freezing not available for " + membership.type());
            return;
        }

        Freezable freezable = (Freezable) membership;
        try {
            freezable.freeze(days);
            System.out.println(
                    membership.getName() + ": frozen " + days + " day(s)");
        } catch (FreezeLimitException exception) {
            System.out.println(membership.getName() + ": " + exception.getMessage());
        }
    }
}
