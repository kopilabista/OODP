
package Week4Workshop;

public class FinallyWithReturn {

    static int display() {

        try {
            System.out.println("Inside try block");
            return 10;
        }

        catch (Exception e) {
            System.out.println("Inside catch block");
            return 20;
        }

        finally {
            System.out.println("Finally block is executed");
        }
    }

    public static void main(String[] args) {

        int result = display();

        System.out.println("Returned value: " + result);

    }
}
