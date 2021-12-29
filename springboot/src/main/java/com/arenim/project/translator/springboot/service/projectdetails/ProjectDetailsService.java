package com.arenim.project.translator.springboot.service.projectdetails;

import com.arenim.project.translator.domain.adminsession.AdminSessionDO;
import com.arenim.project.translator.domain.language.LanguageDao;
import com.arenim.project.translator.domain.project.*;
import com.arenim.project.translator.springboot.api.ProjectDetailsApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.project.ProjectMapper;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import com.arenim.project.translator.springboot.service.rc.exception.KeyAlreadyExistException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ProjectDetailsService implements ProjectDetailsApiDelegate {
	private final ProjectDao projectDao;
	private final LanguageDao languageDao;

	public ProjectDetailsService(ProjectDao projectDao, LanguageDao languageDao) {
		this.projectDao = projectDao;
		this.languageDao = languageDao;
	}

	@Override
	public ResponseEntity<ResponseBase> createProjectDetails(CreateProjectDetailsRequest request) throws Exception {
		var keyDOExist = projectDao.getKeyWithValuesByKey(request.getKey());
		if (keyDOExist != null) {
			throw new KeyAlreadyExistException();
		}
		AdminSessionDO adminSessionDO = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		ProjectDetailsKeyDO keyDO = new ProjectDetailsKeyDO();
		keyDO.setProjectId(request.getProjectId());
		keyDO.setKey(request.getKey());
		keyDO.setCreatedBy(adminSessionDO.getAdminId().toString());
		List<ProjectDetailsValueDO> valueDOList = new ArrayList<>();
		for (var val : request.getValues()) {
			ProjectDetailsValueDO valueDO = new ProjectDetailsValueDO();
			valueDO.setCreatedBy(adminSessionDO.getAdminId().toString());
			valueDO.setLanguage(ProjectMapper.INSTANCE.map(val.getLanguage()));
			valueDO.setValue(val.getValue());
			valueDO.setProjectId(request.getProjectId());
			valueDOList.add(valueDO);
		}
		keyDO.setValues(valueDOList);
		projectDao.saveProjectDetails(keyDO);
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(ResponseBase.class));
	}

	@Override
	public ResponseEntity<ResponseBase> modifyProjectDetails(ModifyProjectDetailsRequest request) throws Exception {
		AdminSessionDO adminSessionDO = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		ProjectDetailsKeyDO keyDO = projectDao.getKeyWithValuesByKeyId(request.getId());
		keyDO.setKey(request.getKey());
		keyDO.setProjectId(request.getProjectId());
		keyDO.setComment(request.getComment());
		keyDO.setModifiedBy(adminSessionDO.getAdminId().toString());
		List<ProjectDetailsValueDO> valueDOList = new ArrayList<>();
		for (var val : request.getValues()) {
			ProjectDetailsValueDO valueDO = new ProjectDetailsValueDO();
			if (val.getId() != null) {
				valueDO = keyDO.getValues().stream().filter(v -> v.getId().equals(val.getId())).findFirst().orElse(null);
				if (valueDO == null) {
					valueDO = new ProjectDetailsValueDO();
					valueDO.setLanguage(ProjectMapper.INSTANCE.map(val.getLanguage()));
					valueDO.setProjectId(request.getProjectId());
				}
			}
			valueDO.setValue(val.getValue());
			if (valueDO.getValue() != null && valueDO.getValue().trim().isEmpty()) {
				valueDO.setValue(null);
			}
			valueDO.setRawTranslate(val.getRawTranslate());
			if (valueDO.getValue() == null) {
				valueDO.setRawTranslate(null);
			}
			valueDO.setModifiedBy(adminSessionDO.getAdminId().toString());
			valueDOList.add(valueDO);
		}
		keyDO.setValues(valueDOList);
		projectDao.saveProjectDetails(keyDO);
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(ResponseBase.class));
	}

	@Override
	public ResponseEntity<ResponseBase> deleteProjectDetails(DeleteProjectDetailsRequest request) throws Exception {
		projectDao.deleteProjectDetails(request.getId());
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(ResponseBase.class));
	}

	@Override
	public ResponseEntity<PageProjectDetailsResponse> pageProjectDetails(PageProjectDetailsRequest request) throws Exception {
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = projectDao.pageProjectDetails(pageCriteria, new ProjectDetailsSearchDO(
			request.getSearch().getProjectId(),
			request.getSearch().getQuickSearch(),
			request.getSearch().getKey(),
			request.getSearch().getValue(),
			request.getSearch().getRawTranslate(),
			request.getSearch().getLangId(),
			request.getSearch().getComment()
		));
		var data = pageData.getData().stream().map(ProjectDetailsMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageProjectDetailsResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}



	private String getFileName(FileType fileType, Long langId) {
		var language = languageDao.getById(langId);
		var fileName = "locale_" + language.getAlpha2();
		switch (fileType) {
			case JSON:
				return fileName + ".json";
			case ANDROID_XML:
				return fileName + ".xml";
			case IOS_STRINGS:
				return fileName + ".strings";
			default:
				return fileName;
		}
	}


}
