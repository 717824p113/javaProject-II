package javaProject;
public class ClaimAssessment {
	 private String report;
	    private int severity; 
	    public ClaimAssessment(String report, int severity) {
	        this.report = report;
	        this.severity = severity;
	    }
	    public int getSeverity() { return severity; }
	    public void assessClaim(Claim c) {
	        c.setStatus("Assessed");
	        System.out.println("Claim assessed with severity: " + severity);
	    }
}
