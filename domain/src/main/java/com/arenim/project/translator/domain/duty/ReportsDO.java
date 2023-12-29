package com.arenim.project.translator.domain.duty;

import java.time.LocalDateTime;

public class ReportsDO {

	private String identifier;
	private String name;
	private LocalDateTime savedate;
	private Long count;

	public String getIdentifier() {
		return identifier;
	}

	public void setIdentifier(String identifier) {
		this.identifier = identifier;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public LocalDateTime getSavedate() {
		return savedate;
	}

	public void setSavedate(LocalDateTime savedate) {
		this.savedate = savedate;
	}

	public Long getCount() {
		return count;
	}

	public void setCount(Long count) {
		this.count = count;
	}
}
