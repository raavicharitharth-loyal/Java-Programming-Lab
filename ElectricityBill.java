package Basic;
import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of units consumed: ");
        int units = sc.nextInt();

        if (units < 0) {
            System.out.println("Invalid input! Units cannot be negative.");
        } else {
            int bill;

            if (units <= 100) {
                bill = units * 2;
            } else if (units <= 200) {
                bill = (100 * 2) + (units - 100) * 3;
            } else if (units <= 300) {
                bill = (100 * 2) + (100 * 3) + (units - 200) * 5;
            } else {
                bill = (100 * 2) + (100 * 3) + (100 * 5) + (units - 300) * 7;
            }

            System.out.println("Units consumed: " + units);
            System.out.println("Total electricity bill: Rs. " + bill);
        }

        sc.close();
    }
}
