
package repository;

import java.util.ArrayList;
import java.util.List;

import customer.Customer;

public class CustomerRepository {

    private List<Customer> customers = new ArrayList<>();

    // Add customer
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    // Search customer using ID
    public Customer searchCustomer(int customerId) {

        for (Customer customer : customers) {

            if (customer.getCustomerId() == customerId) {
                return customer;
            }
        }

        return null;
    }

    // Display all customers
    public void displayAllCustomers() {

        if (customers.isEmpty()) {
            System.out.println("No customers found!");
            return;
        }

        for (Customer customer : customers) {
            customer.displayDetails();
            System.out.println("----------------------");
        }
    }
}
