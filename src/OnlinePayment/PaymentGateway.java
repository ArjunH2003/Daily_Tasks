package OnlinePayment;

public interface PaymentGateway {
    boolean processPayment(double amount, String cardNumber, String cvv) throws PaymentException;
}

class PaymentException extends Exception {
    public PaymentException(String message) {
        super(message);
    }
}

class MockPaymentGateway implements PaymentGateway {

    @Override
    public boolean processPayment(double amount, String cardNumber, String cvv) throws PaymentException {

        System.out.println("Processing payment of $" + amount);

        if (cardNumber.length() != 16) {
            throw new PaymentException("Card number must be 16 digits.");
        }

        if (cvv.length() != 3) {
            throw new PaymentException("CVV must be 3 digits.");
        }

        boolean success = new java.util.Random().nextBoolean();

        if (success) {
            System.out.println("Payment Approved!");
        } else {
            System.out.println("Payment Declined.");
        }

        return success;
    }
}
