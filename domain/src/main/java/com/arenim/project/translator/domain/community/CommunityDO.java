package com.arenim.project.translator.domain.community;

public class CommunityDO {
	private String identifier;
	private String name;
	private Long currentCommunityValue;
	private Long totalCommunityValue;
	private Long sepruk;
	private String lastMessage;
	private String lastAdmin;
	private Long typeOfCommunityWork;

	private String firstName;
	private String lastName;
	private String koziszorzo;

	public CommunityDO() {
	}

	public CommunityDO(String identifier, String name, Long currentCommunityValue, Long totalCommunityValue, Long sepruk, String lastMessage, String lastAdmin, Long typeOfCommunityWork, String firstName, String lastName, String koziszorzo) {
		this.identifier = identifier;
		this.name = name;
		this.currentCommunityValue = currentCommunityValue;
		this.totalCommunityValue = totalCommunityValue;
		this.sepruk = sepruk;
		this.lastMessage = lastMessage;
		this.lastAdmin = lastAdmin;
		this.typeOfCommunityWork = typeOfCommunityWork;
		this.firstName = firstName;
		this.lastName = lastName;
		this.koziszorzo = koziszorzo;
	}

	public String getKoziszorzo() {
		return koziszorzo;
	}

	public void setKoziszorzo(String koziszorzo) {
		this.koziszorzo = koziszorzo;
	}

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

	public Long getCurrentCommunityValue() {
		return currentCommunityValue;
	}

	public void setCurrentCommunityValue(Long currentCommunityValue) {
		this.currentCommunityValue = currentCommunityValue;
	}

	public Long getTotalCommunityValue() {
		return totalCommunityValue;
	}

	public void setTotalCommunityValue(Long totalCommunityValue) {
		this.totalCommunityValue = totalCommunityValue;
	}

	public Long getSepruk() {
		return sepruk;
	}

	public void setSepruk(Long sepruk) {
		this.sepruk = sepruk;
	}

	public String getLastMessage() {
		return lastMessage;
	}

	public void setLastMessage(String lastMessage) {
		this.lastMessage = lastMessage;
	}

	public String getLastAdmin() {
		return lastAdmin;
	}

	public void setLastAdmin(String lastAdmin) {
		this.lastAdmin = lastAdmin;
	}

	public Long getTypeOfCommunityWork() {
		return typeOfCommunityWork;
	}

	public void setTypeOfCommunityWork(Long typeOfCommunityWork) {
		this.typeOfCommunityWork = typeOfCommunityWork;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
}
