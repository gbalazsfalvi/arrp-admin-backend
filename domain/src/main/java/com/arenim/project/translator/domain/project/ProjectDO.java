package com.arenim.project.translator.domain.project;

import com.arenim.project.translator.domain.language.LanguageDO;

import java.time.LocalDateTime;
import java.util.List;

public class ProjectDO {
	private Long id;
	private String name;
	private String comment;
	private List<LanguageDO> languages;
	private Long totalTerms;
	private Long totalTranslated;
	private Long totalRawTranslated;
	private Long totalStrings;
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

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public List<LanguageDO> getLanguages() {
		return languages;
	}

	public void setLanguages(List<LanguageDO> languages) {
		this.languages = languages;
	}

	public Long getTotalTerms() {
		return totalTerms;
	}

	public void setTotalTerms(Long totalTerms) {
		this.totalTerms = totalTerms;
	}

	public Long getTotalTranslated() {
		return totalTranslated;
	}

	public void setTotalTranslated(Long totalTranslated) {
		this.totalTranslated = totalTranslated;
	}

	public Long getTotalRawTranslated() {
		return totalRawTranslated;
	}

	public void setTotalRawTranslated(Long totalRawTranslated) {
		this.totalRawTranslated = totalRawTranslated;
	}

	public Long getTotalStrings() {
		return totalStrings;
	}

	public void setTotalStrings(Long totalStrings) {
		this.totalStrings = totalStrings;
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
