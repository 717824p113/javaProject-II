package javaProject;
public class ClaimDecision {
	 private String decision;
	    private String reason;

	    public void makeDecision(Claim c, ClaimAssessment ca) {
	        if (c.getPolicy().isActive() && c.getPolicy().isPremiumPaid()) {
	            if (ca.getSeverity() <= 5) {
	                decision = "Approved";
	                c.setStatus("Approved");
	            } else {
	                decision = "Rejected";
	                reason = "High severity case not covered.";
	                c.setStatus("Rejected");
	            }
	        } else {
	            decision = "Rejected";
	            reason = "Inactive policy or unpaid premium.";
	            c.setStatus("Rejected");
	        }
	        System.out.println("Claim Decision: " + decision + 
	                           (reason != null ? " Reason: " + reason : ""));
	    }
}
