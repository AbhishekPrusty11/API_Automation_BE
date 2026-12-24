package TestScripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Accounts.accountServices.AccServices;

public class accountServiceTest {

	@Test
	public void createAccounts() throws IOException {
		AccServices accserv=new AccServices();
		String CUST_ID=accserv.customerCreation();
		
		String primaryAccId=accserv.createPrimaryAcc(CUST_ID);
		String secondAccId=accserv.createSecondaryAcc(CUST_ID);
		accserv.lisOfCustomerAcc(CUST_ID);
		accserv.getPrimaryAccDetails(primaryAccId);
		String Nick_name=accserv.getSecondaryAccDetails(secondAccId);
		accserv.renameSecondaryAcc(secondAccId);
		String errMsg=accserv.deleteSecAccWithBal(secondAccId);
		Assert.assertEquals(errMsg, "Account has balance");
		
		
		
	}
}
