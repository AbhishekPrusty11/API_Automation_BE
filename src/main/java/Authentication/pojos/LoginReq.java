package Authentication.pojos;

public class LoginReq {

	private String email;
	private String password;
	private double expires_in;

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public double getExpires_in() {
		return expires_in;
	}

	public void setExpires_in(double expires_in) {
		this.expires_in = expires_in;
	}

}
