package Workshopweek1;
import java.util.Scanner;

public class TotalCostOfpurchase {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the quantity of your product: ");
		int quantity = sc.nextInt();
		
		System.out.println("Enetr the price of your product: ");
		double price = sc.nextDouble();
		
		double cp = quantity*price;
		
		System.out.println("The cost price of the product is: "+ cp);
		
	}

}
