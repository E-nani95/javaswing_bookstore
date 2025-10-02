package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import controller.BookDetailViewController;
import db.BookListDTO;
import ui.Message;
import ui.Ui;

public class BookListView extends JFrame {
	Ui viewui = new Ui();
	JComboBox cmb;
	JTextField search_tf;
	JButton btn_search, btn_main;
	String cmbtxts[] = { "도서명", "분류", "저자" };
	String col_names[] = { "No", "도서명", "분류", "저자", "수량", "가격" };
	DefaultTableModel dtm;
	JTable jt;
	JLabel bookimg_lbl, booktit_lbl, searchcnt_lbl;
	ImageIcon bookimg;
	JPanel contLP = new JPanel();
	JPanel contRP = new JPanel();

	public BookListView() {
		setTitle("도서목록");
		setSize(800, 440);
		setLayout(new BorderLayout());

		JPanel titP = new JPanel();
		JPanel titsubP = new JPanel();
		JPanel contP = new JPanel();
		


		JLabel tit_lbl = viewui.createtitLabel("도서 목록");
		JLabel search_lbl = viewui.createLabel("검색");
		cmb = new JComboBox(cmbtxts);
		search_tf = viewui.createTextfield(10);
		btn_search = viewui.createButton("검색");
		btn_main = viewui.createButton("메인");
		tit_lbl.setHorizontalAlignment(SwingConstants.CENTER);

		titP.setLayout(new GridLayout(2, 1, 0, 0));
		titsubP.setLayout(new FlowLayout(FlowLayout.RIGHT));
		titsubP.add(search_lbl);
		titsubP.add(cmb);
		titsubP.add(search_tf);
		titsubP.add(btn_search);
		titsubP.add(btn_main);
		
		contP.setLayout(null);		
		dtm = new DefaultTableModel(col_names, 0) {    
			public boolean isCellEditable(int rowIndex, int mColIndex) {return false;}
	    };
		jt = new JTable(dtm);
		JScrollPane jsp = new JScrollPane();
		jsp.setViewportView(jt);
		jsp.setPreferredSize(new Dimension(580, 294));
		contLP.add(jsp);
		contLP.setBounds(0, 0, 580, 300);

//		bookimg = new ImageIcon(new ImageIcon("./datafiles/book/1.jpg").getImage()
//				.getScaledInstance(200, 240, Image.SCALE_SMOOTH));
//		bookimg_lbl = viewui.createLabel("");
//		bookimg_lbl.setIcon(bookimg);
//		booktit_lbl = viewui.createLabel("문헌정보학 이론과 원칙");
//		searchcnt_lbl = viewui.createLabel("검색 건수 : 100권");
//		
//		contRP.add(bookimg_lbl);
//		contRP.add(booktit_lbl);
//		contRP.add(searchcnt_lbl);

		contRP.setBounds(580, 0, 200, 300);

		jt.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {					

				System.out.println(jt.getSelectedRow());
				int select_row=jt.getSelectedRow();
				if(select_row!= -1) {
					int select_no=(int) dtm.getValueAt(select_row, 0);
					String select_name=(String) dtm.getValueAt(select_row, 1);
					int select_count=(int) dtm.getValueAt(select_row, 4);
					List(select_no,select_name,select_count);
				}
				
				if(e.getClickCount() == 2) {
					Message msg = new Message();
					msg.infoMessage("세부정보 페이지로 이동합니다.");
					int double_no = (int)dtm.getValueAt(select_row, 0);
					//아니면 그냥 b_no만 줘서 Detail에서 select하거나
					BookDetailView bookDetailView = new BookDetailView(double_no);
					BookDetailViewController bdc = new BookDetailViewController(bookDetailView);
					bdc.plz(double_no);
					bookDetailView.setVisible(true);
				}
				
			}

		});
		
		titP.add(tit_lbl);
		titP.add(titsubP);
		contP.add(contLP);
		contP.add(contRP);

		add(titP, BorderLayout.NORTH);
		add(contP, BorderLayout.CENTER);

		setVisible(true);
	}
	public void mainListener(ActionListener listener) {
//		System.out.println("test2");
		btn_main.addActionListener(listener);
	}
	public void searchListener(ActionListener listener) {
		btn_search.addActionListener(listener);
	}
	
	public String getcmb() {
		return new String ((String) cmb.getSelectedItem());
	}
	
	public String getsearch() {
		return new String(search_tf.getText());
	}
	
	public void updateTable(BookListDTO[] bookListDto) {
		dtm.setRowCount(0);
		
		for(BookListDTO book : bookListDto) {
			Object[] rowData={
				book.getB_no(),
				book.getB_name(),
				book.getD_name(),
				book.getB_author(),
				book.getB_count(),
				book.getB_price()
			};
			
			
			dtm.addRow(rowData);

//			dtm.getTableModelListeners();
			
		}
	}
	
	private void List(int b_no, String b_name, int b_count) {
		contRP.removeAll();
		// 벡인드 경로로 바꿔야함
		//아니면 이지를 그대로 전달하던가
//		bookimg = new ImageIcon(new ImageIcon("./datafiles/book/"+b_no+".jpg").getImage().getScaledInstance(200, 240, Image.SCALE_SMOOTH));
		bookimg = new ImageIcon(new ImageIcon("./datafiles/book/"+b_name+".jpg").getImage().getScaledInstance(200, 240, Image.SCALE_SMOOTH));
		bookimg_lbl = viewui.createLabel("");
		bookimg_lbl.setIcon(bookimg);
		booktit_lbl = viewui.createLabel(b_name+"");
		searchcnt_lbl = viewui.createLabel("  남은 수량 : "+b_count+"권");
		
		contRP.add(bookimg_lbl);
		contRP.add(booktit_lbl);
		contRP.add(searchcnt_lbl);
		
        contRP.revalidate(); // 레이아웃을 다시 계산
        contRP.repaint();    // 화면을 다시 그림
	}
}
