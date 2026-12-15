package hu.balazsfalvi.arrp.admin.domain.jobs;

import hu.balazsfalvi.arrp.admin.domain.common.PagedData;
import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;

public interface JobDao {
	PagedData<JobsDO> pageJobs(PagedRequest pageCriteria, PageJobsSearchDO searchCriteria);

	void editJob(EditJobsRequestDO mappedRequest);
}
