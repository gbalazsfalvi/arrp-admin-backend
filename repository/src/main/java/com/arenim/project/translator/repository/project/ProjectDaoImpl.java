package com.arenim.project.translator.repository.project;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.project.*;
import com.arenim.project.translator.repository.generator.UniqueidGenerator;

import java.util.*;

public class ProjectDaoImpl implements ProjectDao {
	private final ProjectDaoMapper projectDaoMapper;
	private final ProjectDetailsKeyDaoMapper projectDetailsKeyDaoMapper;
	private final ProjectDetailsValueDaoMapper projectDetailsValueDaoMapper;

	private final UniqueidGenerator uniqueProjectIdGenerator;
	private final UniqueidGenerator uniqueProjectDetailsKeyIdGenerator;
	private final UniqueidGenerator uniqueProjectDetailsValueIdGenerator;

	public ProjectDaoImpl(ProjectDaoMapper projectDaoMapper, ProjectDetailsKeyDaoMapper projectDetailsKeyDaoMapper, ProjectDetailsValueDaoMapper projectDetailsValueDaoMapper) {
		this.projectDaoMapper = projectDaoMapper;
		this.projectDetailsKeyDaoMapper = projectDetailsKeyDaoMapper;
		this.projectDetailsValueDaoMapper = projectDetailsValueDaoMapper;
		this.uniqueProjectIdGenerator = new UniqueidGenerator(projectDaoMapper);
		this.uniqueProjectDetailsKeyIdGenerator = new UniqueidGenerator(projectDetailsKeyDaoMapper);
		this.uniqueProjectDetailsValueIdGenerator = new UniqueidGenerator(projectDetailsValueDaoMapper);
	}

	@Override
	public PagedData<ProjectDO> pageProject(PagedRequest pagedRequest, ProjectSearchDO searchParams) {
		Set<Long> ids = projectDaoMapper.getIds(pagedRequest, searchParams);
		if (ids.isEmpty() || searchParams.getIds().isEmpty()) {
			return new PagedData<>(Collections.emptyList(), 0L);
		}
		List<ProjectDO> list = projectDaoMapper.page(new ArrayList<>(ids), pagedRequest);
		Long totalCount = projectDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}

	@Override
	public ProjectDO getProjectByName(String name) {
		return projectDaoMapper.getProjectByName(name);
	}

	@Override
	public ProjectDO getProjectById(Long projectId) {
		return projectDaoMapper.getProjectById(projectId);
	}

	@Override
	public Long createProject(ProjectDO projectDO) {
		var id = uniqueProjectIdGenerator.generateUniqueId();
		projectDO.setId(id);
		var permissionId = uniqueProjectIdGenerator.generateUniqueId();
		projectDaoMapper.insertOrUpdate(projectDO);
		return id;
	}

	@Override
	public void modifyProject(ProjectDO projectDO) {
		projectDaoMapper.insertOrUpdate(projectDO);
	}

	@Override
	public void deleteProject(Long projectId) {
		projectDetailsValueDaoMapper.deleteByProjectId(projectId);
		projectDetailsKeyDaoMapper.deleteByProjectId(projectId);
		projectDaoMapper.deleteByProjectId(projectId);
	}

	@Override
	public List<ProjectDetailsKeyDO> getKeysWithValuesByProjectId(Long projectId) {
		Map<String, Object> param = Collections.singletonMap("projectId", projectId);
		return projectDetailsKeyDaoMapper.getKeyDetails(param);
	}

	@Override
	public List<ProjectDetailsKeyDO> getKeysWithValuesByProjectId(Long projectId, List<String> keyIds) {
		return projectDetailsKeyDaoMapper.getKeysWithValuesByProjectId(projectId, keyIds);
	}

	@Override
	public ProjectDetailsKeyDO getKeyWithValuesByKey(String key) {
		Map<String, Object> param = Collections.singletonMap("keyName", key);
		var result = projectDetailsKeyDaoMapper.getKeyDetails(param);
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		}
		return null;
	}

	@Override
	public ProjectDetailsKeyDO getKeyWithValuesByKeyId(Long keyId) {
		Map<String, Object> param = Collections.singletonMap("keyId", keyId);
		var result = projectDetailsKeyDaoMapper.getKeyDetails(param);
		if (result != null && !result.isEmpty()) {
			return result.get(0);
		}
		return null;
	}

	@Override
	public void saveProjectDetails(ProjectDetailsKeyDO keyDO) {
		if (keyDO.getId() == null) {
			var id = uniqueProjectDetailsKeyIdGenerator.generateUniqueId();
			keyDO.setId(id);
		}
		projectDetailsKeyDaoMapper.insertOrUpdate(keyDO);
		for (var val : keyDO.getValues()) {
			if (val.getId() == null) {
				var id = uniqueProjectDetailsValueIdGenerator.generateUniqueId();
				val.setId(id);
			}
			val.setProjectId(keyDO.getProjectId());
			val.setKeyId(keyDO.getId());
			projectDetailsValueDaoMapper.insertOrUpdate(val);
		}
	}

	@Override
	public void deleteProjectDetails(Long keyId) {
		projectDetailsValueDaoMapper.deleteByKeyId(keyId);
		projectDetailsKeyDaoMapper.deleteById(keyId);
	}

	@Override
	public PagedData<ProjectDetailsKeyDO> pageProjectDetails(PagedRequest pagedRequest, ProjectDetailsSearchDO searchParams) {
		// Custom dirty fix, because old mysql cannot handle distinct in while select ids
		pagedRequest.setPageSize(pagedRequest.getPageSize() * 2);
		Set<Long> ids = projectDetailsKeyDaoMapper.getIds(pagedRequest, searchParams);
		if (ids.isEmpty()) {
			return new PagedData<>(Collections.emptyList(), 0L);
		}
		List<ProjectDetailsKeyDO> list = projectDetailsKeyDaoMapper.page(new ArrayList<>(ids), pagedRequest);
		Long totalCount = projectDetailsKeyDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}

	@Override
	public Boolean alreadyExistLanguage(Long projectId, Long languageId) {
		return projectDetailsValueDaoMapper.alreadyExistLanguage(projectId, languageId);
	}

	@Override
	public void deleteLanguageFromProject(Long projectId, Long languageId) {
		projectDetailsValueDaoMapper.deleteLanguage(projectId, languageId);
	}

	@Override
	public List<ProjectDetailsFileDO> getFileData(Long projectId, Long langId) {
		return projectDaoMapper.getFileData(projectId, langId);
	}
}
