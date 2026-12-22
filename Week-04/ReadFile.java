package Week4Workshop;

import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class ReadFile {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter filename: ");
            String filename = sc.nextLine();

            FileReader reader = new FileReader(filename);

            int data;
            while ((data = reader.read()) != -1) {
                System.out.print((char) data);
            }

            reader.close();

        } catch (java.io.FileNotFoundException e) {
            System.out.println("Error: File not found!");

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());

        } finally {
            sc.close();
        }
    }
}