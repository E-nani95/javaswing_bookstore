package db;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonProperty;

import ui.Message;

public class BookListDTO {
    int b_no, b_count, b_price;
    String b_name, b_author, d_name, b_img, b_exp;
//    Date date;
    @JsonProperty("divisionDto")
    DivisionDTO divisionDTO;
    
    
 
	public BookListDTO() {
		
	}

//	public BookListDTO(Date date) {
//		this.date = date;
//	}
	

	public BookListDTO(String sort,String search) {
		Message msg = new Message();
		if(sort.equalsIgnoreCase("도서명")) {
			this.b_name=search;
		}else if(sort.equalsIgnoreCase("분류")) {
			this.d_name=search;
		}else if(sort.equalsIgnoreCase("저자")) {
			this.b_author=search;
		}else {
			msg.errorMessage(sort+"은(는) 없는 불류입니다.");
		}
		
	}
	
	




	public DivisionDTO getDivisionDTO() {
		return divisionDTO;
	}

	public void setDivisionDTO(DivisionDTO divisionDTO) {
		this.divisionDTO = divisionDTO;
	}

	public String getB_img() {
		return b_img;
	}

	public void setB_img(String b_img) {
		this.b_img = b_img;
	}

	public String getB_exp() {
		return b_exp;
	}

	public void setB_exp(String b_exp) {
		this.b_exp = b_exp;
	}

	public int getB_no() {
		return b_no;
	}
	public void setB_no(int b_no) {
		this.b_no = b_no;
	}
	public int getB_count() {
		return b_count;
	}
	public void setB_count(int b_count) {
		this.b_count = b_count;
	}
	public int getB_price() {
		return b_price;
	}
	public void setB_price(int b_price) {
		this.b_price = b_price;
	}
	public String getB_name() {
		return b_name;
	}
	public void setB_name(String b_name) {
		this.b_name = b_name;
	}
	public String getB_author() {
		return b_author;
	}
	public void setB_author(String b_author) {
		this.b_author = b_author;
	}
	public String getD_name() {
		return d_name;
	}
	public void setD_name(String d_name) {
		this.d_name = d_name;
	}
    
    
}
