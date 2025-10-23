package javaProject;
import java.util.ArrayList;
import java.util.List;
public class Customer {
	private int customerId;
    private String name;
    private String contact;
    private List<Policy> policies = new ArrayList<>();
    public Customer(int customerId, String name, String contact) {
        this.customerId = customerId;
        this.name = name;
        this.contact = contact;
    }
    public int getCustomerId() { return customerId; }
    public String getName() { return name; }

    public void addPolicy(Policy p) {
        policies.add(p);
    }
    public void showDetails() {
        System.out.println("Customer ID: " + customerId + ", Name: " + name + ", Contact: " + contact);
    }
}

