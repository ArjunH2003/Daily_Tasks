package ATM;

class InvalidPinException extends Exception {
 public InvalidPinException(String message) {
     super(message);
 }
}

class InsufficientBalanceException extends Exception {
 public InsufficientBalanceException(String message) {
     super(message);
 }
}

public class BankAccount {
 private double balance;
 private final int pin;

 public BankAccount(double balance, int pin) {
     this.balance = balance;
     this.pin = pin;
 }

 public void validatePin(int enteredPin) throws InvalidPinException {
     if (enteredPin != pin) {
         throw new InvalidPinException("Incorrect PIN entered.");
     }
 }

 public void withdraw(double amount) throws InsufficientBalanceException {
     if (amount > balance) {
         throw new InsufficientBalanceException("Insufficient balance for this transaction.");
     }

     balance -= amount;
     System.out.println("Withdrawal of $" + amount + " successful.");
     System.out.println("Remaining Balance: $" + balance);
 }
}
