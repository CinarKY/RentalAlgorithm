package Is_A_Classes;

import java.util.InputMismatchException;
import java.util.Objects;
import java.util.Scanner;

public abstract class Property implements Payable, Comparable<Property> {

	protected int propertyId;
	protected double basePrice;
	private PropertyAddress address; // Composition

	public Property() {
		this.address = new PropertyAddress();
	}

	public Property(int propertyId, String city, String street, double basePrice) {
		this.propertyId = propertyId;
		this.address = new PropertyAddress(city, street);
		this.basePrice = basePrice;
	}

	public int getPropertyId() {
		return propertyId;
	}

	public void setPropertyId(int propertyId) {
		this.propertyId = propertyId;
	}

	public double getBasePrice() {
		return basePrice;
	}

	protected String getAddressFileFormat() {
		return address.toFileString();
	}

	public void getInput(Scanner scanner) {
		System.out.print("Enter City (single word, e.g., Ankara): ");
		String city = scanner.next();

		System.out.print("Enter Street (single word, e.g., Cankaya): ");
		String street = scanner.next();
		this.address = new PropertyAddress(city, street);

		while (true) {
			try {
				System.out.print("Enter Base Price: ");
				double price = scanner.nextDouble();
				if (price < 0) {
					throw new IllegalArgumentException("Base price cannot be negative.");
				}
				basePrice = price;
				scanner.nextLine();
				break;
			} catch (InputMismatchException e) {
				System.out.println("Invalid input! Please enter a valid number for Base Price.");
				scanner.nextLine();
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	@Override
	public abstract double calculateTotalPrice(int nights);

	// Dosyaya yazmak için polimorfik format metodu
	public abstract String toFileString();

	@Override
	public int compareTo(Property other) {
		return Integer.compare(this.propertyId, other.propertyId);
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof Property)) return false;
		Property other = (Property) o;
		return this.propertyId == other.propertyId;
	}

	@Override
	public int hashCode() {
		return Objects.hash(propertyId);
	}

	@Override
	public String toString() {
		return "Property Id=" + propertyId
				+ ",\n Address=" + address.toString()
				+ ",\n Base Price=" + basePrice;
	}
}