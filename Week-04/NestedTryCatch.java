
package Week4Workshop;

public class NestedTryCatch {

    public static void main(String[] args) {

        // Outer try block
        try {

            System.out.println("Outer try block");

            // Inner try block
            try {

                int result = 10 / 0;

            }
            catch (ArithmeticException e) {
                System.out.println("Cannot divide by zero");
            }

            int numbers[] = {10, 20, 30};
            System.out.println(numbers[5]);

        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index");
        }

    }
}
