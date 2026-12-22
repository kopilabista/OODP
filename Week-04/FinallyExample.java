
package Week4Workshop;

public class FinallyExample {

    public static void main(String[] args) {

        try {

            // This statement causes an exception
            int result = 10 / 0;

        }

        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }

        finally {
            // This block always executes
            System.out.println("Finally block is executed");
        }

    }
}
