package SystemAndMain;

import java.util.InputMismatchException;
import java.util.Scanner;
import Is_A_Classes.*;

public class PropertyMain {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		if (WorkSystem.readPropertiesFromFile("properties.txt")) {
			System.out.println("Properties loaded from properties.txt.");
		} else {
			System.out.println("properties.txt not found or empty. Starting fresh.");
		}

		System.out.print("Do you want to add a property? (Yes/No): ");
		String input = scanner.next();

		while (input.equalsIgnoreCase("yes")) {
			int choice = 0;
			try {
				System.out.println("1 - Enter a House\n2 - Enter a Hotel Room");
				choice = scanner.nextInt();
			} catch (InputMismatchException e) {
				System.out.println("Invalid choice! Please enter 1 or 2.");
				scanner.nextLine();
				continue;
			}

			if (choice != 1 && choice != 2) {
				System.out.println("Please select 1 or 2.");
				continue;
			}

			int id = -1;
			while (true) {
				try {
					System.out.print("Enter Property Id: ");
					id = scanner.nextInt();
					scanner.nextLine();
					break;
				} catch (InputMismatchException e) {
					System.out.println("Invalid input! Please enter an integer for Property Id.");
					scanner.nextLine();
				}
			}

			// ID anında kontrol edilir; varsa diğer bilgiler hiç sorulmaz
			if (WorkSystem.isPropertyExists(id)) {
				System.out.println("Error: Property ID " + id + " already exists!");
			} else {
				Property p = (choice == 1) ? new House() : new HotelRoom();
				p.setPropertyId(id);
				p.getInput(scanner);
				WorkSystem.addProperty(p);
				System.out.println("Property added and saved to properties.txt!");
			}

			System.out.print("\nDo you want to add another property? (Yes/No): ");
			input = scanner.next();
		}

		System.out.println("\nAll Properties Sorted by ID (TreeSet + Comparable):");
		System.out.println(WorkSystem.displayPropertiesSortedById());

		System.out.println("All Properties Sorted by Price (TreeSet + Comparator):");
		System.out.println(WorkSystem.displayPropertiesSortedByPrice());

		System.out.println("Average Price of Properties: " + WorkSystem.calculateAveragePrice());

		// Property silme ve properties.txt'yi güncelleme
		System.out.print("\nDo you want to remove a property? (Yes/No): ");
		input = scanner.next();
		if (input.equalsIgnoreCase("yes")) {
			try {
				System.out.print("Enter Property ID to remove: ");
				int removeId = scanner.nextInt();
				if (WorkSystem.removeProperty(removeId)) {
					System.out.println("Property " + removeId + " removed and properties.txt updated!");
				} else {
					System.out.println("Property ID not found.");
				}
			} catch (InputMismatchException e) {
				System.out.println("Invalid ID!");
				scanner.nextLine();
			}
		}

		System.out.print("\nDo you want to add a booking? (Yes/No): ");
		input = scanner.next();

		while (input.equalsIgnoreCase("yes")) {
			Booking b = new Booking();
			b.getInput(scanner);

			int propId = -1;
			while (true) {
				try {
					System.out.print("Enter the Property ID for this booking: ");
					propId = scanner.nextInt();
					break;
				} catch (InputMismatchException e) {
					System.out.println("Invalid input! Please enter an integer for Property ID.");
					scanner.nextLine();
				}
			}

			Property foundProperty = WorkSystem.searchProperty(propId);

			if (foundProperty != null) {
				b.setProperty(foundProperty);
				WorkSystem.addBooking(b);
				System.out.println("\nBooking created successfully!");
				System.out.println(WorkSystem.formatReceipt(b));
			} else {
				System.out.println("\nProperty not found. Booking is incomplete.");
			}

			System.out.print("\nDo you want to add another booking? (Yes/No): ");
			input = scanner.next();
		}

		if (WorkSystem.saveBookingsToFile()) {
			System.out.println("Bookings saved to bookings.txt.");
		}
		scanner.close();
	}
}