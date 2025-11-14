package OnlinePayment;

public class PaymentMain {
    public static void main(String[] args) {

        PaymentGateway gateway = new MockPaymentGateway();
        PaymentService service = new PaymentService(gateway);

        service.makePayment(
                500,
                "1234567812345678000",
                "123"
        );
    }
}
