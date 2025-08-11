package com.hdfc.policy.models;

/**
 * Example formula:
 * maturity = premiumAmount * termYears * 1.2 (some growth factor)
 */
public class LifeInsurancePolicy extends Policy {
    public LifeInsurancePolicy(String policyId, double premiumAmount, int termYears) {
        super(policyId, premiumAmount, termYears);
    }

    @Override
    public double calculateMaturityAmount() {
        return premiumAmount * termYears * 1.20;
    }
}
