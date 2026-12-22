
package Week4Workshop;

public class ExceptionHeirarchy {

    public static void main(String[] args) {

        // Java exception hierarchy
        /*
         * In Java, Throwable is the main parent class.
         * It has two main child classes: Error and Exception.
         *
         * Error
         *   - StackOverflowError
         *   - OutOfMemoryError
         *
         * Exception
         *   - RuntimeException (Unchecked Exception)
         *       - ArithmeticException
         *       - NullPointerException
         *       - ArrayIndexOutOfBoundsException
         *       - NumberFormatException
         *
         *   - Checked Exceptions
         *       - IOException
         *       - SQLException
         *       - ClassNotFoundException
         */

        // 1. This example shows an error when dividing by zero.

        try {
            int result = 10 / 0;
        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception");
        }

        // 2. Here, we try to use a String variable that has no value.

        try {
            String name = null;
            System.out.println(name.length());
        }
        catch (NullPointerException e) {
            System.out.println("Null Pointer Exception");
        }

        // 3. This example shows what happens when we use an invalid array index.

        try {
            int numbers[] = {10, 20, 30};
            System.out.println(numbers[5]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out Of Bounds Exception");
        }

        // 4. Here, we try to convert a word into an integer.

        try {
            int number = Integer.parseInt("Hello");
        }
        catch (NumberFormatException e) {
            System.out.println("Number Format Exception");
        }

        // 5. This example shows a checked exception while opening a file.

        try {
            java.io.FileReader file =
                new java.io.FileReader("abc.txt");
        }
        catch (java.io.IOException e) {
            System.out.println("IO Exception");
        }

        // 6. This example shows StackOverflowError.

        try {
            throw new StackOverflowError();
        }
        catch (StackOverflowError e) {
            System.out.println("Stack Overflow Error");
        }

    }
}
