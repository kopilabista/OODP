package Workshopweek1;
import java.util.Scanner;

public class AreaOftriangle {
	public static void main(String[]argrs) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the a: ");
		double a = sc.nextDouble();
		
		System.out.println("Enter the b : ");
		double b = sc.nextDouble();
		
		
		 System.out.println("Enter the c: ");
		 double c = sc.nextDouble();
		 
		 double s = (a+b+c)/2;
		 double AreaOfTriangle = Math.sqrt(s*(s-a)*(s-b)*(s-c));
		 
		 
		 System.out.println("Area of triangle: " + AreaOfTriangle);
		 
		
	}

}
