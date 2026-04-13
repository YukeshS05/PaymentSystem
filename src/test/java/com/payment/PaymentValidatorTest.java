package com.payment;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PaymentValidatorTest {

    @Test
    void testValidCardNumber() {
        assertTrue(PaymentValidator.validateCardNumber("1234567812345678"));
    }

    @Test
    void testInvalidCardNumber() {
        assertFalse(PaymentValidator.validateCardNumber("123"));
    }

    @Test
    void testValidCVV() {
        assertTrue(PaymentValidator.validateCVV("123"));
    }

    @Test
    void testInvalidCVV() {
        assertFalse(PaymentValidator.validateCVV("12"));
    }

    @Test
    void testValidAmount() {
        assertTrue(PaymentValidator.validateAmount(500));
    }

    @Test
    void testInvalidAmount() {
        assertFalse(PaymentValidator.validateAmount(-10));
    }

    @Test
    void testValidExpiry() {
        assertTrue(PaymentValidator.validateExpiry(2026));
    }

    @Test
    void testInvalidExpiry() {
        assertFalse(PaymentValidator.validateExpiry(2020));
    }
}