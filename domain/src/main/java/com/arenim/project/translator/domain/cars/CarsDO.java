package com.arenim.project.translator.domain.cars;

public class CarsDO {

	private String owner;
	private String plate;
	private String job;
	private String carhash;
	private String carname;

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public String getPlate() {
		return plate;
	}

	public void setPlate(String plate) {
		this.plate = plate;
	}

	public String getJob() {
		return job;
	}

	public void setJob(String job) {
		this.job = job;
	}

	public String getCarname() {
		return carname;
	}

	public void setCarname(String carname) {
		this.carname = carname;
	}

	public String getCarhash() {
		return carhash;
	}

	public void setCarhash(String carhash) {
		this.carhash = carhash;
	}
}
