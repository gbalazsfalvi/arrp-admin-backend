package com.arenim.project.translator.domain.inventory;

public class PageInventorySearchDO {

	private String value;
	private String owner;
	private Boolean motel;
	private Boolean trunk;
	private String plate;
	private Boolean other;

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public Boolean getMotel() {
		return motel;
	}

	public void setMotel(Boolean motel) {
		this.motel = motel;
	}

	public Boolean getTrunk() {
		return trunk;
	}

	public void setTrunk(Boolean trunk) {
		this.trunk = trunk;
	}

	public String getPlate() {
		return plate;
	}

	public void setPlate(String plate) {
		this.plate = plate;
	}

	public Boolean getOther() {
		return other;
	}

	public void setOther(Boolean other) {
		this.other = other;
	}
}
