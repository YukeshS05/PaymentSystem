package com.payment;
public class PaymentValidator {

    public static boolean validateCardNumber(String cardNumber) {
        return cardNumber != null && cardNumber.matches("\\d{16}");
    }

    public static boolean validateCVV(String cvv) {
        return cvv != null && cvv.matches("\\d{3}");
    }

    public static boolean validateAmount(double amount) {
        return amount > 0;
    }

    public static boolean validateExpiry(int year) {
        return year >= 2025;
    }

    public static void main(String[] args) {

        String cardNumber = "1234567812345678";
        String cvv = "123";
        double amount = 500;
        int expiryYear = 2026;

        boolean isValid =
                validateCardNumber(cardNumber) &&
                validateCVV(cvv) &&
                validateAmount(amount) &&
                validateExpiry(expiryYear);

        if (isValid) {
            System.out.println("Payment Successful");
        } else {
            System.out.println("Payment Failed");
        }
    }
}