package com.arenim.project.translator.springboot.service.language;


import com.arenim.project.translator.domain.language.LanguageDO;
import com.arenim.project.translator.springboot.model.LanguageDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface LanguageMapper {
	LanguageMapper INSTANCE = Mappers.getMapper(LanguageMapper.class);

	LanguageDTO map(LanguageDO languageDO);
	LanguageDO map(LanguageDTO languageDTO);
}
