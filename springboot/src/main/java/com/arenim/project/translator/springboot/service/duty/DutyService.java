package com.arenim.project.translator.springboot.service.duty;

import com.arenim.project.translator.domain.duty.DutyDao;
import com.arenim.project.translator.springboot.api.DutyApiDelegate;
import com.arenim.project.translator.springboot.model.PageDutyRequest;
import com.arenim.project.translator.springboot.model.PageDutyResponse;
import com.arenim.project.translator.springboot.model.PageJobsResponse;
import com.arenim.project.translator.springboot.service.jobs.JobMapper;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.springframework.http.ResponseEntity;

import java.util.stream.Collectors;

public class DutyService implements DutyApiDelegate {

	private DutyDao dutyDao;

	public DutyService(DutyDao dutyDao) {
		this.dutyDao = dutyDao;
	}

	@Override
	public ResponseEntity<PageDutyResponse> pageDuty(PageDutyRequest request) throws Exception {
		var searchCriteria = DutyMapper.INSTANCE.map(request.getSearch());
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = dutyDao.pageDuty(pageCriteria, searchCriteria);
		var data = pageData.getData().stream().map(DutyMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageDutyResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}
}
