package javaprogramme;
import java.util.Scanner;
public class Threeamounglargest {


		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        // Step 1: Take three numbers as input from the user
		        System.out.println("Enter first number:");
		        int a = sc.nextInt();

		        System.out.println("Enter second number:");
		        int b = sc.nextInt();

		        System.out.println("Enter third number:");
		        int c = sc.nextInt();

		        // Step 2: Compare the numbers using if-else
		        if (a >= b && a >= c) {
		            System.out.println(a + " is the largest number.");
		        } else if (b >= a && b >= c) {
		            System.out.println(b + " is the largest number.");
		        } else {
		            System.out.println(c + " is the largest number.");
		        }

		        sc.close();
		    }
		

	}


