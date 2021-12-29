package com.arenim.project.translator.repository.auth;

import com.arenim.project.translator.domain.admin.OwnedPermissionDO;
import com.arenim.project.translator.domain.adminsession.AdminSessionDO;
import com.arenim.project.translator.domain.language.LanguageDO;
import com.arenim.project.translator.repository.generator.UniqueIdExist;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface AdminSessionDaoMapper extends UniqueIdExist {
	void removeExpiredSessions();

	void insert(@Param("session") AdminSessionDO adminSessionDO);

	AdminSessionDO getSession(Map<String, Object> params);

	void deleteAdminSession(Long adminId);

	void update(@Param("session") AdminSessionDO session);

	List<OwnedPermissionDO> getPermissionsById(@Param("adminId") Long id);

	List<LanguageDO> getLanguages(@Param("projectId") Long projectId);
}
