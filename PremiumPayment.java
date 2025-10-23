package javaProject;
public class PremiumPayment {
    private double amount;
    private String date;
    public PremiumPayment(double amount, String date) {
        this.amount = amount;
        this.date = date;
    }
    public void makePayment(Policy p) {
        p.payPremium(amount);
    }
}
