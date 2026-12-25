package GUI;

import java.awt.FlowLayout;
import java.util.function.Consumer;
import javax.swing.*;

import Is_A_Classes.Property;
import SystemAndMain.Booking;
import SystemAndMain.WorkSystem;

public class BookingPanel extends JPanel {

	private final Consumer<String> onReceiptCreated;

	public BookingPanel(Consumer<String> onReceiptCreated) {
		this.onReceiptCreated = onReceiptCreated;
		setLayout(new FlowLayout(FlowLayout.LEFT, 8, 6));
		setBorder(BorderFactory.createTitledBorder("Bookings"));

		JButton addBookingBtn = new JButton("Add Booking");
		JButton saveBookingsBtn = new JButton("Save Bookings");
		JButton exitBtn = new JButton("Exit");
		JButton cancelBookingBtn = new JButton("Cancel Booking");

		addBookingBtn.addActionListener(e -> handleAddBooking());
		saveBookingsBtn.addActionListener(e -> handleSaveBookings());
		cancelBookingBtn.addActionListener(e -> handleCancelBooking());
		exitBtn.addActionListener(e -> System.exit(0));

		add(addBookingBtn);
		add(saveBookingsBtn);
		add(cancelBookingBtn);
		add(exitBtn);
	}

	private void handleAddBooking() {
		Integer bookingId = promptInt("Enter Booking Id:");
		if (bookingId == null) {
			return; 
		}
			
		if (WorkSystem.isBookingExists(bookingId)) {
			showError("Booking ID already exists!");
			return; 
		}

		String guestName = JOptionPane.showInputDialog(this, "Enter Guest Name:");
		if (guestName == null) {
			return;
		}

		Integer nights = promptInt("Enter Number of Nights:");
		if (nights == null) {
			return;
		}
		if (nights <= 0) {
			showError("Number of nights must be greater than 0.");
			return;
		}

		Integer propId = promptInt("Enter the Property ID for this booking:");
		if (propId == null) {
			return;
		}

		Property foundProperty = WorkSystem.searchProperty(propId);
		if (foundProperty == null) {
			showError("Property not found. Booking is incomplete.");
			return;
		}

		Booking booking = new Booking();
		booking.setBookingId(bookingId);
		booking.setGuestName(guestName.trim());
		booking.setNights(nights);
		booking.setProperty(foundProperty);

		WorkSystem.addBooking(booking);

		String receipt = WorkSystem.formatReceipt(booking);
		onReceiptCreated.accept(receipt);
		JOptionPane.showMessageDialog(this, receipt, "Booking Receipt", JOptionPane.INFORMATION_MESSAGE);
	}
	
	private void handleCancelBooking() {
	    Integer bookingId = promptInt("Enter Booking ID to cancel:");
	    if (bookingId == null) {
	        return;}
	    
	    if (WorkSystem.cancelBooking(bookingId)) {
	        JOptionPane.showMessageDialog(this, "Booking cancelled successfully.");} 
	    else { 
	    	showError("Booking not found!");}
	}

	private void handleSaveBookings() {
		if (WorkSystem.saveBookingsToFile()) {
			onReceiptCreated.accept("Bookings saved to bookings.txt.");
			JOptionPane.showMessageDialog(this, "Bookings saved to bookings.txt.");
		} else {
			showError("Failed to save bookings.txt.");
		}
	}

	private Integer promptInt(String message) {
		while (true) {
			String input = JOptionPane.showInputDialog(this, message);
			if (input == null) {
				return null;
			}
			try {
				return Integer.parseInt(input.trim());
			} catch (NumberFormatException ex) {
				showError("Invalid input! Please enter an integer.");
			}
		}
	}

	private void showError(String message) {
		JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
	}
}