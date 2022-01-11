package com.arenim.project.translator.domain.duty;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

public interface DutyDao {
	PagedData<DutyDO> pageDuty(PagedRequest pageCriteria, PageDutySearchDO searchCriteria);
}
