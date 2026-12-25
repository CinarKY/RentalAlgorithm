package GUI;

import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.*;

import Is_A_Classes.HotelRoom;
import Is_A_Classes.House;
import Is_A_Classes.Property;
import SystemAndMain.DuplicatePropertyException;
import SystemAndMain.WorkSystem;

/**
 * Panel providing Add, Remove, and Search buttons for properties.
 */
public class PropertyPanel extends JPanel {

	private static final String PROPERTY_FILE = "properties.txt";
	private final Runnable onDataChanged;

	public PropertyPanel(Runnable onDataChanged) {
		this.onDataChanged = onDataChanged;
		setLayout(new FlowLayout(FlowLayout.LEFT, 8, 6));
		setBorder(BorderFactory.createTitledBorder("Properties"));

		JButton addPropBtn = new JButton("Add Property");
		JButton removePropBtn = new JButton("Remove Property");
		JButton searchPropBtn = new JButton("Search Property");

		addPropBtn.addActionListener(e -> handleAddProperty());
		removePropBtn.addActionListener(e -> handleRemoveProperty());
		searchPropBtn.addActionListener(e -> new SearchFrame().setVisible(true));

		add(addPropBtn);
		add(removePropBtn);
		add(searchPropBtn);
	}

	private void handleAddProperty() {
		String[] types = { "2 - House", "1 - Hotel Room" };
		int choice = JOptionPane.showOptionDialog(
		        this,
		        "Select property type:",
		        "Add Property",
		        JOptionPane.DEFAULT_OPTION,
		        JOptionPane.PLAIN_MESSAGE, // also removes the Duke icon
		        null,
		        types,
		        types[1] // highlights "1 - Hotel Room" by default
		);
		if (choice == JOptionPane.CLOSED_OPTION) {
		    return;
		}

		Integer id = promptInt("Enter Property Id:");
		if (id == null) {
			return;
		}

		JTextField cityField = new JTextField();
		JTextField streetField = new JTextField();
		JTextField priceField = new JTextField();

		JPanel basePanel = new JPanel(new GridLayout(0, 2, 6, 6));
		basePanel.add(new JLabel("City (single word):"));
		basePanel.add(cityField);
		basePanel.add(new JLabel("Street (single word):"));
		basePanel.add(streetField);
		basePanel.add(new JLabel("Base Price:"));
		basePanel.add(priceField);

		JTextField roomsField = new JTextField();
		JCheckBox poolCheckBox = new JCheckBox("Has Pool");
		JComboBox<String> roomTypeBox = new JComboBox<>(new String[] { "Single", "Double" });

		if (choice == 0) {
			basePanel.add(new JLabel("Number of Rooms:"));
			basePanel.add(roomsField);
			basePanel.add(new JLabel("Pool:"));
			basePanel.add(poolCheckBox);
		} else {
			basePanel.add(new JLabel("Room Type:"));
			basePanel.add(roomTypeBox);
		}

		int result = JOptionPane.showConfirmDialog(
				this, basePanel, "Property Details", JOptionPane.OK_CANCEL_OPTION
		);
		if (result != JOptionPane.OK_OPTION) {
			return;
		}

		String city = cityField.getText().trim();
		String street = streetField.getText().trim();
		if (city.isEmpty() || street.isEmpty() || city.contains(" ") || street.contains(" ")) {
			showError("City and Street must be non-empty single words.");
			return;
		}

		double basePrice;
		try {
			basePrice = Double.parseDouble(priceField.getText().trim());
			if (basePrice < 0) {
				showError("Base price cannot be negative.");
				return;
			}
		} catch (NumberFormatException ex) {
			showError("Invalid input! Please enter a valid number for Base Price.");
			return;
		}

		Property prop;
		if (choice == 0) {
			int rooms;
			try {
				rooms = Integer.parseInt(roomsField.getText().trim());
			} catch (NumberFormatException ex) {
				showError("Invalid input! Please enter an integer for Number of Rooms.");
				return;
			}
			prop = new House(id, city, street, basePrice, rooms, poolCheckBox.isSelected());
		} else {
			String roomType = (String) roomTypeBox.getSelectedItem();
			prop = new HotelRoom(id, city, street, basePrice, roomType);
		}

		try {
			if (WorkSystem.addProperty(prop)) {
				onDataChanged.run();
				JOptionPane.showMessageDialog(
						this,
						"Property " + id + " added and saved to " + PROPERTY_FILE + "!"
				);
			}
		} catch (DuplicatePropertyException ex) {
			showError(ex.getMessage());
		}
	}

	private void handleRemoveProperty() {
		Integer removeId = promptInt("Enter Property ID to remove:");
		if (removeId == null) {
			return;
		}

		if (WorkSystem.removeProperty(removeId)) {
			onDataChanged.run();
			JOptionPane.showMessageDialog(
					this,
					"Property " + removeId + " removed and " + PROPERTY_FILE + " updated!"
			);
		} else {
			showError("Property ID not found.");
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