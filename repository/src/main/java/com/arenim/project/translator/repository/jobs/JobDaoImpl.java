package com.arenim.project.translator.repository.jobs;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.jobs.EditJobsRequestDO;
import com.arenim.project.translator.domain.jobs.JobDao;
import com.arenim.project.translator.domain.jobs.JobsDO;
import com.arenim.project.translator.domain.jobs.PageJobsSearchDO;

import java.util.List;

public class JobDaoImpl implements JobDao {

	private JobDaoMapper jobDaoMapper;

	public JobDaoImpl(JobDaoMapper jobDaoMapper) {
		this.jobDaoMapper = jobDaoMapper;
	}

	@Override
	public PagedData<JobsDO> pageJobs(PagedRequest pagedRequest, PageJobsSearchDO searchParams) {
		List<JobsDO> list = jobDaoMapper.page(pagedRequest, searchParams);
		Long totalCount = jobDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}

	@Override
	public void editJob(EditJobsRequestDO mappedRequest) {
		jobDaoMapper.edit(mappedRequest.getName(), mappedRequest.getLabel());
	}
}
