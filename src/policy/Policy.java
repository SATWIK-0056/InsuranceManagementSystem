
package policy;

import customer.Customer;
import exceptions.InvalidPolicyException;

public abstract class Policy {

    private String policyNumber;
    private double premium;
    private double coverageAmount;
    private Customer customer;

    // Constructor
    public Policy(String policyNumber, double premium,
                  double coverageAmount, Customer customer)
                  throws InvalidPolicyException {

        if (policyNumber == null || !policyNumber.matches("\\d+")) {
            throw new InvalidPolicyException(
                "Policy number must contain digits only"
            );
        }

        if (premium <= 0) {
            throw new InvalidPolicyException(
                "Premium must be greater than zero"
            );
        }

        if (coverageAmount <= 0) {
            throw new InvalidPolicyException(
                "Coverage amount must be greater than zero"
            );
        }

        if (customer == null) {
            throw new InvalidPolicyException(
                "Policy must have a valid customer"
            );
        }

        this.policyNumber = policyNumber;
        this.premium = premium;
        this.coverageAmount = coverageAmount;
        this.customer = customer;
    }

    // Getters
    public String getPolicyNumber() {
        return policyNumber;
    }

    public double getPremium() {
        return premium;
    }

    public double getCoverageAmount() {
        return coverageAmount;
    }

    public Customer getCustomer() {
        return customer;
    }

    // Abstract method
    public abstract void calculatePremium();

    // Display policy details
    public void displayPolicyDetails() {
        System.out.println("Policy Number: " + policyNumber);
        System.out.println("Premium: " + premium);
        System.out.println("Coverage Amount: " + coverageAmount);
    }
}
