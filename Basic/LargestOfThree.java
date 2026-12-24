import java.util.Scanner;

public class LargestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int largest;

        
        if (a >= b) {
            if (a >= c) {
                largest = a;
            } else {
                largest = c;
            }
        } else {
            if (b >= c) {
                largest = b;
            } else {
                largest = c;
            }
        }

        System.out.println("Largest number: " + largest);

      
        if (a == b && b == c) {
            System.out.println("All three numbers are equal.");
        } else if (a == b || b == c || a == c) {
            System.out.println("Two numbers are equal.");
        } else {
            System.out.println("All three numbers are different.");
        }

        sc.close();
    }
}
