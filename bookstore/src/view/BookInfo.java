package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import ui.Ui;

public class BookInfo extends JFrame {
	Ui viewui = new Ui();
	
	JLabel lbl_booktitle, lbl_division, lbl_author, lbl_cnt, lbl_price, lbl_cmbcnt;
	JTextArea tf_exp;
	String cnts[] = {"1","2"};
	JComboBox cmb_cnt;
	JButton btn_bookbuy, btn_main;
	ImageIcon img;
	
	public BookInfo(){
		setTitle("도서 정보");
		setSize(500, 530);
		setLayout(new BorderLayout());
		
		img = new ImageIcon(new ImageIcon("./datafiles/book/1.jpg").getImage()
				.getScaledInstance(190, 240, Image.SCALE_SMOOTH));
		
		JLabel lbl_booktitle = viewui.createtitLabel("문헌정보학 이론과 원칙");
		JLabel lbl_division = viewui.createLabel("총류");
		lbl_division.setFont(new Font("맑은 고딕", Font.BOLD, 20));
		lbl_division.setHorizontalAlignment(SwingConstants.CENTER);
		JLabel lbl_author = viewui.createLabel("저자 : 정동열, 김성진");
		JLabel lbl_cnt = viewui.createLabel("재고 : 10권");
		JLabel lbl_price = viewui.createLabel("가격 : 16000원");
		JLabel lbl_cmbcnt = viewui.createLabel("수량");
		JLabel lbl_exp = viewui.createLabel("설명");
		JLabel lbl_img = viewui.createLabel("");
		
		lbl_img.setIcon(img);
		
		cmb_cnt = new JComboBox(cnts);
		tf_exp = new JTextArea(5, 3);
		
		btn_bookbuy = viewui.createButton("주문");
		btn_main = viewui.createButton("취소");
		
		JPanel titP = new JPanel();
		JPanel contP = new JPanel();
		JPanel btnP = new JPanel();
		
		titP.setLayout(new FlowLayout(FlowLayout.LEFT));
		titP.add(lbl_booktitle);
		
		contP.setLayout(null);
		lbl_img.setBounds(10, 5, 190, 240);
		lbl_img.setBorder(BorderFactory.createLineBorder(Color.BLUE));
		lbl_division.setBounds(210, 5, 150, 40);
		lbl_author.setBounds(210, 50, 150, 40);
		lbl_cnt.setBounds(210, 100, 150, 40);
		lbl_price.setBounds(210, 150, 150, 40);
		lbl_cmbcnt.setBounds(210, 200, 50, 40);
		cmb_cnt.setBounds(250, 200, 150, 40);
		lbl_exp.setBounds(10, 250, 50, 40);
		tf_exp.setBounds(10, 285, 460, 100);
		
		contP.add(lbl_img);
		contP.add(lbl_division);
		contP.add(lbl_author);
		contP.add(lbl_cnt);
		contP.add(lbl_price);
		contP.add(lbl_cmbcnt);
		contP.add(cmb_cnt);
		contP.add(lbl_exp);
		contP.add(tf_exp);
		
		btnP.setLayout(new FlowLayout(FlowLayout.RIGHT));
		btnP.add(btn_bookbuy);
		btnP.add(btn_main);
		
		add(titP, BorderLayout.NORTH);
		add(contP, BorderLayout.CENTER);
		add(btnP, BorderLayout.SOUTH);
		
//		this.setVisible(true);
		setVisible(true);
	}
	
//	public static void main(String[] args) {
//		new BookInfo();
//	}
}
