package com.hdfc.policy.factory;

import com.hdfc.policy.models.HealthInsurancePolicy;
import com.hdfc.policy.models.LifeInsurancePolicy;
import com.hdfc.policy.models.Policy;
import com.hdfc.policy.models.TermInsurancePolicy;

public class PolicyFactory {

    public static Policy createPolicy(String type, String policyId, double premium, int termYears) {
        switch (type.toLowerCase()) {
            case "life":
                return new LifeInsurancePolicy(policyId, premium, termYears);
            case "health":
                return new HealthInsurancePolicy(policyId, premium, termYears);
            case "term":
                return new TermInsurancePolicy(policyId, premium, termYears);
            default:
                throw new IllegalArgumentException("Invalid policy type: " + type);
        }
    }
}
