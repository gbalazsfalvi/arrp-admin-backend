package com.arenim.project.translator.springboot.service.projectdetails;


import com.arenim.project.translator.domain.project.ProjectDetailsKeyDO;
import com.arenim.project.translator.springboot.model.ProjectDetailsKeyDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ProjectDetailsMapper {
	ProjectDetailsMapper INSTANCE = Mappers.getMapper(ProjectDetailsMapper.class);

	ProjectDetailsKeyDTO map(ProjectDetailsKeyDO projectDetailsKeyDO);

	ProjectDetailsKeyDO map(ProjectDetailsKeyDTO projectDetailsKeyDTO);
}
