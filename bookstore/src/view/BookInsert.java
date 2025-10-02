package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import ui.Ui;

public class BookInsert extends JFrame {
	Ui viewui = new Ui();
	
	JTextField tf_booktitle, tf_author, tf_cnt, tf_price, tf_imagepath;
	JTextArea tf_exp;
	String divisions[] = {"총류","철학","종교","사회과학","자연과학","기술과학","예술","언어","문학","역사"};
	JComboBox cmb_division;
	JButton btn_bookinsert, btn_main, btn_img;
	ImageIcon selectImg;
	JLabel lbl_img = viewui.createLabel("");
	
	public BookInsert(){
		setTitle("도서 등록");
		setSize(500, 530);
		setLayout(new BorderLayout());
		
		JLabel lbl_tit = viewui.createtitLabel("도서 등록");
		JLabel lbl_booktitle = viewui.createLabel("도서명");
		JLabel lbl_division = viewui.createLabel("분류");
		JLabel lbl_author = viewui.createLabel("저자");
		JLabel lbl_cnt = viewui.createLabel("수량");
		JLabel lbl_price = viewui.createLabel("가격");
		JLabel lbl_exp = viewui.createLabel("설명");
		
//		JLabel lbl_imgpath=viewui.createLabel("선택된 파일이 없습니다.");
//		lbl_img.add(selectButton, BorderLayout.SOUTH);
		tf_booktitle = viewui.createTextfield(20);
		cmb_division = new JComboBox(divisions);
		tf_author = viewui.createTextfield(20);
		tf_cnt = viewui.createTextfield(20);
		tf_price = viewui.createTextfield(20);
		tf_exp = new JTextArea(5, 3);
//		tf_imagepath = new JTextField("선택된 파일이 없습니다.");
//		tf_imagepath.setEditable(false);
		
		btn_img=viewui.createButton("파일첨부");
		btn_bookinsert = viewui.createButton("등록");
		btn_main = viewui.createButton("취소");
		
		JPanel titP = new JPanel();
		JPanel contP = new JPanel();
		JPanel btnP = new JPanel();
		
		titP.add(lbl_tit);
		
		contP.setLayout(null);
		lbl_img.setBounds(10, 5, 190, 240);
//		lbl_imgpath.setBounds(10, 5, 190, 140);
		btn_img.setBounds(100, 250, 95, 30);
//		lbl_img.setBorder(BorderFactory.createLineBorder(Color.BLUE));
		lbl_booktitle.setBounds(210, 5, 50, 40);
		tf_booktitle.setBounds(270, 5, 200, 40);
		lbl_division.setBounds(210, 50, 50, 40);
		cmb_division.setBounds(270, 50, 200, 40);
		lbl_author.setBounds(210, 100, 50, 40);
		tf_author.setBounds(270, 100, 200, 40);
		lbl_cnt.setBounds(210, 150, 50, 40);
		tf_cnt.setBounds(270, 150, 200, 40);
		lbl_price.setBounds(210, 200, 50, 40);
		tf_price.setBounds(270, 200, 200, 40);
		lbl_exp.setBounds(10, 250, 50, 40);
		tf_exp.setBounds(10, 285, 460, 100);
		
		contP.add(lbl_img);
//		contP.add(lbl_imgpath);
		contP.add(btn_img);
		contP.add(lbl_booktitle);
		contP.add(tf_booktitle);
		contP.add(lbl_division);
		contP.add(cmb_division);
		contP.add(lbl_author);
		contP.add(tf_author);
		contP.add(lbl_cnt);
		contP.add(tf_cnt);
		contP.add(lbl_price);
		contP.add(tf_price);
		contP.add(lbl_exp);
		contP.add(tf_exp);
		

		
		btnP.setLayout(new FlowLayout(FlowLayout.RIGHT));
		btnP.add(btn_bookinsert);
		btnP.add(btn_main);
		
		
		
		add(titP, BorderLayout.NORTH);
		add(contP, BorderLayout.CENTER);
		add(btnP, BorderLayout.SOUTH);
		
		setVisible(true);
	}
	
//	public static void main(String[] args) {
//		new BookInsert();
//	}
	
	public void imgBtnListener(ActionListener listener) {
		btn_img.addActionListener(listener);
	}
	public void insertListener(ActionListener listener) {
		btn_bookinsert.addActionListener(listener);
	}
	
	public void mainListener(ActionListener listener) {
		btn_main.addActionListener(listener);
	}
	
	public void showImg(String path) {
		selectImg=new ImageIcon(new ImageIcon(path).getImage().getScaledInstance(200, 240, Image.SCALE_SMOOTH));
		lbl_img.setIcon(selectImg);
	}
	
	public String getBooktitle() {
		return tf_booktitle.getText();
	}
	
	public String getDivision() {
		return cmb_division.getSelectedItem().toString();
	}
	public String getAuthor() {
		return tf_author.getText();
	}
	public int getCnt() {
		return Integer.parseInt(tf_cnt.getText());
	}
	
	public int getPrice() {
		return Integer.parseInt(tf_price.getText());
	}
	
	public String getExp() {
		return tf_exp.getText();
	} 
}
