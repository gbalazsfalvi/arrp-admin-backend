package com.arenim.project.translator.domain.adminsession;


import java.util.Optional;

public interface AdminSessionDao {
    void removeExpiredSessions();
    Optional<AdminSessionDO> get(String sessionId);
    void insertAdminSession(AdminSessionDO adminSessionDO);
    AdminSessionDO getByAdminId(Long id);

    void deleteExistedAdminSession(Long adminId);

    void update(AdminSessionDO adminSession);


}
