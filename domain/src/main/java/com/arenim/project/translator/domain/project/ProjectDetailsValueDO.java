package com.arenim.project.translator.domain.project;

import com.arenim.project.translator.domain.language.LanguageDO;

import java.time.LocalDateTime;

public class ProjectDetailsValueDO {
	private Long id;
	private Long keyId;
	private Long projectId;
	private LanguageDO language;
	private String value;
	private Boolean rawTranslate;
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

	public Long getKeyId() {
		return keyId;
	}

	public void setKeyId(Long keyId) {
		this.keyId = keyId;
	}

	public Long getProjectId() {
		return projectId;
	}

	public void setProjectId(Long projectId) {
		this.projectId = projectId;
	}

	public LanguageDO getLanguage() {
		return language;
	}

	public void setLanguage(LanguageDO language) {
		this.language = language;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public Boolean getRawTranslate() {
		return rawTranslate;
	}

	public void setRawTranslate(Boolean rawTranslate) {
		this.rawTranslate = rawTranslate;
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
