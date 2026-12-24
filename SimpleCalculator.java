package Basic;
import java.util.Scanner;

public class SimpleCalculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("enter the value of n");
		int n = sc.nextInt();

		System.out.println("enter the value of m");
		int m = sc.nextInt();

		System.out.println("ENTER THE OPERATIONS +,-,*,/,%");
		char OPERATOR = sc.next().charAt(0);

		int result;

		switch (OPERATOR) {
		case '+':
			result = n + m;
			System.out.println("Addition: " + result);
			break;

		case '-':
			result = n - m;
			System.out.println("Subtraction: " + result);
			break;

		case '*':
			result = n * m;
			System.out.println("Multiplication: " + result);
			break;

		case '/':
			if (m == 0) {
				System.out.println("Error: Division by zero is not allowed");
			} else {
				result = n / m;
				System.out.println("Division: " + result);
			}
			break;

		case '%':
			if (m == 0) {
				System.out.println("Error: Modulus by zero is not allowed");
			} else {
				result = n % m;
				System.out.println("Modulus: " + result);
			}
			break;

		default:
			System.out.println("Invalid operator! Please enter +, -, *, /, or %");
		}

		sc.close();
	}
}
