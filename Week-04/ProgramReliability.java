package Week4Workshop;

public class ProgramReliability {

    public static void main(String[] args) {

        int a = 20;
        int b = 0;

        try {
            int result = a / b;
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");

        } finally {
            System.out.println("Calculation process completed.");
        }

        System.out.println("Program continues normally.");
    }
}