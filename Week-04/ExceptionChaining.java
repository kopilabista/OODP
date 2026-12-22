package Week4Workshop;

public class ExceptionChaining {

    public static void main(String[] args) {

        try {
            try {
                int result = 10 / 0;

            } catch (ArithmeticException e) {

                // Creating a new exception with the original cause
                throw new Exception("Calculation failed.", e);
            }

        } catch (Exception e) {

            System.out.println("Exception: " + e.getMessage());
            System.out.println("Original Cause: " + e.getCause());
        }
    }
}