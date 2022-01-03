package com.arenim.project.translator.domain.jobgrades;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

public interface JobGradesDao {
    PagedData<JobGradesDO> pageJobGrades(PagedRequest pageCriteria, PageJobGradesSearchDO searchCriteria);

	void editJobGrades(EditJobGradesRequestDO mappedRequest);
}
