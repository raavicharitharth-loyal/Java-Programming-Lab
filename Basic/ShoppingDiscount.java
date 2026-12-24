package javaprogramme;
import java.util.Scanner;
public class ShoppingDiscount {

	
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter the purchase amount: ");
		        double amount = sc.nextDouble();

		        if (amount < 0) {
		            System.out.println("Invalid input! Amount cannot be negative.");
		        } else {
		            double discountPercent;

		            if (amount < 1000) {
		                discountPercent = 0;
		            } else if (amount < 5000) {
		                discountPercent = 5;
		            } else if (amount < 10000) {
		                discountPercent = 10;
		            } else {
		                discountPercent = 15;
		            }

		            double discountAmount = amount * discountPercent / 100;
		            double finalAmount = amount - discountAmount;

		            System.out.printf("Original purchase amount: Rs. %.2f%n", amount);
		            System.out.printf("Discount percentage: %.0f%%%n", discountPercent);
		            System.out.printf("Discount amount: Rs. %.2f%n", discountAmount);
		            System.out.printf("Final payable amount: Rs. %.2f%n", finalAmount);
		        }

		        sc.close();
		    }
		

	}


