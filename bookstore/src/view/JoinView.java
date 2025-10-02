package view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import ui.Ui;

public class JoinView extends JFrame {
	Ui viewui = new Ui();
	JTextField tf_id, tf_pw, tf_name;
	JButton btn_join, btn_main, btn_chkid;
	
	public JoinView() {
		setTitle("회원가입");
		setLayout(new BorderLayout());
		setSize(400, 250);
		JLabel lbl_tit = viewui.createtitLabel("회원가입");
		JLabel lbl_id = viewui.createLabel("아이디");
		JLabel lbl_pw = viewui.createLabel("비밀번호");
		JLabel lbl_name = viewui.createLabel("성명");
		tf_id= viewui.createTextfield(20);
		tf_pw= viewui.createTextfield(20);
		tf_name= viewui.createTextfield(20);
		btn_join=viewui.createButton("가입");
		btn_main=viewui.createButton("취소");
		
		JPanel titP = new JPanel();
		JPanel contP = new JPanel();
		JPanel btnP = new JPanel();
		
		btn_chkid = viewui.createButton("중복확인");
		
		contP.setLayout(null);
		lbl_id.setBounds(20, 10, 80, 30);
		tf_id.setBounds(90, 10, 150, 30);
		btn_chkid.setBounds(250, 7, 120, 35);
		lbl_pw.setBounds(20, 45, 80, 30);
		tf_pw.setBounds(90, 45, 230, 30);
		lbl_name.setBounds(20, 80, 80, 30);
		tf_name.setBounds(90, 80, 230, 30);
		
		titP.add(lbl_tit);
		contP.add(lbl_id);
		contP.add(tf_id);
		contP.add(btn_chkid);
		contP.add(lbl_pw);
		contP.add(tf_pw);
		contP.add(lbl_name);
		contP.add(tf_name);
		btnP.add(btn_join);
		btnP.add(btn_main);
		
		add(titP, BorderLayout.NORTH);
		add(contP, BorderLayout.CENTER);
		add(btnP, BorderLayout.SOUTH);
		
		setVisible(true);
	}
	
	public void joinListener(ActionListener listener) {
		btn_join.addActionListener(listener);
	}
	public void duplicateListener(ActionListener listener) {
		btn_chkid.addActionListener(listener);
	}
	
	public void mainListener(ActionListener listener) {
		btn_main.addActionListener(listener);
	}
	
	public String getUserId() {
		return tf_id.getText().trim();
	}
	
	public String getUserPw() {
		return tf_pw.getText().trim();
	}
	
	public String getUserName() {
		return tf_name.getText();
	}
}
