package Is_A_Classes;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Represents a rentable house with room count and pool availability.
 */
@EntityInfo(category = "Residential", version = "1.0")
public class House extends Property {

	private int numberOfRooms;
	private boolean hasPool;

	public House() {
		super();
	}

	public House(int propertyId, String city, String street, double basePrice, int numberOfRooms, boolean hasPool) {
		super(propertyId, city, street, basePrice);
		this.numberOfRooms = numberOfRooms;
		this.hasPool = hasPool;
	}

	@Override
	public void getInput(Scanner scanner) {
		super.getInput(scanner);

		while (true) {
			try {
				System.out.print("Enter Number of Rooms: ");
				numberOfRooms = scanner.nextInt();
				scanner.nextLine();
				break;
			} catch (InputMismatchException e) {
				System.out.println("Invalid input! Please enter an integer for Number of Rooms.");
				scanner.nextLine();
			}
		}

		System.out.print("Does house have a pool? (Y/N): ");
		String poolInput = scanner.nextLine();
		this.hasPool = poolInput.equalsIgnoreCase("Y");
	}

	@Override
	public double calculateTotalPrice(int nights) {
		return basePrice * nights;
	}

	@Override
	public String toFileString() {
		return "House " + propertyId + " " + getAddressFileFormat() + " " + basePrice + " " + numberOfRooms + " " + hasPool;
	}

	@Override
	public String toString() {
		String poolStatus = hasPool ? "Has pool." : "No pool.";
		return "--- House Details ---\n"
				+ super.toString()
				+ ",\n Number of Rooms=" + numberOfRooms
				+ ",\n Pool Status=" + poolStatus + "\n";
	}
}