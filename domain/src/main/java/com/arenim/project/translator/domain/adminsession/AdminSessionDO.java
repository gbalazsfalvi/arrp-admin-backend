package com.arenim.project.translator.domain.adminsession;

import com.arenim.project.translator.domain.admin.AdminDO;

import java.time.LocalDateTime;

public class AdminSessionDO {
    private Long id;
    private Long adminId;
	private AdminDO admin;
    private String sessionId;
    private String otpKey;
    private Integer otpCounter;
    private LocalDateTime expiry;
    public AdminSessionDO() {
    }

    public AdminSessionDO(Long id, Long adminId, String sessionId, String otpKey, Integer otpCounter, LocalDateTime expiry) {
        this.id = id;
        this.adminId = adminId;
        this.sessionId = sessionId;
        this.otpKey = otpKey;
        this.otpCounter = otpCounter;
        this.expiry = expiry;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAdminId() {
        return adminId;
    }

	public void setAdminId(Long adminId) {
        this.adminId = adminId;
    }

	public AdminDO getAdmin() {
		return admin;
	}

	public void setAdmin(AdminDO admin) {
		this.admin = admin;
	}

	public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getOtpKey() {
        return otpKey;
    }

    public void setOtpKey(String otpKey) {
        this.otpKey = otpKey;
    }

    public Integer getOtpCounter() {
        return otpCounter;
    }

    public void setOtpCounter(Integer otpCounter) {
        this.otpCounter = otpCounter;
    }

    public LocalDateTime getExpiry() {
        return expiry;
    }

    public void setExpiry(LocalDateTime expiry) {
        this.expiry = expiry;
    }
}
