package controller;

import java.util.concurrent.CompletableFuture;

import javax.swing.SwingUtilities;

import db.BookListDTO;
import ui.Message;
import ui.API.BookListAPI;
import view.BookListView;
import view.MainView;
import view.OrderListView;

public class BookListViewController {
	BookListView bookView;
	MainView mView;
	Message msg=new Message();
	BookListAPI api = new BookListAPI();
	
	
	
	public BookListViewController(BookListView bookView, MainView mView) {
		this.bookView = bookView;
		this.mView = mView;
		
		//이부분
		getAllProcess();
		bookView.searchListener(e -> searchProcess());
//		System.out.println("test1");
		bookView.mainListener(e -> backToMain());
	}
	
	public void searchProcess() {
		
		String sort = bookView.getcmb();
		String search = bookView.getsearch();

		if(sort.isEmpty()) {
			msg.errorMessage("선택 빈 칸이 있습니다.");
			return;
		}
		
		if(search.isEmpty()) {
			msg.errorMessage("검색 빈 칸이 있습니다.");
			return;
		}
		CompletableFuture<BookListDTO[]> search_result = api.search(new BookListDTO(sort,search));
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
	
	
	//이부부
	public void getAllProcess() {
		CompletableFuture<BookListDTO[]> search_result = api.search(new BookListDTO());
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
	
	private void backToMain() {
		msg.infoMessage("Main Page로 돌아갑니다.");
		bookView.dispose();
		mView.setVisible(true);
	}
	
	public void sendAgainView(BookListDTO[] bookListDTO) {
		bookView.updateTable(bookListDTO);
	}

}
