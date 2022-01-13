package com.arenim.project.translator.repository.duty;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.duty.DutyDO;
import com.arenim.project.translator.domain.duty.DutyDao;
import com.arenim.project.translator.domain.duty.DutyStatDO;
import com.arenim.project.translator.domain.duty.PageDutySearchDO;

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
	public List<DutyStatDO> getAllDuty() {
		return dutyDaoMapper.getAll();
	}

	@Override
	public void create(DutyDO dutyDO) {
		dutyDaoMapper.create(dutyDO);
	}
}
