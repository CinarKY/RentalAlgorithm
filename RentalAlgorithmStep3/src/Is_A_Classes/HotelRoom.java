package Is_A_Classes;

import java.util.Scanner;

public class HotelRoom extends Property {

	private static final double SERVICE_FEE = 50.0;
	private String roomType;

	public HotelRoom() {
		super();
	}

	public HotelRoom(int propertyId, String city, String street, double basePrice, String roomType) {
		super(propertyId, city, street, basePrice);
		this.roomType = roomType;
	}

	@Override
	public void getInput(Scanner scanner) {
		super.getInput(scanner);
		System.out.print("Enter Room Type (Single/Double): ");
		roomType = scanner.next();
		scanner.nextLine();
	}

	@Override
	public double calculateTotalPrice(int nights) {
		return (basePrice + SERVICE_FEE) * nights;
	}

	@Override
	public String toFileString() {
		return "HotelRoom " + propertyId + " " + getAddressFileFormat() + " " + basePrice + " " + roomType;
	}

	@Override
	public String toString() {
		return "--- Hotel Room Details ---\n"
				+ super.toString()
				+ ",\n Room Type=" + roomType + "\n";
	}
}