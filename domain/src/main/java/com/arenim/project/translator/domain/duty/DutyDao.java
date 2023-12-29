package com.arenim.project.translator.domain.duty;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

import java.util.List;

public interface DutyDao {
	PagedData<DutyDO> pageDuty(PagedRequest pageCriteria, PageDutySearchDO searchCriteria);

	List<DutyStatDO> getAllDuty();

	PagedData<ReportsDO> pageReports(PagedRequest pageCriteria, PageReportsSearchDO searchCriteria);

	List<ReportsStatDO> getAllReports();

	void create(DutyDO dutyDO);
}
