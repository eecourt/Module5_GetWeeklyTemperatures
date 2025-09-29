import java.util.Scanner;
import java.util.ArrayList;

public class GetWeeklyTemperature {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		// Create an ArrayList to store days of the week
		ArrayList<String> days = new ArrayList<>();
		days.add("Monday");
		days.add("Tuesday");
		days.add("Wednesday");
		days.add("Thursday");
		days.add("Friday");
		days.add("Saturday");
		days.add("Sunday");
		
		// Create an ArrayList to store temperatures
		ArrayList<Double> temperatures = new ArrayList<>();
		
		// Collect temperatures for each day
		for (String day : days) {
			System.out.print("Enter the avarage temperature for " + day + ": ");
			double temp = scanner.nextDouble();
			temperatures.add(temp);
		}
		
		scanner.nextLine(); // Clear buffer
		
		//allow user to query
		while (true) {
			System.out.print("\nEnter a day of the week (Monday-Sunday) for temp, 'week' for all data, or 'quit' to exit: ");
			String inputDay = scanner.nextLine().trim();
			
			if (inputDay.equalsIgnoreCase("quit")) {
				System.out.println("Exiting program. Goodbye!");
				break;
			} else if (inputDay.equalsIgnoreCase("week")) {
				double sum = 0.0;
				System.out.println("\nWeekly Temperatures:");
				for (int i = 0; i < days.size(); i++) {
					sum += temperatures.get(i);
				}
				double average = sum / days.size();
				System.out.printf("Average Weekly Temperature: %.2f°F\n", average);
			} else if (days.contains(capitalize(inputDay))) {
				int index = days.indexOf(capitalize(inputDay));
				System.out.println("The average temperature for " + days.get(index) + " is: " + temperatures.get(index));
			} else {
				System.out.println("Invalid input. Please try again.");
			}
		}
		
		scanner.close();
		
	}
	
	// Helper method to capitalize the first letter of a string
	private static String capitalize(String str) {
		if (str == null || str.isEmpty()) return str;
		return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
	}
	
}
			