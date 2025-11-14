package Synchronization;

import java.io.*;

class LogWriter {
    public static synchronized void writeLog(String msg) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("log.txt", true)
            );
            oos.writeObject(msg);
            oos.close();
            System.out.println("Log written: " + msg);
        } catch (IOException e) {
            System.out.println("Error writing log: " + e.getMessage());
        }
    }
}

public class Log {
    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(new Runnable() {
            public void run() {
                LogWriter.writeLog("Thread 1 log message");
            }
        });

        Thread t2 = new Thread(new Runnable() {
            public void run() {
                LogWriter.writeLog("Thread 2 log message");
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("All logs written.");
    }
}
