package db;

public class UserDTO {
	int u_no;
	String u_id;
	String u_pw;
	String u_name;


	public UserDTO(int u_no, String u_id, String u_pw, String u_name) {
		this.u_no = u_no;
		this.u_id = u_id;
		this.u_pw = u_pw;
		this.u_name = u_name;
	}

	public UserDTO(String u_id, String u_pw, String u_name) {
		this.u_id = u_id;
		this.u_pw = u_pw;
		this.u_name = u_name;
	}

	public UserDTO(String u_id, String u_pw) {
		this.u_id = u_id;
		this.u_pw = u_pw;
	}
	
	public UserDTO(String u_id) {
		this.u_id = u_id;
	}
	/*
	 * 이거 때문에 파싱에러남
	 * Jackson은 먼저 어떤 부품이 들어올지 모르는 상태에서, 
	 * new UserDTO()를 호출해 아무것도 없는 텅 빈 인형 몸체를 만듭니다. 
	 * 이 과정에 바로 public UserDTO() {} 생성자가 사용됩니다.
	 * 
	 * 그런데 난 이미 생성자에 인자값이 있는게 들어있어서 안됬던거임
	 */
	
    public UserDTO() {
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

	public String getU_pw() {
		return u_pw;
	}

	public void setU_pw(String u_pw) {
		this.u_pw = u_pw;
	}

	public String getU_name() {
		return u_name;
	}

	public void setU_name(String u_name) {
		this.u_name = u_name;
	}

}
