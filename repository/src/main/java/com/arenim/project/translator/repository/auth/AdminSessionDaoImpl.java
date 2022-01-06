package com.arenim.project.translator.repository.auth;



import com.arenim.project.translator.domain.adminsession.AdminSessionDO;
import com.arenim.project.translator.domain.adminsession.AdminSessionDao;
import org.springframework.util.Assert;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.Map;
import java.util.Optional;

public class AdminSessionDaoImpl implements AdminSessionDao {

    private AdminSessionDaoMapper adminSessionDaoMapper;

    public AdminSessionDaoImpl(AdminSessionDaoMapper adminSessionDaoMapper) {
        this.adminSessionDaoMapper = adminSessionDaoMapper;
    }

    @Override
    public void removeExpiredSessions() {
        adminSessionDaoMapper.removeExpiredSessions();
    }

    @Override
    public Optional<AdminSessionDO> get(String sessionId) {
		Assert.notNull(sessionId, "AdminSession sessionId can not be null");
		adminSessionDaoMapper.removeExpiredSessions();
		Map<String, Object> params = Collections.singletonMap("sessionId", sessionId);
		var adminSession = adminSessionDaoMapper.getSession(params);
		return Optional.of(adminSession);
    }

    @Override
    public void insertAdminSession(AdminSessionDO adminSessionDO) {
        adminSessionDaoMapper.insert(adminSessionDO);
    }

    @Override
    public AdminSessionDO getByAdminId(Long adminId) {
		Assert.notNull(adminId, "AdminSession adminId can not be null");
		adminSessionDaoMapper.removeExpiredSessions();
		Map<String, Object> params = Collections.singletonMap("adminId", adminId);
		return adminSessionDaoMapper.getSession(params);
    }

    @Override
    public void deleteExistedAdminSession(Long adminId) {
        adminSessionDaoMapper.deleteAdminSession(adminId);
    }

    @Override
    public void update(AdminSessionDO adminSession) {
		adminSession.setExpiry(expiry());
		adminSessionDaoMapper.update(adminSession);
    }

	private LocalDateTime expiry() {
		long EXPIRY_SECONDS = 1800L;
		return LocalDateTime.now().plus(EXPIRY_SECONDS, ChronoUnit.SECONDS);
	}
}
