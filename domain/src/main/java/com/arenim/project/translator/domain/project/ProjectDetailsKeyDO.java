package com.arenim.project.translator.domain.project;

import java.time.LocalDateTime;
import java.util.List;

public class ProjectDetailsKeyDO {
	private Long id;
	private Long projectId;
	private String key;
	private List<ProjectDetailsValueDO> values;
	private String comment;
	private Long totalTranslated;
	private String createdBy;
	private String modifiedBy;
	private LocalDateTime created;
	private LocalDateTime modified;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getProjectId() {
		return projectId;
	}

	public void setProjectId(Long projectId) {
		this.projectId = projectId;
	}

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public List<ProjectDetailsValueDO> getValues() {
		return values;
	}

	public void setValues(List<ProjectDetailsValueDO> values) {
		this.values = values;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public Long getTotalTranslated() {
		return totalTranslated;
	}

	public void setTotalTranslated(Long totalTranslated) {
		this.totalTranslated = totalTranslated;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public LocalDateTime getCreated() {
		return created;
	}

	public void setCreated(LocalDateTime created) {
		this.created = created;
	}

	public LocalDateTime getModified() {
		return modified;
	}

	public void setModified(LocalDateTime modified) {
		this.modified = modified;
	}
}
