
package Week4Workshop;

public class ThrowKeyword {

    // This method declares that it may cause an exception
    static void readFile() throws java.io.IOException {

        java.io.FileReader file =
            new java.io.FileReader("abc.txt");

        System.out.println("File opened successfully");

        file.close();
    }

    public static void main(String[] args) {

        try {
            readFile();
        }

        catch (java.io.IOException e) {
            System.out.println("File could not be opened");
        }

    }
}
