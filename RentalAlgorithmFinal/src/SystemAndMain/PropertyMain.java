package SystemAndMain;

import javax.swing.SwingUtilities;
import GUI.MainGUI;

public class PropertyMain {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			MainGUI gui = new MainGUI();
			gui.setVisible(true);
		});
	}
}