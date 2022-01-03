package com.arenim.project.translator.springboot.service.jobs;

import com.arenim.project.translator.domain.jobs.JobDao;
import com.arenim.project.translator.springboot.api.JobsApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.banlist.BanListMapper;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import com.arenim.project.translator.springboot.service.user.UserMapper;
import org.springframework.http.ResponseEntity;

import java.util.stream.Collectors;

public class JobService implements JobsApiDelegate {

	private JobDao jobDao;

	public JobService(JobDao jobsDao) {
		this.jobDao = jobsDao;
	}

	@Override
	public ResponseEntity<PageJobsResponse> pageJobs(PageJobsRequest request) throws Exception {
		var searchCriteria = JobMapper.INSTANCE.map(request.getSearch());
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = jobDao.pageJobs(pageCriteria, searchCriteria);
		var data = pageData.getData().stream().map(JobMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageJobsResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<EditJobsResponse> editJobs(EditJobsRequest request) throws Exception {
		var mappedRequest = JobMapper.INSTANCE.map(request);
		jobDao.editJob(mappedRequest);
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(EditJobsResponse.class));
	}

}
