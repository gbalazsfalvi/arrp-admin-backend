package com.arenim.project.translator.domain.project;

public class ProjectDetailsFileDO {
	private String languageKey;
	private String languageValue;

	public ProjectDetailsFileDO() {
	}

	public ProjectDetailsFileDO(String languageKey, String languageValue) {
		this.languageKey = languageKey;
		this.languageValue = languageValue;
	}

	public String getLanguageKey() {
		return languageKey;
	}

	public void setLanguageKey(String languageKey) {
		this.languageKey = languageKey;
	}

	public String getLanguageValue() {
		return languageValue;
	}

	public void setLanguageValue(String languageValue) {
		this.languageValue = languageValue;
	}
}
