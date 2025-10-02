package view;

import java.awt.BorderLayout;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import ui.Ui;

public class LoginView extends JFrame {
	Ui viewui = new Ui(); 
	JButton btn_login, btn_main;
	JTextField tf_id;
	JPasswordField tf_pw;
	
	public LoginView() {
		setTitle("로그인");
		setLayout(new BorderLayout());
		setSize(350, 250);
		
		JLabel lbl_tit = viewui.createtitLabel("로그인");
		JLabel lbl_id = viewui.createLabel("아이디");
		JLabel lbl_pw = viewui.createLabel("비밀번호");
		
		tf_id = new JTextField(20);
		tf_pw = new JPasswordField(20);
		
		btn_login = viewui.createButton("로그인");
		btn_main = viewui.createButton("메인");
		
		JPanel titP = new JPanel();
		JPanel contP = new JPanel();
		JPanel btnP = new JPanel();
		
		contP.setLayout(null);
		lbl_id.setBounds(10, 10, 100, 40);
		tf_id.setBounds(80, 10, 240, 40);
		lbl_pw.setBounds(10, 60, 100, 40);
		tf_pw.setBounds(80, 60, 240, 40);
		
		titP.add(lbl_tit);
		contP.add(lbl_id);
		contP.add(tf_id);
		contP.add(lbl_pw);
		contP.add(tf_pw);
		btnP.add(btn_login);
		btnP.add(btn_main);
		
		add(titP, BorderLayout.NORTH);
		add(contP, BorderLayout.CENTER);
		add(btnP, BorderLayout.SOUTH);
		
		setVisible(true);
	}
	
	public void loginListener(ActionListener listener) {
		btn_login.addActionListener(listener);
	}
	
	public void mainListener(ActionListener listener) {
		btn_main.addActionListener(listener);
	}
	
	public String getUserId() {
		return tf_id.getText().trim();
	}
	
	public String getUserPw() {
		return new String(tf_pw.getPassword());
	}
}
