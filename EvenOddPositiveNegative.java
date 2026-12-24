package Basic;

import java.util.Scanner;

public class EvenOddPositiveNegative {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter an integer: ");
		int num = sc.nextInt();

		if (num > 0) {
			if (num % 2 == 0) {
				System.out.println(num + " is Positive and Even.");
			} else {
				System.out.println(num + " is Positive and Odd.");
			}
		} else if (num < 0) {
			if (num % 2 == 0) {
				System.out.println(num + " is Negative and Even.");
			} else {
				System.out.println(num + " is Negative and Odd.");
			}
		} else {
			System.out.println("The number is Zero (which is Even).");
		}

		sc.close();
	}
}
