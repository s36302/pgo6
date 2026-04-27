public class GymMembershipPlan extends MembershipPlan implements Freezable {
    private int entriesPerMonth;
    private boolean saunaAccess;
    public GymMembershipPlan(String planCode, String clientName, int month, double baseMonthlyFee, boolean autoRenew) {
        super(planCode, clientName, month, baseMonthlyFee, autoRenew);
    }

    @Override
    public boolean canFreeze() {
        return false;
    }

    @Override
    public String getPlanType() {
        return "";
    }

    @Override
    public double calculateMonthlyNetPrice() {
        return 0;
    }
}
