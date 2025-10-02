package controller;

import view.MainView;

public class BookMain {
	public static void main(String[] args) {
		MainView mView = new MainView();
		new MainViewController(mView);
	}
}
