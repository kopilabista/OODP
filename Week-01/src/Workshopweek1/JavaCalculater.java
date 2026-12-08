package Workshopweek1;
import java.util.Scanner;


public class JavaCalculater {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the first number: ");
		int a = sc.nextInt();
		
		System.out.println("Enter the second number: ");
		int b = sc.nextInt();
		
		int addition = a+b;
		int substraction = a-b;
		int multiplication = a*b;
		
		System.out.println("The addition of 2 number: "+ addition);
		System.out.println("The substraction of 2 number: "+ substraction);
		System.out.println("The multiplication of 2 number: "+ multiplication);
	}

}
