package db;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MessageDTO {
	@JsonProperty("Message")
	String Message;

	public String getMessage() {
		return Message;
	}

	public void setMessage(String message) {
		Message = message;
	}
	
}
