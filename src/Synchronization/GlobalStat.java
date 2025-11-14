package Synchronization;

import java.io.*;

class HospitalStats implements Serializable {
    static int patientCount = 0;

    public static synchronized void saveStats() {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("hospital_stats.dat")
            );
            oos.writeInt(patientCount);
            oos.close();
            System.out.println("Patient count saved: " + patientCount);
        } catch (IOException e) {
            System.out.println("Error saving stats: " + e.getMessage());
        }
    }
}

public class GlobalStat {
    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(new Runnable() {
            public void run() {
                HospitalStats.patientCount += 5;
                HospitalStats.saveStats();
            }
        });

        Thread t2 = new Thread(new Runnable() {
            public void run() {
                HospitalStats.patientCount += 3;
                HospitalStats.saveStats();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Hospital statistics saving completed.");
    }
}
