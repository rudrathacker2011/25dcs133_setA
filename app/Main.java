package club.app;

import club.model.BasicMembership;
import club.model.Freezable;
import club.model.FreezeLimitException;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {
    public static void main(String[] args) {
        Membership[] memberships = new Membership[4];
        memberships[0] = new BasicMembership("Asha", 3);
        memberships[1] = new BasicMembership("Ravi");
        memberships[2] = new PremiumMembership("Meera", 6);
        memberships[3] = new PremiumMembership("Karan", 12);

        for (Membership m : memberships) {
            System.out.println("Created: " + m.receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        Membership[] freezeTargets = { memberships[2], memberships[2], memberships[3], memberships[0] };
        int[] freezeDays = { 20, 15, 30, 10 };

        for (int i = 0; i < freezeTargets.length; i++) {
            Membership member = freezeTargets[i];
            int days = freezeDays[i];

            if (member instanceof Freezable) {
                Freezable freezable = (Freezable) member;
                try {
                    freezable.freeze(days);
                    System.out.println(member.getName() + ": frozen " + days + " day(s)");
                } catch (FreezeLimitException e) {
                    System.out.println(member.getName() + ": " + e.getMessage());
                }
            } else {
                System.out.println(member.getName() + ": freezing not available for " + member.type());
            }
        }

        double totalFees = 0;
        for (Membership m : memberships) {
            totalFees += m.totalFee();
        }
        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println("Total fees: Rs. " + String.format("%.2f", totalFees));
    }
}
