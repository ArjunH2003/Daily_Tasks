package ATM;

public class Atm {
    private final BankAccount account;

    public Atm(BankAccount account) {
        this.account = account;
    }

    public void withdrawMoney(double amount, int pin) {
        try {
            account.validatePin(pin);
            account.withdraw(amount);
            System.out.println("Please collect your cash.");

        } catch (InvalidPinException e) {
            System.out.println("PIN Error: " + e.getMessage());

        } catch (InsufficientBalanceException e) {
            System.out.println("Transaction Error: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Unexpected Error: " + e.getMessage());
        }
    }
}
