package Week4Workshop;

public class MultipleCatchBlocks {

    public static void main(String[] args) {

        // This try block contains different statements
        // that may cause exceptions.

        try {

            int result = 10 / 0;

            int numbers[] = {10, 20, 30};
            System.out.println(numbers[5]);

            String name = null;
            System.out.println(name.length());

        }

        // Handles division by zero
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }

        // Handles invalid array index
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index");
        }

        // Handles null object
        catch (NullPointerException e) {
            System.out.println("Null value is not allowed");
        }

    }
}
//Multiple Catch Blocks: Multiple catch blocks are used with one try block to handle different exceptions separately. Only the 
//matching catch block executes when an exception occurs.
