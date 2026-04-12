package com.insurance;

public class App {
    public static void main(String[] args) {

        Claim claim = new Claim("C101", 5000, true);
        ClaimService service = new ClaimService();

        String result = service.validateClaim(claim);
        System.out.println(result);
    }
}