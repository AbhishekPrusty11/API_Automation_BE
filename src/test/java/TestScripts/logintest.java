package TestScripts;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.IOException;

import Authentication.loginData.loginInputs;
import Authentication.pojos.LoginReq;
import Authentication.pojos.loginResp;
import Utils.configData;
import io.restassured.builder.RequestSpecBuilder;
//import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;

public class logintest extends configData {

	public static void main(String[] args) throws IOException {

		LoginReq request = loginInputs.loginReqPayload();
		RequestSpecification authBody = given().spec(configData.requestHeader()).body(request);

		loginResp resp = authBody.when().post("/api/v1/auth/token").then().assertThat().statusCode(201).extract()
				.response().as(loginResp.class);

	}

}
