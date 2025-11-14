package Synchronization;

import java.io.*;


class Patient implements Serializable {
    String name;
    int age;

    Patient(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class PatientSerializer {
    public synchronized void savePatient(Patient p) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("patients.dat", true)
            );
            oos.writeObject(p);
            oos.close();
            System.out.println("Saved patient: " + p.name);
        } catch (IOException e) {
            System.out.println("Error saving patient: " + e.getMessage());
        }
    }
}

public class Patients {
    public static void main(String[] args) throws InterruptedException {
        final PatientSerializer serializer = new PatientSerializer();

        Thread t1 = new Thread(new Runnable() {
            public void run() {
                serializer.savePatient(new Patient("Alice", 25));
            }
        });

        Thread t2 = new Thread(new Runnable() {
            public void run() {
                serializer.savePatient(new Patient("Bob", 30));
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Patient saving completed.");
    }
}
