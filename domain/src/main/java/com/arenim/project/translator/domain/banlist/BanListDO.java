package com.arenim.project.translator.domain.banlist;

public class BanListDO {

	private String license;
	private String reason;
	private Long minute;
	private Long permanent;
	private String playerIp;

	public String getLicense() {
		return license;
	}

	public void setLicense(String license) {
		this.license = license;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public Long getMinute() {
		return minute;
	}

	public void setMinute(Long minute) {
		this.minute = minute;
	}

	public Long getPermanent() {
		return permanent;
	}

	public void setPermanent(Long permanent) {
		this.permanent = permanent;
	}

	public String getPlayerIp() {
		return playerIp;
	}

	public void setPlayerIp(String playerIp) {
		this.playerIp = playerIp;
	}
}
