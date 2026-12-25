package GUI;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;

import SystemAndMain.PropertyListener;
import SystemAndMain.WorkSystem;

/**
 * Main application JFrame implementing PropertyListener to react to WorkSystem events.
 */
public class MainGUI extends JFrame implements PropertyListener {

	private static final long serialVersionUID = 1L;
	private static final String PROPERTY_FILE = "properties.txt";
	private static final String BOOKING_FILE = "bookings.txt";
	private final DisplayPanel displayPanel;

	public MainGUI() {
		super("Property & Booking Management System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout(10, 10));

		displayPanel = new DisplayPanel();
		PropertyPanel propertyPanel = new PropertyPanel(displayPanel::showSortedById);
		BookingPanel bookingPanel = new BookingPanel(displayPanel::appendMessage);

		JPanel topPanel = new JPanel(new GridLayout(1, 2, 8, 8));
		topPanel.add(propertyPanel);
		topPanel.add(bookingPanel);

		add(topPanel, BorderLayout.NORTH);
		add(displayPanel, BorderLayout.CENTER);

		if (WorkSystem.readPropertiesFromFile(PROPERTY_FILE)) {
			displayPanel.appendMessage("Properties loaded from " + PROPERTY_FILE + ".");
		} else {
			displayPanel.appendMessage(PROPERTY_FILE + " not found or empty. Starting fresh.");
		}

		if (WorkSystem.readBookingsFromFile(BOOKING_FILE)) {
			displayPanel.appendMessage("Bookings loaded from " + BOOKING_FILE + ".");
		} else {
			displayPanel.appendMessage(BOOKING_FILE + " not found or empty.");
		}

		WorkSystem.addListener(this);
		displayPanel.showSortedById();
		pack();
		setLocationRelativeTo(null);
	}

	@Override
	public void onSystemChanged(String message) {
		displayPanel.appendMessage("[EVENT] " + message);
	}
}