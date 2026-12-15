package hu.balazsfalvi.arrp.admin.springboot.service.jobs;

import hu.balazsfalvi.arrp.admin.domain.jobs.EditJobsRequestDO;
import hu.balazsfalvi.arrp.admin.domain.jobs.JobsDO;
import hu.balazsfalvi.arrp.admin.domain.jobs.PageJobsSearchDO;
import hu.balazsfalvi.arrp.admin.springboot.model.EditJobsRequest;
import hu.balazsfalvi.arrp.admin.springboot.model.JobsDTO;
import hu.balazsfalvi.arrp.admin.springboot.model.PageJobsSearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface JobMapper {
	JobMapper INSTANCE = Mappers.getMapper(JobMapper.class);

	PageJobsSearchDO map(PageJobsSearch search);

	JobsDTO map(JobsDO jobsDO);

	EditJobsRequestDO map(EditJobsRequest request);
}
