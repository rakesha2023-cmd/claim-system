package com.insurance;
public class ClaimService {

    public String validateClaim(Claim claim) {

        if (!claim.isPolicyActive()) {
            return "Rejected: Policy inactive";
        }

        if (claim.getAmount() <= 0) {
            return "Rejected: Invalid claim amount";
        }

        if (claim.getAmount() > 100000) {
            return "Rejected: Amount exceeds limit";
        }

        return "Approved";
    }
}