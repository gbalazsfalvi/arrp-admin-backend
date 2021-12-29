package com.arenim.project.translator.springboot.service.clientapi;

import com.arenim.project.translator.domain.language.LanguageDO;
import com.arenim.project.translator.domain.language.LanguageDao;
import com.arenim.project.translator.domain.project.ProjectDao;
import com.arenim.project.translator.springboot.api.ClientApiApiDelegate;
import com.arenim.project.translator.springboot.model.FileType;
import com.arenim.project.translator.springboot.service.rc.exception.InvalidFileTypeException;
import com.arenim.project.translator.springboot.service.rc.exception.InvalidLanguageException;
import com.arenim.project.translator.springboot.service.rc.exception.ProjectNotFoundException;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.List;

public class ClientApiService implements ClientApiApiDelegate {
	private final ProjectDao projectDao;
	private final LanguageDao languageDao;

	public ClientApiService(ProjectDao projectDao, LanguageDao languageDao) {
		this.projectDao = projectDao;
		this.languageDao = languageDao;
	}

	// Example:
	// http://localhost:8080/translator/service/client-api/get-file-transalte?projectId=5397930914&fileType=JSON&language=hu

	

	private LanguageDO checkExistenceAndGetLanguage(String alpha2) {
		var language = languageDao.getByAlpha2(alpha2);
		if (language == null) {
			throw new InvalidLanguageException();
		}
		return language;
	}

	private void checkProjectExistence(Long projectId) {
		var exist = projectDao.getProjectById(projectId);
		if (exist == null) {
			throw new ProjectNotFoundException();
		}
	}

	private void checkFileType(String fileType) {
		List<String> fileTypes = List.of("JSON", "ANDROID_XML", "IOS_STRINGS");
		if (!fileTypes.contains(fileType.toUpperCase())) {
			throw new InvalidFileTypeException("File type '" + fileType + "' is invalid");
		}
	}

	private String getFileName(FileType fileType, LanguageDO language) {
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
