package com.arenim.project.translator.repository.project;

import com.arenim.project.translator.domain.project.ProjectDetailsValueDO;
import com.arenim.project.translator.repository.generator.UniqueIdExist;
import org.apache.ibatis.annotations.Param;

public interface ProjectDetailsValueDaoMapper extends UniqueIdExist {
	void insertOrUpdate(ProjectDetailsValueDO projectDetailsValueDO);

	void deleteByProjectId(Long projectId);

	void deleteByKeyId(Long keyId);

	Boolean alreadyExistLanguage(@Param("projectId") Long projectId, @Param("languageId") Long languageId);

	void deleteLanguage(@Param("projectId") Long projectId, @Param("languageId") Long languageId);

}
