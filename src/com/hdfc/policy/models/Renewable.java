package com.hdfc.policy.models;

/**
 * Interface segregation: Renewable separate from Policy base.
 */
public interface Renewable {
    boolean isRenewable();
    int renew(int additionalYears);
}
