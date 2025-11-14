package Synchronization;

import java.io.*;

class Account implements Serializable {
    String accNo;
    double balance;

    Account(String accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }
}

class TransactionSaver {
    public synchronized void saveTransaction(Account a) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("transactions.dat", true)
            );
            oos.writeObject(a);
            oos.close();
            System.out.println("Saved transaction for account: " + a.accNo);
        } catch (IOException e) {
            System.out.println("Error saving transaction: " + e.getMessage());
        }
    }
}

public class Bank {
    public static void main(String[] args) throws InterruptedException {
        final TransactionSaver saver = new TransactionSaver();

        Thread t1 = new Thread(new Runnable() {
            public void run() {
                saver.saveTransaction(new Account("AC001", 5000));
            }
        });

        Thread t2 = new Thread(new Runnable() {
            public void run() {
                saver.saveTransaction(new Account("AC002", 8000));
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Transactions saving completed.");
    }
}
