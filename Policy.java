package javaProject;
public class Policy {
	 private int policyId;
	    private String type;
	    private boolean active;
	    private boolean premiumPaid;
	    public Policy(int policyId, String type) {
	        this.policyId = policyId;
	        this.type = type;
	        this.active = true;
	        this.premiumPaid = false;
	    }
	    public int getPolicyId() { return policyId; }
	    public boolean isActive() { return active; }
	    public boolean isPremiumPaid() { return premiumPaid; }
	    public void payPremium(double amount) {
	        premiumPaid = true;
	        System.out.println("Policy Amount :" + amount + " received for Policy ID:" + policyId);
	    }
	    public void deactivate() { 
	    	active = false;
	   }
}
