package Week4Workshop;

// First custom exception
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

// Second custom exception
class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}

public class MultipleCustomExceptions {

    static void checkStudent(int age, int marks)
            throws InvalidAgeException, InvalidMarksException {

        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above.");
        }

        if (marks < 40) {
            throw new InvalidMarksException("Marks must be at least 40.");
        }

        System.out.println("Student is eligible.");
    }

    public static void main(String[] args) {

        try {
            checkStudent(17, 35);

        } catch (InvalidAgeException e) {
            System.out.println("Age Error: " + e.getMessage());

        } catch (InvalidMarksException e) {
            System.out.println("Marks Error: " + e.getMessage());
        }
    }
}