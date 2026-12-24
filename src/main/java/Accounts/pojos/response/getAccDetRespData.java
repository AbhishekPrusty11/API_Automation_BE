package Accounts.pojos.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class getAccDetRespData {

	
	private List<getAccDetailsResp> data;

    public List<getAccDetailsResp> getData() {
        return data;
    }

    public void setData(List<getAccDetailsResp> data) {
        this.data = data;
    }
}
