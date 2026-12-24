package Accounts.accountServices;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.util.List;

import org.testng.Assert;

import Accounts.payloads.AccountsData;
import Accounts.pojos.response.accCreatRespData;
import Accounts.pojos.response.accCreateRespDetails;
import Accounts.pojos.response.deleteResp;
import Accounts.pojos.response.getAccDetRespData;
import Accounts.pojos.response.getAccDetailsResp;
import Customers.services.CustomerServices;
import Routes.endPoints;
import Utils.configData;
import io.restassured.specification.RequestSpecification;

public class AccServices extends CustomerServices {

	public String createPrimaryAcc(String CUST_ID) throws IOException {

		RequestSpecification reqBody = given().spec(configData.authorisedSpec()).body(AccountsData.primaryaccount())
				.pathParam("customerId", CUST_ID);
		accCreatRespData primaryaccresp = reqBody.when().post(endPoints.Primary_Acc.getEndPoint()).then().assertThat()
				.extract().response().as(accCreatRespData.class);

		String primaryAccId = primaryaccresp.getData().getId();
		System.out.println("Primary Account Id : " + primaryaccresp.getData().getId());
		System.out.println("--------------------------");
		return primaryAccId;
	}

	public String createSecondaryAcc(String CUST_ID) throws IOException {

		RequestSpecification reqBody = given().spec(configData.authorisedSpec()).body(AccountsData.secondaryaccount())
				.pathParam("customerId", CUST_ID);

		accCreatRespData secondaryaccresp = reqBody.when().post(endPoints.Secondary_Acc.getEndPoint()).then()
				.assertThat().extract().response().as(accCreatRespData.class);

		String secondAccId = secondaryaccresp.getData().getId();
		System.out.println("Secondary Account Id : " + secondaryaccresp.getData().getId());
		System.out.println("--------------------------");
		return secondAccId;
	}

	public void lisOfCustomerAcc(String CUST_ID) throws IOException {

		getAccDetRespData custList = given().spec(configData.authorisedSpec()).pathParam("customerId", CUST_ID).when()
				.get(endPoints.List_Cust_Acc.getEndPoint()).then().assertThat().extract().response()
				.as(getAccDetRespData.class);

		List<getAccDetailsResp> accounts = custList.getData();

		for (getAccDetailsResp acc : accounts) {

			System.out.println("Customer ID: " + acc.getCustomerId());
			System.out.println("Account Type: " + acc.getAccountType());
			System.out.println("Nickname: " + acc.getNickname());
			System.out.println("Balance: " + acc.getBalance());
			System.out.println("--------------------------");
		}
	}

	public void getPrimaryAccDetails(String accId) throws IOException {

		accCreatRespData getPrimAccDetailsResp = given().spec(configData.authorisedSpec())
				.pathParam("primaryAccountId", accId).when().get(endPoints.Get_Acc_Details.getEndPoint()).then()
				.assertThat().extract().response().as(accCreatRespData.class);

		System.out.println("Expected Customer Id : " + getPrimAccDetailsResp.getData().getId());
		System.out.println("Customer ID: " + getPrimAccDetailsResp.getData().getCustomerId());
		System.out.println("Account Type: " + getPrimAccDetailsResp.getData().getAccountType());
		System.out.println("Nickname: " + getPrimAccDetailsResp.getData().getNickname());
		System.out.println("Balance: " + getPrimAccDetailsResp.getData().getBalance());
		System.out.println("--------------------------");
	}

	public String getSecondaryAccDetails(String accId) throws IOException {

		accCreatRespData getSecAccDetailsResp = given().spec(configData.authorisedSpec())
				.pathParam("primaryAccountId", accId).when().get(endPoints.Get_Acc_Details.getEndPoint()).then()
				.assertThat().extract().response().as(accCreatRespData.class);

		System.out.println("Expected Customer Id : " + getSecAccDetailsResp.getData().getId());
		System.out.println("Customer ID: " + getSecAccDetailsResp.getData().getCustomerId());
		System.out.println("Account Type: " + getSecAccDetailsResp.getData().getAccountType());
		System.out.println("Nickname: " + getSecAccDetailsResp.getData().getNickname());
		System.out.println("Balance: " + getSecAccDetailsResp.getData().getBalance());
		System.out.println("--------------------------");
		
		return getSecAccDetailsResp.getData().getNickname();
	}
	public void renameSecondaryAcc(String accId) throws IOException {

		accCreatRespData getSecAccDetailsResp = given().spec(configData.authorisedSpec()).body(AccountsData.renameSecAcc())
				.pathParam("secondaryAccountId", accId).when().patch(endPoints.Rename_Sec_Acc.getEndPoint()).then()
				.assertThat().extract().response().as(accCreatRespData.class);

		System.out.println("Expected Customer Id : " + getSecAccDetailsResp.getData().getId());
		System.out.println("Customer ID: " + getSecAccDetailsResp.getData().getCustomerId());
		System.out.println("Account Type: " + getSecAccDetailsResp.getData().getAccountType());
		System.out.println("Nickname: " + getSecAccDetailsResp.getData().getNickname());
		System.out.println("Balance: " + getSecAccDetailsResp.getData().getBalance());
		System.out.println("--------------------------");
	}
	public String deleteSecAccWithBal(String accId) throws IOException {
		deleteResp deleSecAccResp = given().spec(configData.authorisedSpec())
				.pathParam("secondaryAccountId", accId).when().delete(endPoints.Del_Sec_Acc.getEndPoint()).then()
				.assertThat().statusCode(409).extract().response().as(deleteResp.class);
//		System.out.println("Error : "+deleSecAccResp.getError());
		System.out.println("Error Message : "+deleSecAccResp.getMessage());
		return deleSecAccResp.getError();
	}
}
