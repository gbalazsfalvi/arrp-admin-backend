package com.arenim.project.translator.domain.community;

public class PageCommunitySearchDO {

	private String value;
	private String identifier;
	private String lastAdmin;
	private String lastMessage;
	private Boolean onlyActive;

	private Boolean onlyNewData;

	public PageCommunitySearchDO(String value, String identifier, String lastAdmin, String lastMessage, Boolean onlyActive, Boolean onlyNewData) {
		this.value = value;
		this.identifier = identifier;
		this.lastAdmin = lastAdmin;
		this.lastMessage = lastMessage;
		this.onlyActive = onlyActive;
		this.onlyNewData = onlyNewData;
	}

	public Boolean getOnlyNewData() {
		return onlyNewData;
	}

	public void setOnlyNewData(Boolean onlyNewData) {
		this.onlyNewData = onlyNewData;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getIdentifier() {
		return identifier;
	}

	public void setIdentifier(String identifier) {
		this.identifier = identifier;
	}

	public String getLastAdmin() {
		return lastAdmin;
	}

	public void setLastAdmin(String lastAdmin) {
		this.lastAdmin = lastAdmin;
	}

	public String getLastMessage() {
		return lastMessage;
	}

	public void setLastMessage(String lastMessage) {
		this.lastMessage = lastMessage;
	}

	public Boolean getOnlyActive() {
		return onlyActive;
	}

	public void setOnlyActive(Boolean onlyActive) {
		this.onlyActive = onlyActive;
	}
}
