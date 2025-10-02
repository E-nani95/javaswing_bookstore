package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import ui.Ui;

public class MainView extends JFrame {
	Ui viewui = new Ui();
	JButton btn_login, btn_join, btn_bookorder, btn_ordhistory, btn_bookinsert, btn_quit;
	JLabel lbl;

	String loginstate = "GUEST";
	String username = "";

	public MainView() {
		setTitle("메인");
		setSize(800, 540);
		setLayout(new BorderLayout());
		JLabel img = new JLabel(new ImageIcon(
				new ImageIcon("./datafiles/mainimg.jpg").getImage().getScaledInstance(786, 480, Image.SCALE_SMOOTH)));

		lbl = new JLabel("로그인 후 이용해주세요.", JLabel.CENTER);
		lbl.setFont(viewui.lblFont);
		lbl.setForeground(Color.WHITE);

		JPanel imgP = new JPanel();
		imgP.setLayout(null);
		img.setBounds(0, 0, 786, 480);
		lbl.setBounds(0, 0, 786, 480);
		imgP.add(lbl);
		imgP.add(img);

		add(imgP, BorderLayout.CENTER);

		JPanel btnP = new JPanel();
		btn_login = viewui.createButton("");
		btn_join = viewui.createButton("회원가입");
		btn_bookorder = viewui.createButton("도서주문");
		btn_ordhistory = viewui.createButton("주문내역");
		btn_bookinsert = viewui.createButton("도서등록");
		btn_quit = viewui.createButton("종료");
		
		setDefault();

		btnP.add(btn_login);
		btnP.add(btn_join);
		btnP.add(btn_bookorder);
		btnP.add(btn_ordhistory);
		btnP.add(btn_bookinsert);
		btnP.add(btn_quit);

		add(btnP, BorderLayout.SOUTH);

		setVisible(true);
	}

	public void setDefault() {
		if (loginstate.equals("USER")) {
			setUser();
		}else if(loginstate.equals("ADMIN")) {
			setAdmin();
		} else {
			lbl.setText("로그인 후 이용해주세요.");
			btn_login.setText("로그인");
			btn_join.setEnabled(true);
			btn_bookorder.setEnabled(false);
			btn_ordhistory.setEnabled(false);
			btn_bookinsert.setEnabled(false);
		}
	}

	public void setUser() {
		lbl.setText(username + "님 환영합니다.");
		btn_login.setText("로그아웃");
		btn_join.setEnabled(false);
		btn_bookorder.setEnabled(true);
		btn_ordhistory.setEnabled(true);
		btn_bookinsert.setEnabled(false);
	}
	
	public void setAdmin() {
		lbl.setText("관리자 페이지입니다.");
		btn_login.setText("로그아웃");
		btn_join.setEnabled(false);
		btn_bookorder.setEnabled(true);
		btn_ordhistory.setEnabled(true);
		btn_bookinsert.setEnabled(true);
	}

	public void setLoginState(String loginstate, String username) {
		this.loginstate = loginstate;
		this.username = username;
		setDefault();
	}
	
	public String getLoginBtnTxt() {
		return btn_login.getText().trim();
	}

	public void loginListener(ActionListener listener) {
		btn_login.addActionListener(listener);
	}

	public void joinListener(ActionListener listener) {
		btn_join.addActionListener(listener);
	}

	public void orderListener(ActionListener listener) {
		btn_bookorder.addActionListener(listener);
	}

	public void orderhistoryListener(ActionListener listener) {
		btn_ordhistory.addActionListener(listener);
	}

	public void addbookListener(ActionListener listener) {
		btn_bookinsert.addActionListener(listener);
	}

	public void quitListener(ActionListener listener) {
		btn_quit.addActionListener(listener);
	}
}
