package com.arenim.project.translator.springboot.service.project;


import com.arenim.project.translator.domain.language.LanguageDO;
import com.arenim.project.translator.domain.project.ProjectDO;
import com.arenim.project.translator.springboot.model.CreateProjectRequest;
import com.arenim.project.translator.springboot.model.LanguageDTO;
import com.arenim.project.translator.springboot.model.ModifyProjectRequest;
import com.arenim.project.translator.springboot.model.ProjectDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ProjectMapper {
	ProjectMapper INSTANCE = Mappers.getMapper(ProjectMapper.class);

	ProjectDTO map(ProjectDO projectDO);

	ProjectDO map(ProjectDTO projectDTO);

	ProjectDO map(CreateProjectRequest request);

	ProjectDO map(ModifyProjectRequest request);

	LanguageDO map(LanguageDTO languageDTO);
}
