package com.arenim.project.translator.springboot.service.infra;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

public class AddAdminPermissionRequest {

	@NotNull
	@Pattern(regexp = "[a-zA-Z0-9_.-]+")
	@Size(min = 3, max = 50)
	private String username;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}
}
