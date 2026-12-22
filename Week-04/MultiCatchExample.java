
package Week4Workshop;

public class MultiCatchExample {

    public static void main(String[] args) {

        try {

            // This may cause ArithmeticException
            int result = 10 / 0;

            // This may cause ArrayIndexOutOfBoundsException
            int numbers[] = {10, 20, 30};
            System.out.println(numbers[5]);

        }

        catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("An exception has occurred");
        }

    }
}
