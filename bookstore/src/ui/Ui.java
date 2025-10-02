package ui;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class Ui {
	public Font btnFont = new Font("맑은 고딕", Font.BOLD, 15);
	public Font lblFont = new Font("맑은 고딕", Font.BOLD, 30);
	public Font contFont = new Font("맑은 고딕:", Font.BOLD, 15);

	public JButton createButton(String txt) {
		JButton btn = new JButton(txt);
		btn.setFont(btnFont);
		btn.setBackground(Color.LIGHT_GRAY);
		return btn;
	}

	public JLabel createLabel(String txt) {
		JLabel lbl = new JLabel(txt);
		lbl.setFont(contFont);
		return lbl;
	}

	public JLabel createtitLabel(String txt) {
		JLabel lbl = new JLabel(txt);
		lbl.setFont(lblFont);
		return lbl;
	}

	public JTextField createTextfield(int maxlen) {
		JTextField tf = new JTextField(maxlen);
		return tf;
	}
}
