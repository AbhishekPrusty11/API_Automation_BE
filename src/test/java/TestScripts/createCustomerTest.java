package TestScripts;

import java.io.IOException;

import org.testng.annotations.Test;

import Customers.services.CustomerServices;
import Utils.configData;

public class createCustomerTest extends configData {

	@Test
	public void verifyCustomerServices() throws IOException {
		CustomerServices customerserv=new CustomerServices(); 
		
		String CUST_ID=customerserv.customerCreation();
		customerserv.getCustomerList(CUST_ID);
		customerserv.getOneCustomer(CUST_ID);
		customerserv.replaceCustomerDetails(CUST_ID);
		customerserv.deleteCustomer(CUST_ID);
	}


}
