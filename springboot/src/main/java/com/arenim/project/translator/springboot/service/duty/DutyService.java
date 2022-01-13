package com.arenim.project.translator.springboot.service.duty;

import com.arenim.project.translator.domain.duty.DutyDao;
import com.arenim.project.translator.domain.duty.DutyStatDO;
import com.arenim.project.translator.springboot.api.DutyApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;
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

	@Override
	public ResponseEntity<GetAllDutyResponse> getAllDuty(GetAllDutyRequest getAllDutyRequest) throws Exception {
		List<DutyStatDO> data = new ArrayList<>();
		if (getAllDutyRequest.getSecCode().equals(1234L)) {
			data = dutyDao.getAllDuty();
		}
		List<DutyStatDTO> respData = data.stream().map(DutyMapper.INSTANCE::map).collect(Collectors.toList());
		var response = new GetAllDutyResponse();
		response.setData(respData);
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<CreateDutyResponse> createDuty(CreateDutyRequest createDutyRequest) throws Exception {
		dutyDao.create(DutyMapper.INSTANCE.map(createDutyRequest.getDuty()));
		var resp = new CreateDutyResponse();
		resp.setRc(0);
		return ResponseEntity.ok(resp);
	}
}
