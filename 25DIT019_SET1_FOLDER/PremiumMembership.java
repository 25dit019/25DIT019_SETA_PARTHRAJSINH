package club.model;

public class PremiumMembership extends Membership implements Freezable {
    private int frozenDays;

    public PremiumMembership(String name) {
        super(name);
    }

    public PremiumMembership(String name, int months) {
        super(name, months);
    }

    @Override
    public String type() {
        return "PREMIUM";
    }

    @Override
    protected double monthlyFee() {
        return 2500;
    }

    @Override
    public double totalFee() {
        double total = super.totalFee();
        return getMonths() >= 6 ? total * 0.9 : total;
    }

    @Override
    public void freeze(int days) throws FreezeLimitException {
        int daysLeft = MAX_FREEZE_DAYS - frozenDays;
        if (days > daysLeft) {
            throw new FreezeLimitException(
                    "Freeze limit exceeded: only " + daysLeft + " day(s) left");
        }
        frozenDays += days;
    }

    @Override
    public int getFrozenDays() {
        return frozenDays;
    }
}
