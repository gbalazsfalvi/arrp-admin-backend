package com.arenim.project.translator.springboot.service.jobgrades;

import com.arenim.project.translator.domain.jobgrades.EditJobGradesRequestDO;
import com.arenim.project.translator.domain.jobgrades.JobGradesDO;
import com.arenim.project.translator.domain.jobgrades.PageJobGradesSearchDO;
import com.arenim.project.translator.springboot.model.EditJobGradesRequest;
import com.arenim.project.translator.springboot.model.JobGradesDTO;
import com.arenim.project.translator.springboot.model.PageJobGradesSearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface JobGradesMapper {
	JobGradesMapper INSTANCE = Mappers.getMapper(JobGradesMapper.class);

	PageJobGradesSearchDO map(PageJobGradesSearch search);

	JobGradesDTO map(JobGradesDO jobsDO);

	EditJobGradesRequestDO map(EditJobGradesRequest request);
}
