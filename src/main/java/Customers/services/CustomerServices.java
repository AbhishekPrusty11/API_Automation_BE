package Customers.services;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.io.IOException;
import java.util.List;

import org.testng.Assert;

import Customers.payloads.customerReqData;
import Routes.endPoints;
import Utils.configData;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class CustomerServices extends configData {

	public String customerCreation() throws IOException {
		RequestSpecification authBody = given().spec(authorisedSpec()).body(customerReqData.createCustomer());

		Response custResp = authBody.when().post(endPoints.Create_Customer.getEndPoint()).then().assertThat().extract().response();

		String CUST_ID = custResp.path("data.id");
		String FirstName = custResp.path("data.firstName");
		String LastName = custResp.path("data.lastName");
		System.out.println("New Customer Id : " + CUST_ID);
		System.out.println("New Customer Creation Details : " + "Customer Id : " + CUST_ID + " " + "Firstname : "
				+ FirstName + " & " + "Lastname :" + LastName);

		return CUST_ID;
	}

	public void getCustomerList(String CUST_ID) throws IOException {
		Response custListResp = given().spec(authorisedSpec()).when().get(endPoints.GET_CUSTOMER_LIST.getEndPoint()).then().assertThat()
				.extract().response();
		List<String> custList = custListResp.path("data.id");
		System.out.println("List of customers" + custList);
	}

	public void getOneCustomer(String CUST_ID) throws IOException {
		Response singleCustResp = given().spec(authorisedSpec()).pathParam("customerId", CUST_ID).when()
				.get(endPoints.GET_SINGLE_CUSTOMER.getEndPoint()).then().assertThat().body("data.id", equalTo(CUST_ID)).extract()
				.response();
		String expectedSingleCust = singleCustResp.path("data.id");
		System.out.println("Get One Customer : " + expectedSingleCust);
		Assert.assertEquals(CUST_ID, expectedSingleCust);
	}

	public void replaceCustomerDetails(String CUST_ID) throws IOException {

		Response replaceCustResp = given().spec(authorisedSpec()).body(customerReqData.replaceCustomerDetails())
				.pathParam("customerId", CUST_ID).when().put(endPoints.Update_Customer.getEndPoint()).then().assertThat()
				.extract().response();
		String expectedSingleCust = replaceCustResp.path("data.id");
		String FirstName = replaceCustResp.path("data.firstName");
		String LastName = replaceCustResp.path("data.lastName");
		System.out.println("Replace Customer Details : " + expectedSingleCust + " & " + "Firstname : " + FirstName
				+ " & " + "Lastname :" + LastName);

	}

	public void deleteCustomer(String CUST_ID) throws IOException {

		Response replaceCustResp = given().spec(authorisedSpec()).body(customerReqData.replaceCustomerDetails())
				.pathParam("customerId", CUST_ID).when().delete(endPoints.Delete_Customer.getEndPoint()).then().assertThat()
				.extract().response();
		Assert.assertTrue(replaceCustResp.statusCode() == 200 || replaceCustResp.statusCode() == 204,
				"Customer deletion failed");

	}

}
