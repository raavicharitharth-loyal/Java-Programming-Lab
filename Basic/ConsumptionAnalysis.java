package javaprogramme;
import java.util.Scanner;
public class ConsumptionAnalysis {



		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter electricity consumption (units): ");
		        int electricity = sc.nextInt();

		        System.out.print("Enter water consumption (litres): ");
		        int water = sc.nextInt();

		        if (electricity < 0 || water < 0) {
		            System.out.println("Invalid input! Consumption cannot be negative.");
		        } else if (electricity < 100 && water < 5000) {
		            System.out.println("Category: Low Consumption");
		        } else if ((electricity >= 100 && electricity <= 300)
		                || (water >= 5000 && water <= 10000)) {
		            System.out.println("Category: Moderate Consumption");
		        } else {
		            System.out.println("Category: High Consumption");
		        }

		        sc.close();
		    }
		

	}


