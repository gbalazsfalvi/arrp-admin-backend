package com.arenim.project.translator.domain.user;

public class ModifyUserDO {

	private String id;
	private String firstName;
	private String lastName;
	private Long permissionLevel;
	private String job;
	private Long jobGrade;
	private String dateOfBirth;
	private String sex;
	private Long warning;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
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
