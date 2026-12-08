package Workshopweek1;
import java.util.Scanner;

public class AreaOfSquare {
	public static void main(String[]argrs) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the side of square");
		double side = sc.nextDouble();
		
		double area = side * side;
		
		System.out.println("Area of the square: "+ area);
		
		
	}
	
}
