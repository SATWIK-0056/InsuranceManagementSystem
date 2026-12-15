
package customer;

import exceptions.InvalidCustomerException;

public class Customer {

    private int customerId;
    private String name;
    private String email;

    // Constructor
    public Customer(int customerId, String name, String email)
            throws InvalidCustomerException {

        if (customerId <= 0) {
            throw new InvalidCustomerException(
                "Customer ID must be greater than zero"
            );
        }

        if (name == null || name.trim().isEmpty()) {
            throw new InvalidCustomerException(
                "Customer name cannot be empty"
            );
        }

        if (email == null || !email.contains("@")) {
            throw new InvalidCustomerException(
                "Please enter a valid email"
            );
        }

        this.customerId = customerId;
        this.name = name;
        this.email = email;
    }

    // Getters
    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    // Display customer details
    public void displayDetails() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
    }
}
