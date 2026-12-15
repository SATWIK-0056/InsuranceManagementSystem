
package customer;

import exceptions.InvalidCustomerException;

public class BusinessCustomer extends Customer {

    private String companyName;
    private String gstNumber;

    public BusinessCustomer(int customerId, String name, String email,
                            String companyName, String gstNumber)
                            throws InvalidCustomerException {

        super(customerId, name, email);

        this.companyName = companyName;
        this.gstNumber = gstNumber;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getGstNumber() {
        return gstNumber;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();

        System.out.println("Customer Type: Business");
        System.out.println("Company Name: " + companyName);
        System.out.println("GST Number: " + gstNumber);
    }
}
