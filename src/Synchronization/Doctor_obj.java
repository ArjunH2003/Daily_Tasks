package Synchronization;

import java.io.*;

class Doctor1 implements Serializable {
    String name;
    String specialization;

    public Doctor1(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
    }

    public void serializeDoctor() {
        synchronized(this) {
            try {
                ObjectOutputStream oos = new ObjectOutputStream(
                    new FileOutputStream(name + ".dat")
                );
                oos.writeObject(this);
                oos.close();
                System.out.println("Serialized doctor: " + name);
            } catch (IOException e) {
                System.out.println("Error serializing doctor: " + e.getMessage());
            }
        }
    }
}

public class Doctor_obj {
    public static void main(String[] args) throws InterruptedException {
        final Doctor1 d1 = new Doctor1("Dr. Smith", "Cardiology");
        final Doctor1 d2 = new Doctor1("Dr. John", "Neurology");

        Thread t1 = new Thread(new Runnable() {
            public void run() {
                d1.serializeDoctor();
            }
        });

        Thread t2 = new Thread(new Runnable() {
            public void run() {
                d2.serializeDoctor();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Doctors serialized successfully.");
    }
}
