package Week4Workshop;
public class RethrowException {

    static void checkAge(int age) throws Exception {
        try {
            if (age < 18) {
                throw new Exception("Age must be 18 or above.");
            }
            System.out.println("You are eligible.");
        } catch (Exception e) {
            System.out.println("Exception caught in checkAge()");
            throw e; // Rethrowing the exception
        }
    }

    public static void main(String[] args) {
        try {
            checkAge(15);
        } catch (Exception e) {
            System.out.println("Exception handled in main(): " + e.getMessage());
        }
    }
}