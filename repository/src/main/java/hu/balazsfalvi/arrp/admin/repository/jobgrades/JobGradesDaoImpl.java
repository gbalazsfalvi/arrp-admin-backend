package hu.balazsfalvi.arrp.admin.repository.jobgrades;

import hu.balazsfalvi.arrp.admin.domain.common.PagedData;
import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.admin.domain.jobgrades.EditJobGradesRequestDO;
import hu.balazsfalvi.arrp.admin.domain.jobgrades.JobGradesDO;
import hu.balazsfalvi.arrp.admin.domain.jobgrades.JobGradesDao;
import hu.balazsfalvi.arrp.admin.domain.jobgrades.PageJobGradesSearchDO;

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
