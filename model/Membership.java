package club.model;

public abstract class Membership {
    private String id;
    private String name;
    private int months;
    private static int counter = 0;

    protected Membership(String name, int months) {
        if (months < 1 || months > 24) {
            throw new InvalidDurationException("Invalid duration: " + months + " (allowed 1 to 24)");
        }
        counter++;
        this.id = String.format("FC%03d", counter);
        this.name = name;
        this.months = months;
    }

    protected Membership(String name) {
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
        return String.format("%s %s %s %d month(s) Rs. %.2f", id, name, type(), months, totalFee());
    }

    public static int getCreated() {
        return counter;
    }
}
