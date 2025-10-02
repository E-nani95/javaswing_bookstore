package controller;

import java.util.concurrent.CompletableFuture;

import javax.swing.SwingUtilities;

import db.LoginDTO;
import db.UserDTO;
import ui.LoginSession;
import ui.Message;
import ui.API.LoginAPI;
import view.LoginView;
import view.MainView;

public class LoginViewController {
	LoginView logView;
	MainView mView;
	boolean check_admin;
	String loginstate;
	Message msg = new Message();
	LoginAPI api = new LoginAPI();
	LoginSession loginSession = LoginSession.getLoginSession();
	
	public LoginViewController(LoginView logView, MainView mView) {
		this.logView = logView;
		this.mView = mView;
		
		logView.loginListener(e -> loginProcess());
		logView.mainListener(e -> backToMain());
	}

	private void loginProcess() {
		String id = logView.getUserId();
		String pw = logView.getUserPw();
		
		if(id.isEmpty() || pw.isEmpty()) {
			msg.errorMessage("빈 칸이 있습니다.");
			return;
		}
		
		CompletableFuture<UserDTO> login = api.Login(new UserDTO(id,pw));
		login.thenAccept(loginDto ->{
			if(loginDto != null && loginDto.getU_name() != null) {
				SwingUtilities.invokeLater(() -> {
					System.out.println("uname: "+loginDto.getU_name()+"uid: "+loginDto.getU_id()+"uno: "+loginDto.getU_no());
					if(loginDto.getU_name().equalsIgnoreCase("관리자")&&loginDto.getU_id().equalsIgnoreCase("admin")) {
						loginstate="ADMIN";
					}else {
						loginstate="USER";
					}
					complateLogin(loginstate,loginDto.getU_name(), loginDto.getU_id(), loginDto.getU_no());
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
		logView.dispose();
		mView.setVisible(true);
	}

	public void complateLogin(String loginstate, String username, String uid, int uno) {
		
		mView.setLoginState(loginstate, username);			
		loginSession.setU_name(username);
		loginSession.setU_id(uid);
		loginSession.setU_no(uno);
		System.out.println("Login 시 uno: "+loginSession.getU_no());
		logView.dispose();
		mView.setVisible(true);
	}
}
