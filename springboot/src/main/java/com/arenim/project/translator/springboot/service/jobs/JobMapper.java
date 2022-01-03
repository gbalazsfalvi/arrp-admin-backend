package com.arenim.project.translator.springboot.service.jobs;

import com.arenim.project.translator.domain.jobs.EditJobsRequestDO;
import com.arenim.project.translator.domain.jobs.JobsDO;
import com.arenim.project.translator.domain.jobs.PageJobsSearchDO;
import com.arenim.project.translator.springboot.model.EditJobsRequest;
import com.arenim.project.translator.springboot.model.JobsDTO;
import com.arenim.project.translator.springboot.model.PageJobsSearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface JobMapper {
	JobMapper INSTANCE = Mappers.getMapper(JobMapper.class);

	PageJobsSearchDO map(PageJobsSearch search);

	JobsDTO map(JobsDO jobsDO);

	EditJobsRequestDO map(EditJobsRequest request);
}
