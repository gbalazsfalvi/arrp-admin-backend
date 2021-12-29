package com.arenim.project.translator.domain.project;

public class ProjectDetailsSearchDO {

	private final Long projectId;
	private final String quickSearch;
	private final String key;
	private final String value;
	private final Boolean rawTranslate;
	private final Long langId;
	private final String comment;

	public ProjectDetailsSearchDO(Long projectId, String quickSearch, String key, String value, Boolean rawTranslate, Long langId, String comment) {
		this.projectId = projectId;
		this.quickSearch = quickSearch;
		this.key = key;
		this.value = value;
		this.rawTranslate = rawTranslate;
		this.langId = langId;
		this.comment = comment;
	}

	public String getComment() {
		return comment;
	}

	public Long getProjectId() {
		return projectId;
	}

	public String getQuickSearch() {
		return quickSearch;
	}

	public String getKey() {
		return key;
	}

	public String getValue() {
		return value;
	}

	public Boolean getRawTranslate() {
		return rawTranslate;
	}

	public Long getLangId() {
		return langId;
	}
}
