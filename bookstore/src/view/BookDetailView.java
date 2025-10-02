package view;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import db.BookDetailDTO;
import db.BookListDTO;
import ui.LoginSession;
import ui.Message;

public class BookDetailView extends JFrame{
	
	String bno;
	String bauthor;
	int bcount;
	int bprice;
	JTextArea bexp; 
	JLabel title,author,count,price,quant,explain,dname;
	JComboBox qCombo;
	JPanel exP;
	JPanel infoP;
	JButton btn_order,btn_main;
	
	public BookDetailView(int b_no) {
		setTitle("도서 정보");
		setSize(440, 530);
		setLayout(null);
		
		title=new JLabel();
		JPanel titleP = new JPanel();
		title.setFont(new Font("맑은 고딕", Font.BOLD, 25));
		titleP.add(title);
		
		bexp= new JTextArea(20, 10);
		JPanel imgP = new JPanel();

		ImageIcon image = new ImageIcon("datafiles/book/"+ b_no +".jpg");
		JLabel imgL = new JLabel(image);
		imgP.add(imgL);
		
		exP=new JPanel();
		infoP = new JPanel();
//		infoP.setSize(150, 250);
		infoP.setLayout(null);
		dname = new JLabel();
		author = new JLabel();
		count = new JLabel();
		price = new JLabel();
		quant = new JLabel();
		qCombo = new JComboBox();
		explain = new JLabel();
		
		dname.setFont(new Font("맑은 고딕", Font.BOLD, 22));
		author.setFont(new Font("맑은 고딕", Font.BOLD, 17));
		count.setFont(new Font("맑은 고딕", Font.BOLD, 17));
		price.setFont(new Font("맑은 고딕", Font.BOLD, 17));
		bexp.setFont(new Font("맑은 고딕", Font.PLAIN, 13));
		explain.setFont(new Font("맑은 고딕", Font.BOLD, 17));
		qCombo.setFont(new Font("맑은 고딕", Font.PLAIN, 17));
		quant.setFont(new Font("맑은 고딕", Font.BOLD, 17));
		
		

		
		dname.setBounds(10, 20, 130, 20);//40차이 나머지 30
		author.setBounds(10, 70, 130, 20);
		count.setBounds(10, 100, 130, 20);
		price.setBounds(10, 130, 130, 20);
		quant.setBounds(10, 160, 50, 20);
		qCombo.setBounds(55, 160, 80, 20);
		explain.setBounds(10, 200, 100, 20);
		bexp.setBounds(10, 40, 400, 80);

		
		JPanel btnP = new JPanel();
		btn_order = new JButton("주문");
		btn_main = new JButton("뒤로");
		
		btnP.setLayout(new FlowLayout(FlowLayout.RIGHT));
		btnP.add(btn_order);
		btnP.add(btn_main);

		titleP.setBounds(10, 10, 400, 50);
//		titleP.setBackground(Color.BLACK);
		add(titleP);
		imgP.setBounds(10, 60, 200, 270);
		add(imgP);
		infoP.setBounds(220, 60, 150, 270);
		add(infoP);
		exP.setBounds(10, 330, 400, 110);
		add(exP);
		btnP.setBounds(10, 445, 400, 50);
//		btnP.setBackground(Color.BLUE);
		add(btnP);
		setVisible(true);
	}
	
	public void updateDetail(BookDetailDTO book) {
		infoP.removeAll();
		exP.removeAll();
		LoginSession session = LoginSession.getLoginSession();
		Message msg = new Message();
//		msg.errorMessage(book.getB_name());
//		System.out.println("uno: "+book.getB_no()+"uname: "+book.getB_name()+"author: "+book.getB_author()+"count: "+book.getB_count()+"price: "+book.getB_price());
		title.setText(book.getB_name());
		dname.setText(book.getD_name());
		author.setText("저자 : " + book.getB_author());
		count.setText("재고 : " + book.getB_count() + "권");
		price.setText("가격 : " + book.getB_price() + "원");;
		quant.setText("수량");
		
		session.setB_name(book.getB_name());
		session.setB_no(book.getB_no());
		session.setB_price(book.getB_price());
		
		
		qCombo.removeAllItems();
		for(int i = 0; i < book.getB_count(); i++) {
			qCombo.addItem(String.valueOf(i+1));
		}
		qCombo.setSelectedIndex(0);
		int defaultValue = Integer.parseInt(qCombo.getSelectedItem().toString());
		session.setSelect_count(defaultValue);
		qCombo.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				Object select_combo = qCombo.getSelectedItem();
				System.out.println("선택!!! "+select_combo);
				int change_int =Integer.parseInt(select_combo.toString());

				System.out.println("++++++++++++"+change_int+"+++++++++");
				session.setSelect_count(change_int);
				
			}
		});
		
//		qCombo.addItem(cmb); 
		explain.setText("설명");
		bexp.setText(book.getB_exp());
		
		bexp.setLineWrap(true);
		
		infoP.add(author);
		infoP.add(dname);
		infoP.add(count);
		infoP.add(price);
		infoP.add(quant);
		infoP.add(qCombo);
		
		exP.add(explain);
		exP.add(bexp);
		
	    infoP.revalidate(); // 레이아웃을 다시 계산
	    infoP.repaint();    // 패널을 다시 그림
	    
	    exP.revalidate();
	    exP.repaint();
			
		}
	
	public void orderListener(ActionListener listener) {
		btn_order.addActionListener(listener);
	}
	
	public void mainListener(ActionListener listener) {
		btn_main.addActionListener(listener);
	}
	
}
