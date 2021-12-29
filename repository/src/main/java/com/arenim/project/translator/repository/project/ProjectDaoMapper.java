package com.arenim.project.translator.repository.project;

import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.language.LanguageDO;
import com.arenim.project.translator.domain.project.ProjectDO;
import com.arenim.project.translator.domain.project.ProjectDetailsFileDO;
import com.arenim.project.translator.domain.project.ProjectSearchDO;
import com.arenim.project.translator.repository.generator.UniqueIdExist;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Set;

public interface ProjectDaoMapper extends UniqueIdExist {
	void insertOrUpdate(ProjectDO projectDO);

	ProjectDO getProjectByName(@Param("name") String name);

	ProjectDO getProjectById(@Param("id") Long id);

	Set<Long> getIds(@Param("page") PagedRequest page, @Param("param") ProjectSearchDO param);

	List<ProjectDO> page(@Param("ids") List<Long> ids, @Param("page") PagedRequest page);

	List<LanguageDO> getLanguages(@Param("projectId") Long projectId);

	Long count(@Param("param") ProjectSearchDO param);

	void deleteByProjectId(Long projectId);

	List<ProjectDetailsFileDO> getFileData(@Param("projectId") Long projectId,@Param("langId") Long langId);

}
