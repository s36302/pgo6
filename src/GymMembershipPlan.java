public class GymMembershipPlan extends MembershipPlan implements Freezable {
    private int entriesPerMonth;
    private boolean saunaAccess;

    public GymMembershipPlan(String planCode, String clientName, int month, double baseMonthlyFee, boolean autoRenew, int entriesPerMonth, boolean saunaAccess) {
        super(planCode, clientName, month, baseMonthlyFee, autoRenew);
        this.entriesPerMonth = entriesPerMonth;
        this.saunaAccess = saunaAccess;
    }

    @Override
    public boolean canFreeze() {
        return getMonths() >= 3;
    }

    @Override
    public String getPlanType() {
        return "Gym Membership ";
    }

    @Override
    public double calculateMonthlyNetPrice() {
        double price = getBaseMonthlyFee();
        price += entriesPerMonth*4;
        if (saunaAccess) price += 25;
        if (isAutoRenew()) price -= 10;
        return price;
    }
    @Override
    public String toString() {
        return super.toString() + ", entries=" + entriesPerMonth + ", sauna=" + saunaAccess;
    }
}
