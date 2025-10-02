package ui;

public class LoginSession {
	
	private static LoginSession loginSession;
	
	public static LoginSession getLoginSession() {
		if (loginSession == null) {
			loginSession=new LoginSession();
		}
		return loginSession;
	}
	
	
	int u_no, b_no, b_price, select_count;
	String u_id, u_name, select_name;
	String b_name, img_path;
	boolean duplicateCheck, isAdmin;

	public boolean isDuplicateCheck() {
		return duplicateCheck;
	}
	
	public void ResetSession() {
		this.u_no = 0;
		this.b_no = 0;
		this.b_price = 0;
		this.select_count = 0;
		this.u_id = null;
		this.u_name = null;
		this.select_name = null;
		this.b_name = null;
		this.duplicateCheck = false;
		this.isAdmin=false;
	}

	public void setDuplicateCheck(boolean duplicateCheck) {
		this.duplicateCheck = duplicateCheck;
	}
	


	public String getImg_path() {
		return img_path;
	}

	public void setImg_path(String img_path) {
		this.img_path = img_path;
	}

	public boolean isAdmin() {
		return isAdmin;
	}

	public void setAdmin(boolean isAdmin) {
		this.isAdmin = isAdmin;
	}

	public String getSelect_name() {
		return select_name;
	}

	public void setSelect_name(String select_name) {
		this.select_name = select_name;
	}

	public int getB_price() {
		return b_price;
	}

	public void setB_price(int b_price) {
		this.b_price = b_price;
	}

	public int getSelect_count() {
		return select_count;
	}

	public void setSelect_count(int select_count) {
		this.select_count = select_count;
	}

	public int getB_no() {
		return b_no;
	}

	public void setB_no(int b_no) {
		this.b_no = b_no;
	}

	public String getB_name() {
		return b_name;
	}

	public void setB_name(String b_name) {
		this.b_name = b_name;
	}

	public int getU_no() {
		return u_no;
	}

	public void setU_no(int u_no) {
		this.u_no = u_no;
	}


	public String getU_id() {
		return u_id;
	}

	public void setU_id(String u_id) {
		this.u_id = u_id;
	}

	public String getU_name() {
		return u_name;
	}

	public void setU_name(String u_name) {
		this.u_name = u_name;
	}


}
