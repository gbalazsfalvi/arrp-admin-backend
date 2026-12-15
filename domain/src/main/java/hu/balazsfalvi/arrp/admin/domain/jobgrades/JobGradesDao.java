package hu.balazsfalvi.arrp.admin.domain.jobgrades;

import hu.balazsfalvi.arrp.admin.domain.common.PagedData;
import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;

public interface JobGradesDao {
    PagedData<JobGradesDO> pageJobGrades(PagedRequest pageCriteria, PageJobGradesSearchDO searchCriteria);

	void editJobGrades(EditJobGradesRequestDO mappedRequest);
}
