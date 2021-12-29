package com.arenim.project.translator.springboot.service.language;

import com.arenim.project.translator.domain.language.LanguageDao;
import com.arenim.project.translator.springboot.api.LanguageApiDelegate;
import com.arenim.project.translator.springboot.model.LanguageDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.stream.Collectors;

public class LanguageService implements LanguageApiDelegate {
	private final LanguageDao languageDao;

	public LanguageService(LanguageDao languageDao) {
		this.languageDao = languageDao;
	}

	@Override
	public ResponseEntity<List<LanguageDTO>> getAllLanguages() throws Exception {
		var langsDTO = this.languageDao.getAll()
			.stream()
			.map(LanguageMapper.INSTANCE::map)
			.collect(Collectors.toList());
		return ResponseEntity.ok(langsDTO);
	}
}
