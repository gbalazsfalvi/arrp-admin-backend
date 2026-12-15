package hu.balazsfalvi.arrp.admin.domain.duty;

import hu.balazsfalvi.arrp.admin.domain.common.PagedData;
import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;

import java.util.List;

public interface DutyDao {
	PagedData<DutyDO> pageDuty(PagedRequest pageCriteria, PageDutySearchDO searchCriteria);

	List<DutyStatDO> getAllDuty();

	PagedData<ReportsDO> pageReports(PagedRequest pageCriteria, PageReportsSearchDO searchCriteria);

	List<ReportsStatDO> getAllReports();

	void create(DutyDO dutyDO);
}
