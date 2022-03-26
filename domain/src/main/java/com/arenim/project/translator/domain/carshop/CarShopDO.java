package com.arenim.project.translator.domain.carshop;

public class CarShopDO {

	private Long id;
	private String identifier;
	private Long price;
	private String type;
	private String plate;
	private String carName;
	private String model;

	public CarShopDO() {
	}

	public CarShopDO(Long id, String identifier, Long price, String type, String plate, String carName, String model) {
		this.id = id;
		this.identifier = identifier;
		this.price = price;
		this.type = type;
		this.plate = plate;
		this.carName = carName;
		this.model = model;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getIdentifier() {
		return identifier;
	}

	public void setIdentifier(String identifier) {
		this.identifier = identifier;
	}

	public Long getPrice() {
		return price;
	}

	public void setPrice(Long price) {
		this.price = price;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getPlate() {
		return plate;
	}

	public void setPlate(String plate) {
		this.plate = plate;
	}

	public String getCarName() {
		return carName;
	}

	public void setCarname(String carName) {
		this.carName = carName;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}
}
