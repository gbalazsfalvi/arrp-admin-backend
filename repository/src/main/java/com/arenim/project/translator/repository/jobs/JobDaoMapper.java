package com.arenim.project.translator.repository.jobs;

import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.jobs.JobsDO;
import com.arenim.project.translator.domain.jobs.PageJobsSearchDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface JobDaoMapper {
    List<JobsDO> page(@Param("page") PagedRequest pagedRequest,@Param("param") PageJobsSearchDO searchParams);

	Long count(@Param("param") PageJobsSearchDO searchParams);

	void edit(@Param("name") String name,@Param("label") String label);
}
