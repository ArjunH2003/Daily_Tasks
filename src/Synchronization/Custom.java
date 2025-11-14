package Synchronization;

import java.io.*;

class FileExporter {
    private Object lock = new Object();

    public void exportObject(Object obj, String filename) {
        synchronized (lock) {
            try {
                ObjectOutputStream oos = new ObjectOutputStream(
                    new FileOutputStream(filename)
                );
                oos.writeObject(obj);
                oos.close();
                System.out.println("Exported object to " + filename);
            } catch (IOException e) {
                System.out.println("Error exporting object: " + e.getMessage());
            }
        }
    }
}

public class Custom {
    public static void main(String[] args) throws InterruptedException {
        final FileExporter exporter1 = new FileExporter();
        final FileExporter exporter2 = new FileExporter();

        Thread t1 = new Thread(new Runnable() {
            public void run() {
                exporter1.exportObject("File1 Data", "file1.dat");
            }
        });

        Thread t2 = new Thread(new Runnable() {
            public void run() {
                exporter2.exportObject("File2 Data", "file2.dat");
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Objects exported with custom locks.");
    }
}
