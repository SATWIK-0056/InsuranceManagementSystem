
package policy;

import customer.Customer;
import exceptions.InvalidPolicyException;

public class HealthPolicy extends Policy {

    private boolean hospitalCoverage;

    public HealthPolicy(String policyNumber, double premium,
                        double coverageAmount, Customer customer,
                        boolean hospitalCoverage)
                        throws InvalidPolicyException {

        super(policyNumber, premium, coverageAmount, customer);

        this.hospitalCoverage = hospitalCoverage;
    }

    public boolean isHospitalCoverage() {
        return hospitalCoverage;
    }

    @Override
    public void calculatePremium() {
        System.out.println("Health Insurance Premium: " + getPremium());
    }

    @Override
    public void displayPolicyDetails() {
        super.displayPolicyDetails();

        System.out.println("Policy Type: Health Insurance");
        System.out.println("Hospital Coverage: " + hospitalCoverage);
    }
}
