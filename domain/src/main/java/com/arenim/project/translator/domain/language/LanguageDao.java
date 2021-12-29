package com.arenim.project.translator.domain.language;

import java.util.List;

public interface LanguageDao {
	LanguageDO getByAlpha2(String alpha2);
	LanguageDO getByName(String name);
	LanguageDO getById(Long id);
	List<LanguageDO> getAll();
}
