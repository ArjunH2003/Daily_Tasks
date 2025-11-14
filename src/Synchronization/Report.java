package Synchronization;

import java.io.*;

class PatientReport implements Serializable {
    String reportName;

    PatientReport(String reportName) {
        this.reportName = reportName;
    }
}

class ReportExporter {
    public void exportReport(PatientReport report) {
        synchronized (report) {
            try {
                ObjectOutputStream oos = new ObjectOutputStream(
                    new FileOutputStream(report.reportName + ".dat")
                );
                oos.writeObject(report);
                oos.close();
                System.out.println("Exported report: " + report.reportName);
            } catch (IOException e) {
                System.out.println("Error exporting report: " + e.getMessage());
            }
        }
    }
}

public class Report {
    public static void main(String[] args) throws InterruptedException {
        final ReportExporter exporter = new ReportExporter();

        final PatientReport r1 = new PatientReport("Report1");
        final PatientReport r2 = new PatientReport("Report2");

        Thread t1 = new Thread(new Runnable() {
            public void run() {
                exporter.exportReport(r1);
            }
        });

        Thread t2 = new Thread(new Runnable() {
            public void run() {
                exporter.exportReport(r2);
            }
        });

        Thread t3 = new Thread(new Runnable() {
            public void run() {
                exporter.exportReport(r1); // same report as t1
            }
        });

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Reports exported successfully.");
    }
}
