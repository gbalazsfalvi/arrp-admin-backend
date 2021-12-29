package com.arenim.project.translator.domain.admin;

import java.time.LocalDateTime;
import java.util.List;

public class AdminDO {
	private Long id;
	private String username;
	private String firstName;
	private String lastName;
	private String fullName;
	private Long role;
	private String email;
	private LocalDateTime created;
	private LocalDateTime passwordExpiry;
	private String password;
	private List<OwnedPermissionDO> ownedPermissions;
	private String language;
	private String theme;


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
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

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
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

	public LocalDateTime getCreated() {
		return created;
	}

	public void setCreated(LocalDateTime created) {
		this.created = created;
	}

	public LocalDateTime getPasswordExpiry() {
		return passwordExpiry;
	}

	public void setPasswordExpiry(LocalDateTime passwordExpiry) {
		this.passwordExpiry = passwordExpiry;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public List<OwnedPermissionDO> getOwnedPermissions() {
		return ownedPermissions;
	}

	public void setOwnedPermissions(List<OwnedPermissionDO> ownedPermissions) {
		this.ownedPermissions = ownedPermissions;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getTheme() {
		return theme;
	}

	public void setTheme(String theme) {
		this.theme = theme;
	}
}
