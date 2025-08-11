package com.hdfc.policy.models;

/**
 * Health formula (example): maturity = premium + (premium*termYears*0.05)
 */
public class HealthInsurancePolicy extends Policy {
    public HealthInsurancePolicy(String policyId, double premiumAmount, int termYears) {
        super(policyId, premiumAmount, termYears);
    }

    @Override
    public double calculateMaturityAmount() {
        return premiumAmount + (premiumAmount * termYears * 0.05);
    }
}
