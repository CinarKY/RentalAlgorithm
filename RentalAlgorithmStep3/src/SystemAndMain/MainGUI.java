package SystemAndMain;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;

import GUI.BookingPanel;
import GUI.PropertyPanel;

public class MainGUI extends JFrame {

	private static final String PROPERTY_FILE = "properties.txt";

	public MainGUI() {
		super("Property & Booking Management System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout(10, 10));

		DisplayPanel displayPanel = new DisplayPanel();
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

		displayPanel.showSortedById();
		pack();
		setLocationRelativeTo(null);
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new MainGUI().setVisible(true));
	}
}