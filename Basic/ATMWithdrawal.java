package javaprogramme;
import java.util.Scanner;
public class ATMWithdrawal {

	public static void main(String[] args) {
		
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter account balance: ");
		        double balance = sc.nextDouble();

		        System.out.print("Enter withdrawal amount: ");
		        int amount = sc.nextInt();

		        if (balance >= 0 && amount > 0) {
		            if (amount % 100 == 0) {
		                if (amount <= balance) {
		                    balance = balance - amount;
		                    System.out.println("Withdrawal successful.");
		                    System.out.printf("Remaining balance: Rs. %.2f%n", balance);
		                } else {
		                    System.out.println("Error: Insufficient balance.");
		                }
		            } else {
		                System.out.println("Error: Amount must be a multiple of 100.");
		            }
		        } else {
		            System.out.println("Error: Balance cannot be negative and amount must be greater than zero.");
		        }

		        sc.close();
		    }
		
	}


