package hu.balazsfalvi.arrp.admin.repository.duty;

import hu.balazsfalvi.arrp.admin.domain.common.PagedData;
import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.admin.domain.duty.*;

import java.util.List;

public class DutyDaoImpl implements DutyDao {

	private DutyDaoMapper dutyDaoMapper;

	public DutyDaoImpl(DutyDaoMapper dutyDaoMapper) {
		this.dutyDaoMapper = dutyDaoMapper;
	}

	@Override
	public PagedData<DutyDO> pageDuty(PagedRequest pagedRequest, PageDutySearchDO searchParams) {
		List<DutyDO> list = dutyDaoMapper.page(pagedRequest, searchParams);
		Long totalCount = dutyDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}

	@Override
	public PagedData<ReportsDO> pageReports(PagedRequest pagedRequest, PageReportsSearchDO searchParams) {
		List<ReportsDO> list = dutyDaoMapper.pageReports(pagedRequest, searchParams);
		Long totalCount = dutyDaoMapper.countReports(searchParams);
		return new PagedData<>(list, totalCount);
	}

	@Override
	public List<ReportsStatDO> getAllReports() {
		return dutyDaoMapper.getAllReports();
	}

	@Override
	public List<DutyStatDO> getAllDuty() {
		return dutyDaoMapper.getAll();
	}

	@Override
	public void create(DutyDO dutyDO) {
		dutyDaoMapper.create(dutyDO);
	}
}
