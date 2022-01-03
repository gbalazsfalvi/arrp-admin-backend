package com.arenim.project.translator.domain.jobs;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

public interface JobDao {
	PagedData<JobsDO> pageJobs(PagedRequest pageCriteria, PageJobsSearchDO searchCriteria);

	void editJob(EditJobsRequestDO mappedRequest);
}
