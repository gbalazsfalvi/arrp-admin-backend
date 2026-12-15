package hu.balazsfalvi.arrp.admin.repository.jobgrades;

import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.admin.domain.jobgrades.JobGradesDO;
import hu.balazsfalvi.arrp.admin.domain.jobgrades.PageJobGradesSearchDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface JobGradesDaoMapper {
	List<JobGradesDO> page(@Param("page") PagedRequest pagedRequest,@Param("param") PageJobGradesSearchDO searchParams);

	Long count(@Param("param") PageJobGradesSearchDO searchParams);

	void edit(@Param("jobName") String jobName,@Param("salary") Long salary, @Param("grade") Long grade);
}
