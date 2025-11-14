package Synchronization;

import java.io.*;

class Appointment implements Serializable {
    String doctorName;
    String patientName;
    String date;

    Appointment(String doctorName, String patientName, String date) {
        this.doctorName = doctorName;
        this.patientName = patientName;
        this.date = date;
    }
}

class AppointmentSaver {
    public synchronized void saveAppointment(Appointment a) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("appointments.dat", true)
            );
            oos.writeObject(a);
            oos.close();
            System.out.println("Saved appointment for " + a.patientName + " with " + a.doctorName);
        } catch (IOException e) {
            System.out.println("Error saving appointment: " + e.getMessage());
        }
    }
}

public class Doctor {
    public static void main(String[] args) throws InterruptedException {
        final AppointmentSaver saver = new AppointmentSaver();

        Thread t1 = new Thread(new Runnable() {
            public void run() {
                saver.saveAppointment(new Appointment("Dr. Smith", "Alice", "2025-11-15"));
            }
        });

        Thread t2 = new Thread(new Runnable() {
            public void run() {
                saver.saveAppointment(new Appointment("Dr. John", "Bob", "2025-11-16"));
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Appointments saving completed.");
    }
}
