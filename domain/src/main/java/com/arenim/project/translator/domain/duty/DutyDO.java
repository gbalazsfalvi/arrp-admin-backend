package com.arenim.project.translator.domain.duty;

import java.time.LocalDateTime;

public class DutyDO {
	private String identifier;
	private String name;
	private LocalDateTime savedate;
	private Long minutes;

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

	public Long getMinutes() {
		return minutes;
	}

	public void setMinutes(Long minutes) {
		this.minutes = minutes;
	}
}
