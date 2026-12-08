package Workshopweek1;
import java.util.Scanner;

public class CelsiusToFahrenheit {
	public static void main(String[] argrs) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the temperature in the celsius: ");
		double celsius = sc.nextDouble();
		
		double fahrenheit = celsius*9/5 + 32;
		
		System.out.println("temperature in Celsius to Fahrenheit: "+ fahrenheit);
		
	}
}
