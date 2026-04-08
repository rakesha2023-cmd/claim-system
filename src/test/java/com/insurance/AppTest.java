package com.insurance;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    ClaimService service = new ClaimService();

    @Test
    void testValidClaim() {
        Claim claim = new Claim("1", 5000, true);
        assertEquals("Approved", service.validateClaim(claim));
    }

    @Test
    void testInactivePolicy() {
        Claim claim = new Claim("2", 5000, false);
        assertEquals("Rejected: Policy inactive", service.validateClaim(claim));
    }

    @Test
    void testHighAmount() {
        Claim claim = new Claim("3", 200000, true);
        assertEquals("Rejected: Amount exceeds limit", service.validateClaim(claim));
    }
    @Test
void testInvalidAmount() {
    Claim claim = new Claim("4", -100, true);
    assertEquals("Rejected: Invalid claim amount", service.validateClaim(claim));
}
}