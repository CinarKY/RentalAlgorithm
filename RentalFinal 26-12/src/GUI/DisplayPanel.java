package GUI;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.*;

import SystemAndMain.WorkSystem;

public class DisplayPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private final JTextArea outputArea = new JTextArea(20, 75);

	public DisplayPanel() {
		setLayout(new BorderLayout(8, 8));
		setBorder(BorderFactory.createTitledBorder("Display & Logs"));

		outputArea.setEditable(false);
		outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
		add(new JScrollPane(outputArea), BorderLayout.CENTER);

		JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
		JButton sortIdBtn = new JButton("Sort by ID");
		JButton sortPriceBtn = new JButton("Sort by Price");
		JButton avgPriceBtn = new JButton("Average Price");
		JButton showPropertiesBtn = new JButton("Show Properties");
		JButton showBookingsBtn = new JButton("Show Bookings");
		JButton clearDisplayBtn = new JButton("Clear Display");

		sortIdBtn.addActionListener(e -> showSortedById());
		sortPriceBtn.addActionListener(e -> showSortedByPrice());
		avgPriceBtn.addActionListener(e -> appendMessage(
				String.format("Average Price of Properties: %.1f", WorkSystem.calculateAveragePrice())
		));
		showPropertiesBtn.addActionListener(e -> showAllProperties());
		showBookingsBtn.addActionListener(e -> showAllBookings());
		clearDisplayBtn.addActionListener(e -> outputArea.setText(""));
		controls.add(sortIdBtn);
		controls.add(sortPriceBtn);
		controls.add(avgPriceBtn);
		controls.add(showPropertiesBtn);
		controls.add(showBookingsBtn);
		controls.add(clearDisplayBtn);
		add(controls, BorderLayout.SOUTH);
	}
	
	public void showAllProperties() {
	    outputArea.setText("All Properties:\n");
	    outputArea.append(WorkSystem.displayAllProperties());
	}
	
	public void showAllBookings() {
	    outputArea.setText("All Bookings:\n");
	    outputArea.append(WorkSystem.displayAllBookings());
	}

	public void showSortedById() {
		outputArea.setText("All Properties Sorted by ID (TreeSet + Comparable):\n");
		outputArea.append(WorkSystem.displayPropertiesSortedById());
	}
	
	public void showSortedByPrice() {
		outputArea.setText("All Properties Sorted by Price (TreeSet + Comparator):\n");
		outputArea.append(WorkSystem.displayPropertiesSortedByPrice());
	}

	public void appendMessage(String message) {
		outputArea.append("\n" + message + "\n");
		outputArea.setCaretPosition(outputArea.getDocument().getLength());
	}
}