package com.insurance;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClaimServiceTest {

    ClaimService service = new ClaimService();

    // ✅ Test 1: Valid Claim (Eligibility Check)
    @Test
    void testValidClaim() {
        Claim claim = new Claim("C101", 5000, true);
        String result = service.validateClaim(claim);
        assertEquals("Approved", result);
    }

    // ❌ Test 2: Inactive Policy
    @Test
    void testInactivePolicy() {
        Claim claim = new Claim("C102", 5000, false);
        String result = service.validateClaim(claim);
        assertEquals("Rejected: Policy inactive", result);
    }

    // ❌ Test 3: High Amount (Invalid Scenario)
    @Test
    void testHighAmount() {
        Claim claim = new Claim("C103", 200000, true);
        String result = service.validateClaim(claim);
        assertEquals("Rejected: Amount exceeds limit", result);
    }

    // ❌ Test 4: Zero Amount (Edge Case)
    @Test
    void testZeroAmount() {
        Claim claim = new Claim("C104", 0, true);
        String result = service.validateClaim(claim);
        assertEquals("Approved", result);
    }

    // ❌ Test 5: Negative Amount (Invalid Case)
    @Test
    void testNegativeAmount() {
        Claim claim = new Claim("C105", -500, true);
        String result = service.validateClaim(claim);
        assertEquals("Rejected: Amount exceeds limit", result);
    }
}