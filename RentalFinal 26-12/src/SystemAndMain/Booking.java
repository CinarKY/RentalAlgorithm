package SystemAndMain;

import java.util.InputMismatchException;
import java.util.Scanner;
import Is_A_Classes.EntityInfo;
import Is_A_Classes.Property;

/**
 * Represents a guest booking associated with a Property.
 */
@EntityInfo(category = "Booking", version = "1.0")
public class Booking {

	private int bookingId;
	private String guestName;
	private int nights;
	private Property property; // Aggregation

	private static int countOfBookings = 0;

	public Booking() {
		guestName = "No Name";
		countOfBookings++;
	}

	public static int getCountOfBookings() {
		return countOfBookings;
	}

	public void setProperty(Property property) {
		this.property = property;
	}

	public void setBookingId(int bookingId) {
		this.bookingId = bookingId;
	}
	
	public int getBookingId() {
	    return bookingId;
	}

	public void setGuestName(String guestName) {
		this.guestName = guestName;
	}

	/**
	 * Sets the number of nights for the booking.
	 * @param nights number of nights (must be greater than 0)
	 * @throws IllegalArgumentException if nights is not positive
	 */
	public void setNights(int nights) {
		if (nights <= 0) {
			throw new IllegalArgumentException("Number of nights must be greater than 0.");
		}
		this.nights = nights;
	}

	public double getBookingTotal() {
		if (property != null) {
			return property.calculateTotalPrice(nights);
		}
		return 0;
	}

	public void getInput(Scanner scanner) {
		while (true) {
			try {
				System.out.print("\nEnter Booking Id: ");
				bookingId = scanner.nextInt();
				scanner.nextLine();
				break;
			} catch (InputMismatchException e) {
				System.out.println("Invalid input! Please enter an integer for Booking Id.");
				scanner.nextLine();
			}
		}

		System.out.print("Enter Guest Name: ");
		guestName = scanner.nextLine();

		while (true) {
			try {
				System.out.print("Enter Number of Nights: ");
				int n = scanner.nextInt();
				if (n <= 0) {
					throw new IllegalArgumentException("Number of nights must be greater than 0.");
				}
				nights = n;
				scanner.nextLine();
				break;
			} catch (InputMismatchException e) {
				System.out.println("Invalid input! Please enter an integer for Number of Nights.");
				scanner.nextLine();
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
	}
	
	public String toFileString() {
	    int propId = (property != null) ? property.getPropertyId() : -1;
	    return bookingId + "|" + guestName + "|" + nights + "|" + propId;
	}

	@Override
	public String toString() {
		String propDetails = (property != null) ? property.toString() : "No property assigned";
		return "Booking Id=" + bookingId
				+ ",\n Guest Name=" + guestName
				+ ",\n Nights=" + nights
				+ ",\n Total Price=" + getBookingTotal()
				+ "\n\n" + propDetails;
	}
}