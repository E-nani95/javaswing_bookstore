package ui;

import javax.swing.JOptionPane;

public class Message {
	public void infoMessage(String msgtxt) {
		JOptionPane.showMessageDialog(null, msgtxt, "경고", JOptionPane.INFORMATION_MESSAGE);
	}
	
	public void errorMessage(String msgtxt) {
		JOptionPane.showMessageDialog(null, msgtxt, "경고", JOptionPane.ERROR_MESSAGE);
	}
}
