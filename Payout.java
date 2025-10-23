package javaProject;
public class Payout {
	private double amount;
    private String date;
    public Payout(double amount, String date) {
        this.amount = amount;
        this.date = date;
    }
    public void processPayout(Claim c) {
        if ("Approved".equals(c.getStatus())) {
            System.out.println("Payout : Rs." + amount + " processed Date :  " + date);
        } else {
            System.out.println("No payout. Claim not approved.");
        }
}
}
