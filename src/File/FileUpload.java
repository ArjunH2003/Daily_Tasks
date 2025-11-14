package File;

import java.io.*;

public class FileUpload {
    public static void main(String[] args) {
        File file = new File("File1.txt");
        //File file = new File("C:\\Users\\Arjun\\Documents\\data.txt");
        FileInputStream fis = null;
        try {
            fis = new FileInputStream(file);
            byte[] buffer = new byte[1024];
            while (fis.read(buffer) != -1) {}
            System.out.println("File processed successfully.");
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (SecurityException e) {
            System.out.println("Permission denied to access file: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("I/O error while processing file: " + e.getMessage());
        } finally {
            try {
                if (fis != null) fis.close();
                System.out.println("File closed in finally.");
            } catch (IOException e) {
                System.out.println("Failed to close file: " + e.getMessage());
            }
        }
    }
}
