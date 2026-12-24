package Customers.payloads;


public class customerReqData {

	public static Customers.pojo.createCustomer createCustomer() {
		Customers.pojo.createCustomer cusreq=new Customers.pojo.createCustomer();
		cusreq.setFirstName("Sachidananda");
		cusreq.setLastName("Mallick");
		cusreq.setDateOfBirth("2000-07-17");
		cusreq.setGender("M");
		cusreq.setBirthCountry("IN");
		cusreq.setNationality("IN");
		cusreq.setMinorCustomer(false);
		
		return cusreq;
	}
	public static Customers.pojo.createCustomer replaceCustomerDetails() {
		Customers.pojo.createCustomer cusreq=new Customers.pojo.createCustomer();
		cusreq.setFirstName("Gangaram");
		cusreq.setLastName("Das");
		cusreq.setDateOfBirth("1996-07-17");
		cusreq.setGender("M");
		cusreq.setBirthCountry("IN");
		cusreq.setNationality("IN");
		cusreq.setMinorCustomer(false);
		cusreq.setShortName("Test Short");
		
		return cusreq;
	}
}
