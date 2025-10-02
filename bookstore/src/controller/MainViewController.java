package controller;

import ui.LoginSession;
//import db.LoginDAO;
import ui.Message;
import view.BookInsert;
import view.BookListView;
import view.JoinView;
import view.LoginView;
import view.MainView;
import view.OrderListView;

public class MainViewController {
	MainView mView;
	Message msg = new Message();
	LoginSession session=LoginSession.getLoginSession();

	public MainViewController(MainView mView) {
		this.mView = mView;

		mView.loginListener(e -> {
			String loginBtnTxt = mView.getLoginBtnTxt();
			if (loginBtnTxt.equals("로그인")) {
				openLoginView();
			} else {
				logoutProcess();
			}
		});
		mView.joinListener(e -> openJoinView());
		mView.orderListener(e -> openOrderView());
		mView.orderhistoryListener(e -> openOrderHistoryView());
		mView.addbookListener(e -> openBookAddView());
		mView.quitListener(e -> openQuit());
	}

	private void logoutProcess() {
		session.ResetSession();
		msg.infoMessage("로그아웃 되었습니다.");
		mView.setLoginState("GUEST", "");
	}

	private void openLoginView() {
		mView.dispose();
		LoginView logView = new LoginView();
//		LoginDAO logDao = new LoginDAO();
		new LoginViewController(logView, mView);
	}

	private void openJoinView() {
		mView.dispose();
		JoinView jView = new JoinView();
		new JoinViewController(jView, mView);
	}

	private void openOrderView() {
		mView.dispose();
		BookListView BLView = new BookListView();
		new BookListViewController(BLView, mView);
	}

	private void openOrderHistoryView() {
		mView.dispose();
		OrderListView OLView = new OrderListView();
		new OrderListViewController(OLView, mView);
	}

	private void openBookAddView() {
		mView.dispose();
		BookInsert BIView = new BookInsert();
		new BookInsertController(BIView, mView);
	}

	private void openQuit() {
		mView.dispose();
	}
}
