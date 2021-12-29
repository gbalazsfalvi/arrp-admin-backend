package com.arenim.project.translator.repository.language;

import com.arenim.project.translator.domain.language.LanguageDO;
import com.arenim.project.translator.domain.language.LanguageDao;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public class LanguageDaoImpl implements LanguageDao {
	private final LanguageDaoMapper languageDaoMapper;

	public LanguageDaoImpl(LanguageDaoMapper languageDaoMapper) {
		this.languageDaoMapper = languageDaoMapper;
	}

	@Override
	public LanguageDO getByAlpha2(String alpha2) {
		Map<String, Object> params = Collections.singletonMap("alpha2", alpha2);
		return languageDaoMapper.get(params);
	}

	@Override
	public LanguageDO getByName(String name) {
		Map<String, Object> params = Collections.singletonMap("name", name);
		return languageDaoMapper.get(params);
	}

	@Override
	public LanguageDO getById(Long id) {
		Map<String, Object> params = Collections.singletonMap("id", id);
		return languageDaoMapper.get(params);
	}

	@Override
	public List<LanguageDO> getAll() {
		return languageDaoMapper.getAll();
	}
}
