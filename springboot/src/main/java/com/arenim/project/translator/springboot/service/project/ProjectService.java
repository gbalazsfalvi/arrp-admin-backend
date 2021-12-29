package com.arenim.project.translator.springboot.service.project;

import com.arenim.project.translator.domain.admin.OwnedPermissionDO;
import com.arenim.project.translator.domain.adminsession.AdminSessionDO;
import com.arenim.project.translator.domain.project.*;
import com.arenim.project.translator.springboot.api.ProjectApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.language.LanguageMapper;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import com.arenim.project.translator.springboot.service.rc.exception.AlreadyExistLanguageInProjectException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ProjectService implements ProjectApiDelegate {
	private final ProjectDao projectDao;

	public ProjectService(ProjectDao projectDao) {
		this.projectDao = projectDao;
	}

	@Override
	public ResponseEntity<CreateProjectResponse> createProject(CreateProjectRequest request) throws Exception {
		AdminSessionDO adminSessionDO = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		ProjectDO projectDO = ProjectMapper.INSTANCE.map(request);
		projectDO.setCreatedBy(adminSessionDO.getAdminId().toString());
		var id = projectDao.createProject(projectDO);
		var response = SuccessReponse.newSuccessResponse(CreateProjectResponse.class)
			.projectId(id);
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<ResponseBase> deleteProjects(DeleteProjectsRequest request) throws Exception {
		for (var id : request.getIds()) {
			projectDao.deleteProject(id);
		}
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(ResponseBase.class));
	}

	@Override
	public ResponseEntity<ResponseBase> modifyProject(ModifyProjectRequest request) throws Exception {
		AdminSessionDO adminSessionDO = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		ProjectDO projectDO = ProjectMapper.INSTANCE.map(request);
		projectDO.setModifiedBy(adminSessionDO.getAdminId().toString());
		projectDao.modifyProject(projectDO);
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(ResponseBase.class));
	}

	@Override
	public ResponseEntity<ResponseBase> addLanguageToProject(AddLanguageToProjectRequest request) throws Exception {
		Boolean exist = projectDao.alreadyExistLanguage(request.getProjectId(), request.getLanguage().getId());
		if (exist) {
			throw new AlreadyExistLanguageInProjectException();
		}
		AdminSessionDO adminSessionDO = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		List<ProjectDetailsKeyDO> keyList = projectDao.getKeysWithValuesByProjectId(request.getProjectId());
		if (keyList.isEmpty()) {
			ProjectDetailsKeyDO keyDO = new ProjectDetailsKeyDO();
			keyDO.setKey("key.empty.example");
			keyDO.setProjectId(request.getProjectId());
			keyDO.setCreatedBy(adminSessionDO.getAdminId().toString());
			keyDO.setModifiedBy(adminSessionDO.getAdminId().toString());
			List<ProjectDetailsValueDO> valueDOList = new ArrayList<>();
			ProjectDetailsValueDO valueDO = new ProjectDetailsValueDO();
			valueDO.setLanguage(LanguageMapper.INSTANCE.map(request.getLanguage()));
			valueDO.setProjectId(request.getProjectId());
			valueDO.setCreated(LocalDateTime.now());
			valueDO.setValue("");
			valueDO.setRawTranslate(null);
			valueDO.setCreatedBy(adminSessionDO.getAdminId().toString());
			valueDO.setModifiedBy(adminSessionDO.getAdminId().toString());
			valueDOList.add(valueDO);
			keyDO.setValues(valueDOList);
			projectDao.saveProjectDetails(keyDO);
			return ResponseEntity.ok(SuccessReponse.newSuccessResponse(ResponseBase.class));
		}
		for (var key : keyList) {
			ProjectDetailsValueDO valueDO = new ProjectDetailsValueDO();
			valueDO.setLanguage(ProjectMapper.INSTANCE.map(request.getLanguage()));
			valueDO.setProjectId(request.getProjectId());
			valueDO.setKeyId(key.getId());
			valueDO.setModifiedBy(adminSessionDO.getAdminId().toString());
			if (key.getValues() != null) {
				key.getValues().add(valueDO);
			} else {
				key.setValues(Collections.singletonList(valueDO));
			}
			projectDao.saveProjectDetails(key);
		}
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(ResponseBase.class));
	}

	@Override
	public ResponseEntity<ResponseBase> deleteLanguage(DeleteLanguageRequest request) throws Exception {
		projectDao.deleteLanguageFromProject(request.getProjectId(), request.getLanguageId());
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(ResponseBase.class));
	}

	@Override
	public ResponseEntity<PageProjectsResponse> pageProjects(PageProjectsRequest request) throws Exception {
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var searchCriteria = createSearchCriteria(request);
		var pageData = projectDao.pageProject(pageCriteria, searchCriteria);
		var data = pageData.getData().stream().map(ProjectMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageProjectsResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}

	private ProjectSearchDO createSearchCriteria(PageProjectsRequest request) {
		var permittedProjectIds = getPermittedProjectIds();
		var requestedIds = request.getSearch().getIds();
		if (requestedIds == null || requestedIds.isEmpty()) {
			requestedIds = permittedProjectIds;
		} else {
			requestedIds = requestedIds.stream()
				.filter(permittedProjectIds::contains)
				.collect(Collectors.toList());
		}
		return new ProjectSearchDO(request.getSearch().getName(), requestedIds);
	}

	private List<Long> getPermittedProjectIds() {
		var adminDetails = getAdminDetails();
		return adminDetails.getAdmin().getOwnedPermissions().stream().map(OwnedPermissionDO::getProjectId).collect(Collectors.toList());
	}

	private AdminSessionDO getAdminDetails() {
		var authentication = SecurityContextHolder.getContext().getAuthentication();
		return (AdminSessionDO) authentication.getDetails();
	}
}
