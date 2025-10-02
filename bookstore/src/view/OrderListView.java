package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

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
import db.OrderListDTO;
import ui.LoginSession;
import ui.Message;
import ui.Ui;

public class OrderListView extends JFrame {
	Ui viewui = new Ui();
	JButton btn_delete, btn_main;
	String col_names[] = { "No", "도서명", "구매일자", "구매수량", "총금액" };
	DefaultTableModel dtm;
	JTable jt;
	Message msg = new Message();
	LoginSession session = LoginSession.getLoginSession();

	public OrderListView() {
		setTitle("도서 주문 목록");
		setSize(600, 440);
		setLayout(new BorderLayout());

		JPanel titP = new JPanel();
		JPanel contP = new JPanel();
		JPanel btnP = new JPanel();

		JLabel tit_lbl = viewui.createtitLabel("도서 주문 목록");
		btn_delete = viewui.createButton("삭제");
		btn_main = viewui.createButton("메인");

		titP.add(tit_lbl);
				
		dtm = new DefaultTableModel(col_names, 0);
		jt = new JTable(dtm) {			public boolean isCellEditable(int rowIndex, int mColIndex) {return false;}};
		JScrollPane jsp = new JScrollPane();
		jsp.setViewportView(jt);
		jsp.setPreferredSize(new Dimension(580, 294));
		
		jt.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {					

				System.out.println(jt.getSelectedRow());
				int select_row=jt.getSelectedRow();
				if(select_row!= -1) {
					String select_name=(String) dtm.getValueAt(select_row, 1);
					session.setSelect_name(select_name);
//					msg.infoMessage(session.getSelect_name());
				}
				
			}

		});
		
		contP.add(jsp);
		
//		btnP.setLayout(new FlowLayout(FlowLayout.RIGHT));
//		btnP.add(btn_delete);
//		btnP.add(btn_main);
		
		btnP.setLayout(new FlowLayout(FlowLayout.RIGHT));
		btnP.add(btn_delete);
		btnP.add(btn_main);

//		btnP.setBackground(Color.RED);
		
		add(titP, BorderLayout.NORTH);
		add(contP, BorderLayout.CENTER);
		add(btnP, BorderLayout.SOUTH);

		setVisible(true);
		
//		this.setVisible(true);
	}
	
	public void mainListener(ActionListener listener) {
		btn_main.addActionListener(listener);
	}
	public void deleteListener(ActionListener listener) {
		btn_delete.addActionListener(listener);
	}
	
	public void updateTable(OrderListDTO[] orderListDto) {
		dtm.setRowCount(0);
		int i = 1;
		for(OrderListDTO order : orderListDto) {

			Object[] rowData={
//				order.getU_no(),
				i,
				order.getB_name(),
				order.getDate(),
				order.getO_count(),
				order.getTotal_price()
			};
			
			
			dtm.addRow(rowData);
			i++;
//			dtm.getTableModelListeners();
			
		}
	}
	
	public OrderListDTO deleteTable(String b_name, int u_no) {
		OrderListDTO old = new OrderListDTO();
		old.setB_name(b_name);
		old.setU_no(u_no);
		return old;
		
	}
	
	public void RenewTable() {
		new OrderListView();
	}
	
//	public static void main(String[] args) {
//		new OrderListView();
//	}
}
