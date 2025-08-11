package com.hdfc.policy.models;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Customer holds policies in a Map<policyId, Policy>.
 * customerId is immutable (final).
 */
public class Customer implements Identifiable {
    private final String customerId;   // immutable
    private String name;
    private int age;
    private final Map<String, Policy> policies = new ConcurrentHashMap<>();

    public Customer(String customerId, String name, int age) {
        this.customerId = Objects.requireNonNull(customerId, "customerId can't be null");
        this.name = Objects.requireNonNull(name, "name can't be null");
        this.age = age;
    }

    @Override
    public String getId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Map<String, Policy> getPolicies() {
        return Collections.unmodifiableMap(policies);
    }

    public void addPolicy(Policy policy) {
        policies.put(policy.getId(), policy);
    }

    public Policy removePolicy(String policyId) {
        return policies.remove(policyId);
    }

    public Optional<Policy> getPolicy(String policyId) {
        return Optional.ofNullable(policies.get(policyId));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer)) return false;
        Customer customer = (Customer) o;
        return customerId.equals(customer.customerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customerId);
    }

    @Override
    public String toString() {
        return String.format("Customer[id=%s,name=%s,age=%d,policies=%d]", customerId, name, age, policies.size());
    }
}
