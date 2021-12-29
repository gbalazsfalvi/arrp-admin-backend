package com.arenim.project.translator.repository.project;

import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.project.ProjectDO;
import com.arenim.project.translator.domain.project.ProjectDetailsKeyDO;
import com.arenim.project.translator.domain.project.ProjectDetailsSearchDO;
import com.arenim.project.translator.repository.generator.UniqueIdExist;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;
import java.util.Set;

public interface ProjectDetailsKeyDaoMapper extends UniqueIdExist {
	void insertOrUpdate(ProjectDetailsKeyDO projectDetailsKeyDO);
	/*
		@projectId
		@keyName
		@keyId
	 */
	List<ProjectDetailsKeyDO> getKeyDetails(@Param("param") Map<String, Object> param);

	void deleteByProjectId(Long projectId);

	void deleteById(Long keyId);

	Set<Long> getIds(@Param("page") PagedRequest page, @Param("param") ProjectDetailsSearchDO searchParams);

	List<ProjectDetailsKeyDO> page(@Param("ids") List<Long> ids, @Param("page") PagedRequest page);

	Long count(@Param("param") ProjectDetailsSearchDO searchParams);

    List<ProjectDetailsKeyDO> getKeysWithValuesByProjectId(@Param("projectId") Long projectId, @Param("keyIds") List<String> keyIds);
}
