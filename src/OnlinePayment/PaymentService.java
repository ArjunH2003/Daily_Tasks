package OnlinePayment;

public class PaymentService {
    private final PaymentGateway gateway;

    public PaymentService(PaymentGateway gateway) {
        this.gateway = gateway;
    }

    public void makePayment(double amount, String cardNumber, String cvv) {

        try {
            boolean result = gateway.processPayment(amount, cardNumber, cvv);

            if (result) {
                System.out.println("Order Completed!");
            } else {
                System.out.println("Order Failed. Try another payment method.");
            }

        } catch (PaymentException e) {
            System.out.println("Payment Error: " + e.getMessage());
            System.out.println("Order Failed due to invalid information.");
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}
