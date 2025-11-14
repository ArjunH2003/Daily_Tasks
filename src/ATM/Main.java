package ATM;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount(500.0, 1234);
        Atm atm = new Atm(account);

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();

        atm.withdrawMoney(amount, pin);
    }
}