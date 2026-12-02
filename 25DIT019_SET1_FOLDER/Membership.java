package club.model;

import java.util.Locale;

public abstract class Membership {
    private static int created;

    private final String id;
    private final String name;
    private final int months;

    public Membership(String name) {
        this(name, 1);
    }

    public Membership(String name, int months) {
        if (months < 1 || months > 24) {
            throw new InvalidDurationException(
                    "Invalid duration: " + months + " (allowed 1 to 24)");
        }

        this.name = name;
        this.months = months;
        created++;
        this.id = String.format("FC%03d", created);
    }

    public abstract String type();

    protected abstract double monthlyFee();

    public double totalFee() {
        return monthlyFee() * months;
    }

    public String receipt() {
        return id + " " + name + " " + type() + " " + months
                + " month(s) Rs. " + String.format(Locale.ROOT, "%.2f", totalFee());
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    protected int getMonths() {
        return months;
    }

    public static int getCreated() {
        return created;
    }
}
