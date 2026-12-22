package Week4Workshop;

public class checkedAndUnchecked {
	public static void main(String[] args) {
		//checked exception: it's occur in a compile type
		//occurs when trying to open a file that may not exits
		try {
			java.io.FileReader file = new java.io.FileReader("abc.txt");
			System.out.println("file has been read successfully");
		}
		catch(java.io.IOException e){
			System.out.println("file has not been found");
			
		}
		//Unchecked Exception
		// Occurs when dividing a number by zero
		
		try {
			int result = 20/0;
		}
		catch(ArithmeticException e) {
			System.out.println("cannot divide by zero");
		}
	}

}
