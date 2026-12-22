package Week4Workshop;
// Errors can technically be caught, but normally 
// we should not try to recover from serious JVM errors.

public class ErrorAndExceptionExample {
	public static void main(String[] args) {
		// its an exception error
		try {
			int result = 10/0;
		}
		catch(ArithmeticException e) {
			System.out.println("Exception handled");
		}
		//its an error example
		try {
			throw new StackOverflowError();
		}
		catch(StackOverflowError e) {
			System.out.println("This is an Error example");
		}
	}

}
