package Week4Workshop;
import java.util.Scanner;
class NegativeNumberException extends Exception{
	NegativeNumberException(String message){
		super(message);
	}
}

public class CustomException {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number: ");
		int number = sc.nextInt();
		
		try {
			// checking wheather the number is positive or not
			if(number < 0) {
				throw new NegativeNumberException("Negative numbers are not allowed");
			}
			System.out.println("Your number is: "+ number);
		}
		catch(NegativeNumberException e) {
			System.out.println(e.getMessage());
			
		}
		sc.close();
	}

}
