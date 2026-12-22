
package Week4Workshop;

public class TryWithResources {

    public static void main(String[] args) {

        // Opening and reading a file safely
        try (java.io.FileReader file =
                 new java.io.FileReader("abc.txt")) {

            int data;

            // Reading the file character by character
            while ((data = file.read()) != -1) {
                System.out.print((char) data);
            }

        }

        catch (java.io.IOException e) {
            System.out.println("Unable to read the file");
        }

        System.out.println("\nFile reading completed");

    }
}
