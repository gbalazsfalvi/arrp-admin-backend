package com.arenim.project.translator.domain.admin;

import java.time.LocalDateTime;
import java.util.List;

public class ModifyAdminDO {
	private Long id;
	private String username;
	private String oldPassword;
	private String newPassword;
	private String firstName;
	private String lastName;
	private Long role;
	private String email;
	private LocalDateTime passwordExpiry;
	private List<Long> permissionIds;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getOldPassword() {
		return oldPassword;
	}

	public void setOldPassword(String oldPassword) {
		this.oldPassword = oldPassword;
	}

	public String getNewPassword() {
		return newPassword;
	}

	public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
	}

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

	public Long getRole() {
		return role;
	}

	public void setRole(Long role) {
		this.role = role;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDateTime getPasswordExpiry() {
		return passwordExpiry;
	}

	public void setPasswordExpiry(LocalDateTime passwordExpiry) {
		this.passwordExpiry = passwordExpiry;
	}

	public List<Long> getPermissionIds() {
		return permissionIds;
	}

	public void setPermissionIds(List<Long> permissionIds) {
		this.permissionIds = permissionIds;
	}
}
