package com.hdfc.policy;

import com.hdfc.policy.factory.PolicyFactory;
import com.hdfc.policy.models.*;
import com.hdfc.policy.repository.Repository;
import com.hdfc.policy.services.PolicyService;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Repository<Customer> customerRepo = new Repository<>();
        PolicyService service = PolicyService.getInstance(customerRepo);

        // create customers
        Customer alice = new Customer("C1001", "Alice", 30);
        Customer ab = new Customer("C1001", "ab", 50);
        Customer bob = new Customer("C1002", "Bob", 40);

        service.addCustomer(ab);
        service.addCustomer(alice);
        service.addCustomer(bob);

        // add policies using factory via service (Open/Closed — new types can be registered without changing service)
        service.addPolicyToCustomer("C1001", "life", "P5001", 10000, 20);
        service.addPolicyToCustomer("C1001", "health", "P5002", 3000, 5);
        service.addPolicyToCustomer("C1002", "term", "P6001", 5000, 10);

        // List customers
        System.out.println("All customers:");
        service.listAllCustomers().forEach(System.out::println);

        // Print details for Alice
        System.out.println("\nAlice details:");
        System.out.println(service.printCustomerDetails("C1001"));

        // Total maturity
        System.out.println("Total maturity for Alice: " + service.calculateTotalMaturity("C1001"));

        // Sorted customers by name
        System.out.println("\nCustomers sorted by name:");
        service.customersSortedByName().forEach(System.out::println);

        // Sorted policies by premium
        System.out.println("\nAll policies sorted by premium:");
        service.allPoliciesSortedByPremium().forEach(System.out::println);

        // iterate examples
        System.out.println("\nIteration samples:");
        service.iteratePoliciesExamples();

        // Export
        Map<String, List<String>> exported = service.exportCustomerPolicyMap();
        System.out.println("\nExported map:");
        exported.forEach((k, v) -> System.out.println(k + " -> " + v));
    }
}
