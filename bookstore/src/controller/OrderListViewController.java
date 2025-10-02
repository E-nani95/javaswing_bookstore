package controller;

import java.util.concurrent.CompletableFuture;

import javax.swing.SwingUtilities;

import db.BookListDTO;
import db.OrderListDTO;
import db.OrderRecodeDTO;
import ui.LoginSession;
import ui.Message;
import ui.API.OrderListAPI;
import ui.API.OrderListDeleteAPI;
import view.MainView;
import view.OrderListView;

public class OrderListViewController {
	OrderListView orderView;
	MainView mView;
	Message msg=new Message();
	OrderListAPI api_list = new OrderListAPI();
	OrderListDeleteAPI api_delete = new OrderListDeleteAPI();
	LoginSession session = LoginSession.getLoginSession();
	
	public OrderListViewController(OrderListView orderView, MainView mView) {
		this.orderView = orderView;
		this.mView = mView;
		orderlistProcess();
		orderView.deleteListener(e -> orderdeleteProcess());
		orderView.mainListener(e -> backToMain());

	}
	
	private void orderlistProcess() {

		CompletableFuture<OrderListDTO[]> search_result = api_list.orderlist(new OrderRecodeDTO(session.getU_no()));
		search_result.thenAccept(searchDto ->{
			if(searchDto != null) {
				SwingUtilities.invokeLater(() -> {
					sendAgainView(searchDto);
				});
		}else{
			SwingUtilities.invokeLater(()->{
				msg.errorMessage("일치하는 정보가 없습니다.");
			});
			} 
		});
		
		search_result.exceptionally(error -> {
            SwingUtilities.invokeLater(() -> {
                msg.errorMessage("서버 접속에 실패했습니다: " + error.getMessage());
            });
            return null;
        });
		
		
	}
	
	private void orderdeleteProcess() {
		OrderListDTO old = orderView.deleteTable(session.getSelect_name(), session.getU_no());
		CompletableFuture<OrderListDTO> search_result = api_delete.orderdelete(old);
		search_result.thenAccept(searchDto ->{
			if(searchDto != null) {
				SwingUtilities.invokeLater(() -> {
//					sendAgainView(searchDto);
					msg.errorMessage("삭제를 완료하였습니다.");
					orderlistProcess();
					
//					sendAgainView(searchDto);
				});
		}else{
			SwingUtilities.invokeLater(()->{
				msg.errorMessage("일치하는 정보가 없습니다.");
			});
			} 
		});
		
		search_result.exceptionally(error -> {
            SwingUtilities.invokeLater(() -> {
                msg.errorMessage("서버 접속에 실패했습니다: " + error.getMessage());
            });
            return null;
        });
		
		
	}
	
	public void sendAgainView(OrderListDTO[] orderListDTO) {
		orderView.updateTable(orderListDTO);
	}
	
	public void sendAgainDelete() {
		orderView.RenewTable();
	}
	
	private void backToMain() {
		msg.infoMessage("Main Page로 돌아갑니다.");
		orderView.dispose();
		mView.setVisible(true);
	}
	
}
