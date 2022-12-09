package com.arenim.project.translator.domain.user;

public class MoneyCountDO {
	private Long amount;
	private String dateName;

	public MoneyCountDO() {
	}

	public Long getAmount() {
		return amount;
	}

	public void setAmount(Long amount) {
		this.amount = amount;
	}

	public String getDateName() {
		return dateName;
	}

	public void setDateName(String dateName) {
		this.dateName = dateName;
	}
}
