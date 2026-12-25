package GUI;

import java.awt.FlowLayout;
import javax.swing.*;

import Is_A_Classes.Property;
import SystemAndMain.WorkSystem;

public class SearchFrame extends JFrame {

	public SearchFrame() {
		super("Search Property");
		setLayout(new FlowLayout(FlowLayout.LEFT, 8, 8));
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		JTextField idField = new JTextField(10);
		JButton searchBtn = new JButton("Search");

		add(new JLabel("Property ID:"));
		add(idField);
		add(searchBtn);

		searchBtn.addActionListener(e -> {
			try {
				int id = Integer.parseInt(idField.getText().trim());
				Property p = WorkSystem.searchProperty(id);
				if (p != null) {
					JOptionPane.showMessageDialog(this, p.toString(), "Property Found", JOptionPane.INFORMATION_MESSAGE);
				} else {
					JOptionPane.showMessageDialog(this, "Property ID not found.", "Not Found", JOptionPane.WARNING_MESSAGE);
				}
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "Please enter a valid integer ID.", "Error", JOptionPane.ERROR_MESSAGE);
			}
		});

		pack();
		setLocationRelativeTo(null);
	}
}