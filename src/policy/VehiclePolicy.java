
package policy;

import customer.Customer;
import exceptions.InvalidPolicyException;

public class VehiclePolicy extends Policy {

    private String vehicleType;
    private String registrationNumber;

    // Constructor
    public VehiclePolicy(String policyNumber, double premium,
                         double coverageAmount, Customer customer,
                         String vehicleType, String registrationNumber)
                         throws InvalidPolicyException {

        super(policyNumber, premium, coverageAmount, customer);

        this.vehicleType = vehicleType;
        this.registrationNumber = registrationNumber;
    }

    // Getters
    public String getVehicleType() {
        return vehicleType;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    // Implementing abstract method
    @Override
    public void calculatePremium() {
        System.out.println("Vehicle Insurance Premium: " + getPremium());
    }

    // Overriding display method
    @Override
    public void displayPolicyDetails() {
        super.displayPolicyDetails();

        System.out.println("Policy Type: Vehicle Insurance");
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Registration Number: " + registrationNumber);
    }
}
