import java.util.Scanner;

public class EligibilityforVotingandDrivingLicense1 {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter your age: ");
	        int age = sc.nextInt();

	        if (age < 0 || age > 120) {
	            System.out.println("Invalid age! Enter a value from 0 to 120.");
	        } else {
	            if (age >= 18) {
	                System.out.println("Voting: Eligible");
	                System.out.println("Driving License: Eligible to apply");
	            } else {
	                System.out.println("Voting: Not eligible");
	                System.out.println("Driving License: Not eligible");
	            }

	            if (age >= 60) {
	                System.out.println("Senior Citizen: Yes");
	            } else {
	                System.out.println("Senior Citizen: No");
	            }
	        }

	        sc.close();
	}

}
