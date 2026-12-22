package Week4Workshop;

import java.io.FileReader;
import java.io.IOException;

public class FinallyCloseResource {

    public static void main(String[] args) {

        FileReader reader = null;

        try {
            reader = new FileReader("test.txt");

            System.out.println("File opened successfully.");

            int data;
            while ((data = reader.read()) != -1) {
                System.out.print((char) data);
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {

            try {
                if (reader != null) {
                    reader.close();
                    System.out.println("\nFile closed successfully.");
                }
            } catch (IOException e) {
                System.out.println("Error while closing file.");
            }
        }
    }
}