
package customer;

import exceptions.InvalidCustomerException;

public class IndividualCustomer extends Customer {

    private String phoneNumber;

    public IndividualCustomer(int customerId, String name, String email,
                              String phoneNumber) throws InvalidCustomerException {

        super(customerId, name, email);

        this.phoneNumber = phoneNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();

        System.out.println("Customer Type: Individual");
        System.out.println("Phone Number: " + phoneNumber);
    }
}
