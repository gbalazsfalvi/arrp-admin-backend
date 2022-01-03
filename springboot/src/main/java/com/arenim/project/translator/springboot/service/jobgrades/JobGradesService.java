package com.arenim.project.translator.springboot.service.jobgrades;

import com.arenim.project.translator.domain.jobgrades.JobGradesDao;
import com.arenim.project.translator.springboot.api.JobgradesApiDelegate;
import com.arenim.project.translator.springboot.model.EditJobGradesRequest;
import com.arenim.project.translator.springboot.model.EditJobGradesResponse;
import com.arenim.project.translator.springboot.model.PageJobGradesRequest;
import com.arenim.project.translator.springboot.model.PageJobGradesResponse;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.springframework.http.ResponseEntity;

import java.util.stream.Collectors;

public class JobGradesService implements JobgradesApiDelegate {

	private JobGradesDao jobGradesDao;

	public JobGradesService(JobGradesDao jobGradesDao) {
		this.jobGradesDao = jobGradesDao;
	}

	@Override
	public ResponseEntity<PageJobGradesResponse> pageJobGrades(PageJobGradesRequest request) throws Exception {
		var searchCriteria = JobGradesMapper.INSTANCE.map(request.getSearch());
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = jobGradesDao.pageJobGrades(pageCriteria, searchCriteria);
		var data = pageData.getData().stream().map(JobGradesMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageJobGradesResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<EditJobGradesResponse> editJobGrades(EditJobGradesRequest request) throws Exception {
		var mappedRequest = JobGradesMapper.INSTANCE.map(request);
		jobGradesDao.editJobGrades(mappedRequest);
		return ResponseEntity.ok(SuccessReponse.newSuccessResponse(EditJobGradesResponse.class));
	}


}
