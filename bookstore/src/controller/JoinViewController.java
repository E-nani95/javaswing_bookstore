package controller;

import java.util.concurrent.CompletableFuture;

import javax.swing.SwingUtilities;

import db.MessageDTO;
import db.UserDTO;
import ui.LoginSession;
import ui.Message;
import ui.API.DuplicateCheckAPI;
import ui.API.JoinAPI;
import view.JoinView;
import view.MainView;

public class JoinViewController {
	JoinView joinView;
	MainView mView;
	Message msg = new Message();
	DuplicateCheckAPI api_duplicate = new DuplicateCheckAPI();
	JoinAPI api_join=new JoinAPI();
	LoginSession session = LoginSession.getLoginSession();
	
	public JoinViewController(JoinView joinView, MainView mView) {
		this.joinView = joinView;
		this.mView = mView;
		
		//버튼 이벤트
		//가입할때 체크할대 session.duplicateCheck가 true면 패스 false나 null이면 안되게
		joinView.duplicateListener(e->duplicateCheck());
		joinView.joinListener(e-> join());
		joinView.mainListener(e->backToMain());
		
	}
	
	
	private void join() {
		if( session.isDuplicateCheck()) {
//			msg.infoMessage("세션 True");
			String id = joinView.getUserId();
			String pw = joinView.getUserPw();
			String name = joinView.getUserName();
//			System.out.println();
//			msg.infoMessage(joinView.getUserId());
//			msg.infoMessage(joinView.getUserPw());
//			msg.infoMessage(joinView.getUserName());
			
			if(id.isEmpty() || pw.isEmpty() || name.isEmpty()) {
				msg.errorMessage("빈 칸이 있습니다.");
				return;
			}
			UserDTO ud = new UserDTO();
			ud.setU_id(id);
			ud.setU_pw(pw);
			ud.setU_name(name);
			System.out.println(ud.getU_name());
			
			CompletableFuture<MessageDTO> join = api_join.join(ud);
			join.thenAccept(joinDto ->{
				if(joinDto != null && joinDto.getMessage() != null) {
					SwingUtilities.invokeLater(() -> {
						signcheck(joinDto);
					});
			}else{
				SwingUtilities.invokeLater(()->{
					msg.errorMessage("일치하는 회원정보가 없습니다.");
				});
				} 
			});
			
			join.exceptionally(error -> {
	            SwingUtilities.invokeLater(() -> {
	                msg.errorMessage("로그인 서버 접속에 실패했습니다: " + error.getMessage());
	            });
	            return null;
	        });
		}
		else if(session.isDuplicateCheck() == false) {
			msg.errorMessage("아이디 중복을 확인해주세요!!");
		}else {
			msg.errorMessage("세션 Null");
		}
		
	}
	
	private void duplicateCheck() {
		String id=joinView.getUserId();
		
		if(id.isEmpty()) {
			msg.errorMessage("빈 칸이 있습니다.");
			return;
		}
		
		CompletableFuture<MessageDTO> login = api_duplicate.duplicate(new UserDTO(id));
		login.thenAccept(messageDto ->{
			if(messageDto != null && messageDto.getMessage() != null) {
				SwingUtilities.invokeLater(() -> {
					idcheck(messageDto);
				});
		}else{
			SwingUtilities.invokeLater(()->{
				msg.errorMessage("일치하는 회원정보가 없습니다.");
			});
			} 
		});
		
		login.exceptionally(error -> {
            SwingUtilities.invokeLater(() -> {
                msg.errorMessage("로그인 서버 접속에 실패했습니다: " + error.getMessage());
            });
            return null;
        });
	}
	
	
	private void backToMain() {
		msg.infoMessage("Main Page로 돌아갑니다.");
		joinView.dispose();
		mView.setVisible(true);
	}
	
	private void signcheck(MessageDTO messageDTO) {
		String res = messageDTO.getMessage();
		if(res.equalsIgnoreCase("Success")) {
			msg.infoMessage("회원가입이 완료되었습니다.");
			session.setDuplicateCheck(false);
			joinView.dispose();
			mView.setVisible(true);
			
		}else {
			msg.errorMessage("회원가입에 실패했습니다.");
		}
		
	}
	
	private void idcheck(MessageDTO messageDTO) {
		String res = messageDTO.getMessage();
		if(res.equalsIgnoreCase("Success")) {
			msg.infoMessage("중복된 ID가 없습니다.");
			session.setDuplicateCheck(true);
			
		}else {
			msg.errorMessage("중복된 ID가 존재합니다.");
			session.setDuplicateCheck(false);
		}
		
	}
	
	
}
