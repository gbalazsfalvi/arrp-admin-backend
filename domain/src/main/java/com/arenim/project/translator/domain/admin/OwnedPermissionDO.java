package com.arenim.project.translator.domain.admin;


public class OwnedPermissionDO {
	private Long projectId;
	private Boolean owner;

	public Long getProjectId() {
		return projectId;
	}

	public Boolean getOwner() {
		return owner;
	}

	public void setProjectId(Long projectId) {
		this.projectId = projectId;
	}

	public void setOwner(Boolean owner) {
		this.owner = owner;
	}

}
