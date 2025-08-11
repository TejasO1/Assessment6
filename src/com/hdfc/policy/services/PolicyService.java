package com.hdfc.policy.services;

import com.hdfc.policy.models.Customer;
import com.hdfc.policy.models.Policy;
import com.hdfc.policy.factory.PolicyFactory;
import com.hdfc.policy.repository.Repository;
import com.hdfc.policy.exceptions.CustomerNotFoundException;
import com.hdfc.policy.exceptions.PolicyNotFoundException;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Thread-safe Singleton PolicyService.
 * Depends on Repository<Customer> abstraction (DIP).
 */
public class PolicyService {
    private final Repository<Customer> customerRepository;

    // volatile for double-checked locking
    private static volatile PolicyService instance;

    private PolicyService(Repository<Customer> repository) {
        this.customerRepository = repository;
    }

    public static PolicyService getInstance(Repository<Customer> repository) {
        if (instance == null) {
            synchronized (PolicyService.class) {
                if (instance == null) {
                    instance = new PolicyService(repository);
                }
            }
        }
        return instance;
    }

    // Add new customer
    public void addCustomer(Customer customer) {
        customerRepository.add(customer);
    }

    // Remove customer
    public void removeCustomer(String customerId) {
        Customer removed = customerRepository.remove(customerId);
        if (removed == null) throw new CustomerNotFoundException("Customer not found: " + customerId);
    }

    // Add policy to existing customer using factory
    public void addPolicyToCustomer(String customerId, String policyType, String policyId, double premium, int termYears) {
        Customer c = customerRepository.getById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found: " + customerId));
        Policy p = PolicyFactory.createPolicy(policyType, policyId, premium, termYears);
        c.addPolicy(p);
    }

    public void removePolicyFromCustomer(String customerId, String policyId) {
        Customer c = customerRepository.getById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found: " + customerId));
        Policy removed = c.removePolicy(policyId);
        if (removed == null) throw new PolicyNotFoundException("Policy not found: " + policyId + " for customer " + customerId);
    }

    // List all customers
    public List<Customer> listAllCustomers() {
        return customerRepository.listAll();
    }

    // Total maturity for a customer
    public double calculateTotalMaturity(String customerId) {
        Customer c = customerRepository.getById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found: " + customerId));
        return c.getPolicies().values().stream()
                .mapToDouble(Policy::calculateMaturityAmount)
                .sum();
    }

    // Print customer details (simple string representation)
    public String printCustomerDetails(String customerId) {
        Customer c = customerRepository.getById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found: " + customerId));
        StringBuilder sb = new StringBuilder();
        sb.append(c).append("\n");
        c.getPolicies().forEach((k, v) -> sb.append("  ").append(v).append(", maturity=").append(v.calculateMaturityAmount()).append("\n"));
        return sb.toString();
    }

    // Display all customers sorted by name (use TreeMap)
    public List<Customer> customersSortedByName() {
        return customerRepository.getMap().values().stream()
                .sorted(Comparator.comparing(Customer::getName))
                .collect(Collectors.toList());
    }

    // Display all policies across customers sorted by premiumAmount (custom Comparator)
    public List<Policy> allPoliciesSortedByPremium() {
        List<Policy> all = customerRepository.listAll().stream()
                .flatMap(c -> c.getPolicies().values().stream())
                .collect(Collectors.toList());
        all.sort(Comparator.comparingDouble(Policy::getPremiumAmount));
        return all;
    }

    // iterate examples
    public void iteratePoliciesExamples() {
        // keySet
        for (Customer c : customerRepository.listAll()) {
            Set<String> keys = c.getPolicies().keySet();
            for (String key : keys) {
                Policy p = c.getPolicies().get(key);
                // do something; here we simply print
                System.out.println("keySet iter -> " + c.getName() + ":" + p);
            }
        }

        // entrySet
        for (Customer c : customerRepository.listAll()) {
            for (Map.Entry<String, Policy> e : c.getPolicies().entrySet()) {
                System.out.println("entrySet iter -> " + c.getName() + ":" + e.getKey() + "=" + e.getValue());
            }
        }

        // forEach (Java 8)
        customerRepository.listAll().forEach(c ->
                c.getPolicies().forEach((k, v) -> System.out.println("forEach iter -> " + c.getName() + ":" + k + "=" + v))
        );
    }

    // Export to Map<String, List<String>> where key=customerName, value=list of policyIds
    public Map<String, List<String>> exportCustomerPolicyMap() {
        Map<String, List<String>> exported = new TreeMap<>();
        for (Customer c : customerRepository.listAll()) {
            List<String> policyIds = new ArrayList<>(c.getPolicies().keySet());
            exported.put(c.getName(), policyIds);
        }
        return exported;
    }
}
