package hu.balazsfalvi.arrp.admin.springboot.security;

public class SessionId {
	private String value;

	public SessionId(String value) {
		this.value = value;
	}

	public String getValue() {
		return value;
	}
}
