package com.insurance;

public class Claim {

    private String claimId;
    private double amount;
    private boolean policyActive;

    public Claim(String claimId, double amount, boolean policyActive) {
        this.claimId = claimId;
        this.amount = amount;
        this.policyActive = policyActive;
    }

    public String getClaimId() {
        return claimId;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isPolicyActive() {
        return policyActive;
    }
}