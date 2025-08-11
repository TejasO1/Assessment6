package com.hdfc.policy.models;

/**
 * Demonstrates default and static methods on an interface.
 */
public interface PolicyOperations {
    default boolean isLongTerm(int termYears) {
        return termYears >= 10;
    }

    static void validatePremium(double premium) {
        if (premium <= 0) {
            throw new IllegalArgumentException("Premium must be positive");
        }
    }
}
