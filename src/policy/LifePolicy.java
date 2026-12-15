
package policy;

import customer.Customer;
import exceptions.InvalidPolicyException;

public class LifePolicy extends Policy {

    private int policyTerm;

    // Constructor
    public LifePolicy(String policyNumber, double premium,
                      double coverageAmount, Customer customer,
                      int policyTerm) throws InvalidPolicyException {

        super(policyNumber, premium, coverageAmount, customer);

        this.policyTerm = policyTerm;
    }

    // Getter
    public int getPolicyTerm() {
        return policyTerm;
    }

    // Implementing abstract method
    @Override
    public void calculatePremium() {
        System.out.println("Life Insurance Premium: " + getPremium());
    }

    // Overriding display method
    @Override
    public void displayPolicyDetails() {
        super.displayPolicyDetails();

        System.out.println("Policy Type: Life Insurance");
        System.out.println("Policy Term: " + policyTerm + " years");
    }
}
