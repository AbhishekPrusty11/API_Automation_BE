package Accounts.pojos.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class accCreatRespData {

	
	private accCreateRespDetails data; 
//	private String error;
//	private String message;

//	public String getMessage() {
//		return message;
//	}
//
//	public void setMessage(String message) {
//		this.message = message;
//	}
//
//	public String getError() {
//		return error;
//	}
//
//	public void setError(String error) {
//		this.error = error;
//	}

	public accCreateRespDetails getData() {
		return data;
	}

	public void setData(accCreateRespDetails data) {
		this.data = data;
	}
}
