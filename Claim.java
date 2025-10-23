package javaProject;
public class Claim {
	private int claimId;
    private Policy policy;
    private Customer customer;
    private String description;
    private String status;
    public Claim(int claimId, Policy policy, Customer customer, String description) {
        this.claimId = claimId;
        this.policy = policy;
        this.customer = customer;
        this.description = description;
        this.status = "Filed";
    }
    public Policy getPolicy() { return policy; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public void showClaimStatus() {
        System.out.println("Claim ID: " + claimId
        		+ "  Status: " + status);
    }
}
