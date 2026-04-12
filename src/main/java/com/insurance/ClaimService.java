package com.insurance;

public class ClaimService {

    public String validateClaim(Claim claim) {

        double amount = claim.getAmount();

        // ❌ Negative amount
        if (amount < 0) {
            return "Rejected: Amount exceeds limit";
        }

        // ✅ Zero allowed
        if (amount == 0) {
            return "Approved";
        }

        // ❌ High amount
        if (amount > 100000) {
            return "Rejected: Amount exceeds limit";
        }

        // ❌ Policy inactive
        if (!claim.isPolicyActive()) {
            return "Rejected: Policy inactive";
        }

        return "Approved";
    }
}