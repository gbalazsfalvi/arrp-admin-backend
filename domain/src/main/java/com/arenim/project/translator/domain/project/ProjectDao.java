package com.arenim.project.translator.domain.project;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

import java.util.List;

public interface ProjectDao {
	PagedData<ProjectDO> pageProject(PagedRequest pagedRequest, ProjectSearchDO searchParams);

	ProjectDO getProjectByName(String name);

	ProjectDO getProjectById(Long projectId);

	Long  createProject(ProjectDO projectDO);

	void modifyProject(ProjectDO projectDO);

	void deleteProject(Long projectId);

	List<ProjectDetailsKeyDO> getKeysWithValuesByProjectId(Long projectId);

	List<ProjectDetailsKeyDO> getKeysWithValuesByProjectId(Long projectId, List<String> keyIds);

	ProjectDetailsKeyDO getKeyWithValuesByKey(String key);

	ProjectDetailsKeyDO getKeyWithValuesByKeyId(Long keyId);

	void saveProjectDetails(ProjectDetailsKeyDO projectDetailsKeyDO);

	void deleteProjectDetails(Long keyId);

	PagedData<ProjectDetailsKeyDO> pageProjectDetails(PagedRequest pageCriteria, ProjectDetailsSearchDO projectDetailsSearchDO);

	Boolean alreadyExistLanguage(Long projectId, Long languageId);

	void deleteLanguageFromProject(Long projectId, Long languageId);

	List<ProjectDetailsFileDO> getFileData(Long projectId, Long langId);
}
