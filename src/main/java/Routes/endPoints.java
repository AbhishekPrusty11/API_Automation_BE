package Routes;

public enum endPoints {

	// Customers
	Create_Customer("/api/v1/customers"), Update_Customer("api/v1/customers/{customerId}"),
	Delete_Customer("/api/v1/customers/{customerId}"), GET_CUSTOMER_LIST("/api/v1/customers"),
	GET_SINGLE_CUSTOMER("/api/v1/customers/{customerId}"),

	// Accounts
	Primary_Acc("api/v1/customers/{customerId}/accounts"), Secondary_Acc("api/v1/customers/{customerId}/accounts"),
	List_Cust_Acc("api/v1/customers/{customerId}/accounts"),Get_Acc_Details("api/v1/accounts/{primaryAccountId}"),
	Rename_Sec_Acc("api/v1/accounts/{secondaryAccountId}"),Del_Sec_Acc("api/v1/accounts/{secondaryAccountId}");

	private final String endpoint;

	endPoints(String endpoint) {
		this.endpoint = endpoint;
	}

	public String getEndPoint() {
		return endpoint;
	}
}
