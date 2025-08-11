package com.hdfc.policy.models;

/**
 * Term policy: simple return of premium * term * factor
 */
public class TermInsurancePolicy extends Policy {
    public TermInsurancePolicy(String policyId, double premiumAmount, int termYears) {
        super(policyId, premiumAmount, termYears);
    }

    @Override
    public double calculateMaturityAmount() {
        return premiumAmount * termYears * 1.10;
    }
}
