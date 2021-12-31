package com.arenim.project.translator.domain.user;

import java.time.LocalDateTime;

public class UserDO {
	private String identifier;
	private String firstName;
	private String lastName;
	private Long money;
	private Long bank;
	private String group;
	private Long permissionLevel;
	private String job;
	private Long jobGrade;
	private String dateOfBirth;
	private String sex;
	private Long warning;

	public String getIdentifier() {
		return identifier;
	}

	public void setIdentifier(String identifier) {
		this.identifier = identifier;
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

	public Long getMoney() {
		return money;
	}

	public void setMoney(Long money) {
		this.money = money;
	}

	public Long getBank() {
		return bank;
	}

	public void setBank(Long bank) {
		this.bank = bank;
	}

	public String getGroup() {
		return group;
	}

	public void setGroup(String group) {
		this.group = group;
	}

	public Long getPermissionLevel() {
		return permissionLevel;
	}

	public void setPermissionLevel(Long permissionLevel) {
		this.permissionLevel = permissionLevel;
	}

	public String getJob() {
		return job;
	}

	public void setJob(String job) {
		this.job = job;
	}

	public Long getJobGrade() {
		return jobGrade;
	}

	public void setJobGrade(Long jobGrade) {
		this.jobGrade = jobGrade;
	}

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getSex() {
		return sex;
	}

	public void setSex(String sex) {
		this.sex = sex;
	}

	public Long getWarning() {
		return warning;
	}

	public void setWarning(Long warning) {
		this.warning = warning;
	}
}
