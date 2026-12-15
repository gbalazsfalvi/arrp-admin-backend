package hu.balazsfalvi.arrp.admin.repository.duty;

import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.admin.domain.duty.*;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface DutyDaoMapper {
    List<DutyDO> page(@Param("page") PagedRequest pagedRequest,@Param("param") PageDutySearchDO searchParams);

	Long count(@Param("param") PageDutySearchDO searchParams);

	List<DutyStatDO> getAll();

	void create(@Param("dutyDO") DutyDO dutyDO);

    List<ReportsDO> pageReports(@Param("page") PagedRequest pagedRequest, @Param("param") PageReportsSearchDO searchParams);

	Long countReports(@Param("param") PageReportsSearchDO searchParams);

	List<ReportsStatDO> getAllReports();
}
