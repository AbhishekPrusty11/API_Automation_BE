package Authentication.loginData;

import java.io.IOException;
import java.io.InputStream;

import com.fasterxml.jackson.databind.ObjectMapper;

import Authentication.pojos.LoginReq;

public class loginInputs {

	public static LoginReq loginReqPayload() throws IOException {
		ObjectMapper mapper = new ObjectMapper();
 
		InputStream input = loginInputs.class.getClassLoader().getResourceAsStream("Utils/loginData.json");

		if (input == null) {
			throw new IOException("loginData.json file not found");
		}

		try (InputStream stream = input) {

			return mapper.readValue(stream, LoginReq.class);

		}
	}
}
