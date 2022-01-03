package com.arenim.project.translator.repository.jobgrades;

import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.jobgrades.JobGradesDO;
import com.arenim.project.translator.domain.jobgrades.PageJobGradesSearchDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface JobGradesDaoMapper {
	List<JobGradesDO> page(@Param("page") PagedRequest pagedRequest,@Param("param") PageJobGradesSearchDO searchParams);

	Long count(@Param("param") PageJobGradesSearchDO searchParams);

	void edit(@Param("jobName") String jobName,@Param("salary") Long salary, @Param("grade") Long grade);
}
