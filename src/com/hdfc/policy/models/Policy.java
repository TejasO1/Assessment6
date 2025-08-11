package com.hdfc.policy.models;

import java.util.Objects;

public abstract class Policy implements Identifiable, PolicyOperations {
    private final String policyId;    // immutable
    protected double premiumAmount;
    protected int termYears;

    protected Policy(String policyId, double premiumAmount, int termYears) {
        this.policyId = Objects.requireNonNull(policyId, "policyId can't be null");
        PolicyOperations.validatePremium(premiumAmount);
        this.premiumAmount = premiumAmount;
        this.termYears = termYears;
    }

    @Override
    public String getId() {
        return policyId;
    }

    public double getPremiumAmount() {
        return premiumAmount;
    }

    public int getTermYears() {
        return termYears;
    }

    public abstract double calculateMaturityAmount();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Policy)) return false;
        Policy policy = (Policy) o;
        return policyId.equals(policy.policyId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(policyId);
    }

    @Override
    public String toString() {
        return String.format("%s[id=%s,premium=%.2f,term=%d]", this.getClass().getSimpleName(), policyId, premiumAmount, termYears);
    }
}
