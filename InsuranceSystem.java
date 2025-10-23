package javaProject;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class InsuranceSystem {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        Map<Integer, Customer> customers = new HashMap<>();
	        Map<Integer, Policy> policies = new HashMap<>();
	        Map<Integer, Claim> claims = new HashMap<>();
	        int choice;
	        do {
	            System.out.println("\n--- Insurance Management System ---");
	            System.out.println("1. Add Customer");
	            System.out.println("2. Create Policy");
	            System.out.println("3. Record Premium");
	            System.out.println("4. File Claim");
	            System.out.println("5. Assess Claim");
	            System.out.println("6. Decide Claim");
	            System.out.println("7. Process Payout");
	            System.out.println("8. Exit");
	            System.out.print("Enter choice: ");
	            choice = sc.nextInt();
	            switch (choice) {
	                case 1:
	                    System.out.print("Enter ID, Name, Contact: ");
	                    int id = sc.nextInt();
	                    String name = sc.next();
	                    String contact = sc.next();
	                    customers.put(id, new Customer(id, name, contact));
	                    System.out.println("Customer added!");
	                    break;
	                case 2:
	                    System.out.print("Enter Policy ID, Type: ");
	                    int pid = sc.nextInt();
	                    String type = sc.next();
	                    Policy p = new Policy(pid, type);
	                    policies.put(pid, p);
	                    System.out.println("Policy created!");
	                    break;
	                case 3:
	                    System.out.print("Enter Policy ID, Amount, Date: ");
	                    int pidp = sc.nextInt();
	                    double amt = sc.nextDouble();
	                    String date = sc.next();
	                    new PremiumPayment(amt, date).makePayment(policies.get(pidp));
	                    break;
	                case 4:
	                    System.out.print("Enter Claim ID, Policy ID, Customer ID, Description: ");
	                    int cid = sc.nextInt();
	                    int polid = sc.nextInt();
	                    int custid = sc.nextInt();
	                    String desc = sc.next();
	                    Claim cl = new Claim(cid, policies.get(polid), customers.get(custid), desc);
	                    claims.put(cid, cl);
	                    System.out.println("Claim filed!");
	                    break;
	                case 5:
	                    System.out.print("Enter Claim ID, Severity (1-10): ");
	                    int caid = sc.nextInt();
	                    int sev = sc.nextInt();
	                    ClaimAssessment ca = new ClaimAssessment("Auto-generated report", sev);
	                    ca.assessClaim(claims.get(caid));
	                    break;
	                case 6:
	                    System.out.print("Enter Claim ID: ");
	                    int decId = sc.nextInt();
	                    ClaimDecision cd = new ClaimDecision();
	                    cd.makeDecision(claims.get(decId), new ClaimAssessment("Review", 3));
	                    break;
	                case 7:
	                    System.out.print("Enter Claim ID, Payout Amount, Date: ");
	                    int payId = sc.nextInt();
	                    double payAmt = sc.nextDouble();
	                    String payDate = sc.next();
	                    new Payout(payAmt, payDate).processPayout(claims.get(payId));
	                    break;
	                case 8:
	                    System.out.println("Exiting system...");
	                    break;
	                default:
	                    System.out.println("Invalid choice!");
	            }
	        } while (choice != 8);
	        sc.close();
	    }
}
