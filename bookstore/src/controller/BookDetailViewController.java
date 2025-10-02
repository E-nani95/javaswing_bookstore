package controller;

import java.util.concurrent.CompletableFuture;

import javax.swing.SwingUtilities;

import db.BookDetailDTO;
import db.BookListDTO;
import db.OrderRecodeDTO;
import ui.LoginSession;
import ui.Message;
import ui.API.BookDetailAPI;
import ui.API.BookListAPI;
import ui.API.OrderRecodeAPI;
import view.BookDetailView;
import view.BookListView;
import view.JoinView;
import view.MainView;

public class BookDetailViewController {
	BookDetailView detailView;
	BookListView bookView;
	Message msg=new Message();
	BookDetailAPI api = new BookDetailAPI();
	OrderRecodeAPI api_order = new OrderRecodeAPI();
	LoginSession session = LoginSession.getLoginSession();
	
	public BookDetailViewController(BookDetailView bookDetailView) {
		this.detailView=bookDetailView;
		detailView.orderListener(e->orderRecode());
		detailView.mainListener(e->backToMain());
	}

	
	public void plz(int b_no) {
		if(b_no == 0) {
			msg.errorMessage("b_no 없음");
			return;
		}
		CompletableFuture<BookDetailDTO> detail_result = api.Detail(new BookDetailDTO(b_no));
		detail_result.thenAccept(detailDto ->{
			if(detailDto != null) {
				SwingUtilities.invokeLater(() -> {
					sendAgainView(detailDto);
				});
		}else{
			SwingUtilities.invokeLater(()->{
				msg.errorMessage("일치하는 정보가 없습니다.");
			});
			} 
		});
		
		detail_result.exceptionally(error -> {
            SwingUtilities.invokeLater(() -> {
                msg.errorMessage("서버 접속에 실패했습니다: " + error.getMessage());
            });
            return null;
        });
	}
	
	private void backToMain() {
		msg.infoMessage("도서목록으로 돌아갑니다.");
		detailView.dispose();
//		bookView.setVisible(true);
	}
	
	public void sendAgainView(BookDetailDTO bookDetailDTO) {
		detailView.updateDetail(bookDetailDTO);
	}
	
	private void orderRecode() {
		System.out.println("@@@@ "+session.getU_no()+" : "+session.getB_no()+" : "+session.getSelect_count());
		orderrecode(new OrderRecodeDTO(session.getU_no(),session.getB_no(),session.getSelect_count()));
		detailView.dispose();
	}
	
	public void orderrecode(OrderRecodeDTO orderRecodeDTO) {
		if(orderRecodeDTO == null) {
			msg.errorMessage("없음");
			return;
		}
		CompletableFuture<OrderRecodeDTO> order_result = api_order.OrderRecode(orderRecodeDTO);
		order_result.thenAccept(messageDto ->{
			if(messageDto != null) {
				SwingUtilities.invokeLater(() -> {
					msg.infoMessage("주문리스트에 등록되었습니다.");
				});
		}else{
			SwingUtilities.invokeLater(()->{
				msg.errorMessage("일치하는 정보가 없습니다.");
			});
			} 
		});
		
		order_result.exceptionally(error -> {
            SwingUtilities.invokeLater(() -> {
                msg.errorMessage("서버 접속에 실패했습니다: " + error.getMessage());
            });
            return null;
        });
	}

}
