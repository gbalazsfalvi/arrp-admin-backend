package com.arenim.project.translator.domain.admin;

import com.arenim.project.translator.domain.project.ProjectDO;

public class OwnedPermissionDO {
	private Long projectId;
	private Boolean owner;
	private ProjectDO project;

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

	public ProjectDO getProject() {
		return project;
	}

	public void setProject(ProjectDO project) {
		this.project = project;
	}
}
