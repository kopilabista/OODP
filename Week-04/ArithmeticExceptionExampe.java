package Week4Workshop;

public class ArithmeticExceptionExampe {
	public static void main(String[] args) {
		//example of arithmeticException by dividing a zero 
		// handle it using try-catch
		try {
			int result = 20/0;
			
		}
		catch(ArithmeticException e) {
			System.out.println("Handling the arithmetic exception by dividing number by zero");
		}
	}

}
