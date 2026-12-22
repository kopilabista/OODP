package Week4Workshop;

public class ExceptionPropagation {
	// this method may cause an exception
	
	static void method1() throws ArithmeticException{
		int result = 10/0;
	}
	// this method calls method1()
	
	static void method2() throws ArithmeticException{
		method1();
	}
	// this method calls method1()
	
	public static void main(String[] args) {
		// handling the exception in the main method
		
		try {
			method2();
		}
		
		catch(ArithmeticException e) {
			System.out.println("Exception handled in main method");
		}
	}
	
}
// Exception Propagation: The process of passing an exception from one method 
// to its calling method until it is handled
