import java.io.Serializable;

public abstract class MembershipPlan implements Billable {
    private String planCode;
    private String clientName;
    private int months;
    private double baseMonthlyFee;
    private boolean autoRenew;

    public MembershipPlan(String planCode, String clientName, int month, double baseMonthlyFee, boolean autoRenew) {
        this.planCode = planCode;
        this.clientName = clientName;
        this.months = months;
        this.baseMonthlyFee = baseMonthlyFee;
        this.autoRenew = autoRenew;
    }

    public String getPlanCode() {return planCode;}
    public String getClientName() {return clientName;}
    public int getMonths() {return months;}
    public double getBaseMonthlyFee() {return baseMonthlyFee;}
    public boolean isAutoRenew() {return autoRenew;}

    public abstract String getPlanType();
    public abstract double calculateMonthlyNetPrice();

    @Override
    public double calculateMonthlyGrossPrice() {
        return calculateMonthlyNetPrice() * 1.23; // 23% VAT
    }
    public double calculateTotalNetPrice(){
        return calculateMonthlyNetPrice()* months;
    }
    public final void printSummary(){

        System.out.println("Plan: " + getPlanType() + " | Code: " + planCode);
        System.out.println("Client: " + clientName + " | Months: " + months);
        System.out.printf("Monthly net: %.2f | Monthly gross: %.2f%n",
                calculateMonthlyNetPrice(), calculateMonthlyGrossPrice());
        System.out.printf("Total contract net: %.2f%n", calculateTotalNetPrice());
    }
    @Override
    public String toString(){
        return "MembershipPlan[" + planCode + ", " + clientName + ", months=" + months + "]";
    }
}
