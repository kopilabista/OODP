package Workshopweek1;
import java.util.Scanner;


public class AreaOfCricle {
	public static void main (String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		System.out.println("The radius of the circle: ");
		double r = sc.nextDouble();
		
		double area = Math.PI*r*r;
		
		System.out.println("The area of the circle "+ area);
		
		
	}

}
