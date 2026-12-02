package club.model;

import java.util.Locale;

public abstract class Membership {
    private static int created;

    private final String id;
    private final String name;
    private final int months;

    public Membership(String name, int months) {
        if (months < 1 || months > 24) {
            throw new InvalidDurationException(
                    "Invalid duration: " + months + " (allowed 1 to 24)");
        }

        created++;
        this.id = String.format(Locale.ROOT, "FC%03d", created);
        this.name = name;
        this.months = months;
    }

    public Membership(String name) {
        this(name, 1);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMonths() {
        return months;
    }

    public abstract String type();

    protected abstract double monthlyFee();

    public double totalFee() {
        return monthlyFee() * months;
    }

    public String receipt() {
        return String.format(
                Locale.ROOT, "%s %s %s %d month(s) Rs. %.2f",
                id, name, type(), months, totalFee());
    }

    public static int getCreated() {
        return created;
    }
}
