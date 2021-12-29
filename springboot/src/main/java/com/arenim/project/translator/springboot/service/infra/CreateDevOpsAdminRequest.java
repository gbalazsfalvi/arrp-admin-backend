package com.arenim.project.translator.springboot.service.infra;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

public class CreateDevOpsAdminRequest {
	@Pattern(regexp = "^$|[A-Za-z0-9\u00c1\u00c9\u00cd\u00d3\u00d6\u0150\u00da\u00dc\u0170\u00e1\u00e9\u00ed\u00f3\u00f6\u0151\u00fa\u00fc\u0171\\p{L}][A-Za-z0-9\u00c1\u00c9\u00cd\u00d3\u00d6\u0150\u00da\u00dc\u0170\u00e1\u00e9\u00ed\u00f3\u00f6\u0151\u00fa\u00fc\u0171\\p{L}.\\- ]*")
	private String firstName;
	@Pattern(regexp = "^$|[A-Za-z0-9\u00c1\u00c9\u00cd\u00d3\u00d6\u0150\u00da\u00dc\u0170\u00e1\u00e9\u00ed\u00f3\u00f6\u0151\u00fa\u00fc\u0171\\p{L}][A-Za-z0-9\u00c1\u00c9\u00cd\u00d3\u00d6\u0150\u00da\u00dc\u0170\u00e1\u00e9\u00ed\u00f3\u00f6\u0151\u00fa\u00fc\u0171\\p{L}.\\- ]*")
	private String lastName;
	@NotNull
	@Pattern(regexp = "[a-zA-Z0-9_.-]+")
	@Size(min = 3, max = 50)
	private String username;
	@NotNull
	@Size(min = 1, max = 255)
	@Pattern(regexp = "[A-Za-z0-9_=]+([-+.'][A-Za-z0-9_=]+)*@[A-Za-z0-9_]+([-.][A-Za-z0-9_]+)*\\.[A-Za-z0-9_]+([-.][A-Za-z0-9_]+)*")
	private String email;
	@NotNull
	@Size(min = 8, max = 60)
	@Pattern(regexp = "[a-zA-Z0-9\\p{L}\\p{S}\\p{P}]+")
	private String password;

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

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
}
