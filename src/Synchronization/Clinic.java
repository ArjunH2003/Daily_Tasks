package Synchronization;

import java.io.*;

class ClinicConfig implements Serializable {
    static String hospitalName = "City Hospital";
    static String location = "Downtown";

    public static synchronized void saveConfig() {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("clinic_config.dat")
            );
            oos.writeObject(hospitalName);
            oos.writeObject(location);
            oos.close();
            System.out.println("Clinic config saved.");
        } catch (IOException e) {
            System.out.println("Error saving config: " + e.getMessage());
        }
    }
}

public class Clinic {
    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(new Runnable() {
            public void run() {
                ClinicConfig.saveConfig();
            }
        });

        Thread t2 = new Thread(new Runnable() {
            public void run() {
                ClinicConfig.saveConfig();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Clinic configuration saving completed.");
    }
}
