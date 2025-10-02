package controller;

import java.io.File;
import java.util.concurrent.CompletableFuture;

import javax.swing.JFileChooser;
import javax.swing.SwingUtilities;

import db.BookListDTO;
import db.DivisionDTO;
import db.MessageDTO;
import db.UserDTO;
import ui.LoginSession;
import ui.Message;
import ui.API.BookInsertAPI;
import view.BookInsert;
import view.MainView;

public class BookInsertController {
	BookInsert bIView;
	MainView mView;
	LoginSession session=LoginSession.getLoginSession();
	BookInsertAPI api_insert = new BookInsertAPI();
	Message msg = new Message();
	String img_path, img_name;
	File selectFile;
	
	public BookInsertController(BookInsert bIView, MainView mView) {
		this.bIView = bIView;
		this.mView = mView;
		
		bIView.imgBtnListener(e->imgBtn());
		bIView.insertListener(e->insertBtn());
		bIView.mainListener(e->backToMain());
	}
	
	private void imgBtn() {
//		msg.infoMessage("imgBtn");
		JFileChooser choice = new JFileChooser();
		choice.setDialogTitle("업로드할 이미지 선택");
		int res = choice.showOpenDialog(choice);
		//res 0이면 선택 1이면 선택취소
		if(res==0) {
//			msg.errorMessage("good");
			selectFile=choice.getSelectedFile();
			this.img_name=selectFile.getName();
			session.setImg_path(img_name);
			
			System.out.println(session.getImg_path());
			bIView.showImg(selectFile.getAbsolutePath());
			
		}else {
			System.out.println(res);
			
		}
	}
	
	private void insertBtn() {
		msg.infoMessage("insertBtn");
		String title = bIView.getBooktitle();
		String division =bIView.getDivision();
		String author = bIView.getAuthor();
		String exp =bIView.getExp();
		int cnt = bIView.getCnt();
		int price = bIView.getPrice();
		
		if(title.isEmpty() || author.isEmpty()|| division.isEmpty()) {
			msg.errorMessage("빈 칸이 있습니다.");
			return;
		}
		if(exp.isEmpty() || cnt <0 || price <0) {
			msg.errorMessage("빈 칸이 있습니다.2");
			return;
		}

		BookListDTO bld = new BookListDTO();
		DivisionDTO divisionDTO = new DivisionDTO();
		divisionDTO.setD_name(division);
		bld.setDivisionDTO(divisionDTO);
//		bld.setB_name(title);
		bld.setB_name(title);
		bld.setB_author(author);
		bld.setB_exp(exp);
		bld.setB_count(cnt);
		bld.setB_price(price);
		bld.setB_img(session.getImg_path());
		
		CompletableFuture<MessageDTO> add = api_insert.add(bld);
		add.thenAccept(addDto ->{
			if(addDto != null && addDto.getMessage() != null) {
				SwingUtilities.invokeLater(() -> {
					addcheck(addDto);
				});
		}else{
			SwingUtilities.invokeLater(()->{
				msg.errorMessage("일치하는 회원정보가 없습니다.");
			});
			} 
		});
		
		add.exceptionally(error -> {
            SwingUtilities.invokeLater(() -> {
                msg.errorMessage("로그인 서버 접속에 실패했습니다: " + error.getMessage());
            });
            return null;
        });
	}
	
	
	private void backToMain() {
		msg.infoMessage("Main Page로 돌아갑니다.");
		bIView.dispose();
		mView.setVisible(true);
	}
	
	private void addcheck(MessageDTO messageDTO) {
		String res = messageDTO.getMessage();
		if(res.equalsIgnoreCase("Success")) {
			msg.infoMessage("도서등록이 완료되었습니다.");
			session.setImg_path(null);
			bIView.dispose();
			mView.setVisible(true);
			
		}else {
			msg.errorMessage("도서등록에 실패했습니다.");
		}
		
	}
	
}
