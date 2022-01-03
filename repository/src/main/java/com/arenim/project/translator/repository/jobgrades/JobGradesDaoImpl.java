package com.arenim.project.translator.repository.jobgrades;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.jobgrades.EditJobGradesRequestDO;
import com.arenim.project.translator.domain.jobgrades.JobGradesDO;
import com.arenim.project.translator.domain.jobgrades.JobGradesDao;
import com.arenim.project.translator.domain.jobgrades.PageJobGradesSearchDO;

import java.util.List;

public class JobGradesDaoImpl implements JobGradesDao {

	private JobGradesDaoMapper jobGradesDaoMapper;

	public JobGradesDaoImpl(JobGradesDaoMapper jobGradesDaoMapper) {
		this.jobGradesDaoMapper = jobGradesDaoMapper;
	}

	@Override
	public PagedData<JobGradesDO> pageJobGrades(PagedRequest pagedRequest, PageJobGradesSearchDO searchParams) {
		List<JobGradesDO> list = jobGradesDaoMapper.page(pagedRequest, searchParams);
		Long totalCount = jobGradesDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}

	@Override
	public void editJobGrades(EditJobGradesRequestDO mappedRequest) {
		jobGradesDaoMapper.edit(mappedRequest.getJobName(), mappedRequest.getSalary(), mappedRequest.getGrade());
	}
}
