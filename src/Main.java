
// Insurance Management System - Git Practice

import java.util.Scanner;

import customer.Customer;
import customer.IndividualCustomer;
import customer.BusinessCustomer;

import policy.Policy;
import policy.HealthPolicy;
import policy.LifePolicy;
import policy.VehiclePolicy;

import repository.CustomerRepository;

import exceptions.InvalidCustomerException;
import exceptions.InvalidPolicyException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create Customer Repository
        CustomerRepository customerRepository = new CustomerRepository();

        try {

            System.out.println("===== INSURANCE MANAGEMENT SYSTEM =====");

            // 1. Select Customer Type

            System.out.println("\nSelect Customer Type:");
            System.out.println("1. Individual Customer");
            System.out.println("2. Business Customer");

            System.out.print("Enter your choice: ");
            int customerChoice = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Customer ID: ");
            int customerId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            Customer customer;

            if (customerChoice == 1) {

                System.out.print("Enter Phone Number: ");
                String phone = sc.nextLine();

                customer = new IndividualCustomer(
                    customerId, name, email, phone
                );

            } else if (customerChoice == 2) {

                System.out.print("Enter Company Name: ");
                String companyName = sc.nextLine();

                System.out.print("Enter GST Number: ");
                String gstNumber = sc.nextLine();

                customer = new BusinessCustomer(
                    customerId, name, email,
                    companyName, gstNumber
                );

            } else {

                System.out.println("Invalid customer choice!");
                return;
            }

            System.out.println("\nCustomer created successfully!");

            // 2. Add Customer to Repository

            customerRepository.addCustomer(customer);

            System.out.println("Customer added to repository successfully!");

            // 3. Select Policy Type

            System.out.println("\nSelect Policy Type:");
            System.out.println("1. Health Insurance");
            System.out.println("2. Life Insurance");
            System.out.println("3. Vehicle Insurance");

            System.out.print("Enter your choice: ");
            int policyChoice = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Policy Number (digits only): ");
            String policyNumber = sc.nextLine();

            System.out.print("Enter Premium: ");
            double premium = sc.nextDouble();

            System.out.print("Enter Coverage Amount: ");
            double coverage = sc.nextDouble();

            Policy policy;

            if (policyChoice == 1) {

                System.out.print("Hospital Coverage (true/false): ");
                boolean hospitalCoverage = sc.nextBoolean();

                policy = new HealthPolicy(
                    policyNumber, premium, coverage,
                    customer,
                    hospitalCoverage
                );

            } else if (policyChoice == 2) {

                System.out.print("Enter Policy Term (years): ");
                int term = sc.nextInt();

                policy = new LifePolicy(
                    policyNumber, premium, coverage,
                    customer,
                    term
                );

            } else if (policyChoice == 3) {

                System.out.print("Enter Vehicle Type: ");
                sc.nextLine();
                String vehicleType = sc.nextLine();

                System.out.print("Enter Registration Number: ");
                String registrationNumber = sc.nextLine();

                policy = new VehiclePolicy(
                    policyNumber, premium, coverage,
                    customer,
                    vehicleType, registrationNumber
                );

            } else {

                System.out.println("Invalid policy choice!");
                return;
            }

            // 4. Display Policy Details

            System.out.println("\n===== POLICY CREATED SUCCESSFULLY =====");

            policy.displayPolicyDetails();
            policy.calculatePremium();

            // 5. Search Customer

            System.out.println("\n===== CUSTOMER SEARCH =====");

            System.out.print("Enter Customer ID to search: ");
            int searchId = sc.nextInt();

            Customer foundCustomer =
                customerRepository.searchCustomer(searchId);

            if (foundCustomer != null) {

                System.out.println("\nCustomer Found!");

                foundCustomer.displayDetails();

            } else {

                System.out.println("\nCustomer not found!");

            }

            // 6. Display All Customers

            System.out.println("\n===== ALL REGISTERED CUSTOMERS =====");

            customerRepository.displayAllCustomers();

        }
        catch (InvalidCustomerException e) {

            System.out.println("\nCustomer Error: " + e.getMessage());

        }
        catch (InvalidPolicyException e) {

            System.out.println("\nPolicy Error: " + e.getMessage());

        }
        catch (java.util.InputMismatchException e) {

            System.out.println("\nInput Error: Please enter the correct data type.");

        }
        finally {

            sc.close();

        }
    }
}
