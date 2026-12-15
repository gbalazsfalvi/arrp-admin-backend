package hu.balazsfalvi.arrp.admin.springboot.service.duty;

import hu.balazsfalvi.arrp.admin.domain.duty.*;
import hu.balazsfalvi.arrp.admin.springboot.model.*;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DutyMapper {
	DutyMapper INSTANCE = Mappers.getMapper(DutyMapper.class);


	PageDutySearchDO map(PageDutySearch search);

	DutyDTO map(DutyDO dutyDO);
	DutyDO map(DutyDTO dutyDTO);
	DutyStatDO map(DutyStatDTO dutyStatDTO);
	DutyStatDTO map(DutyStatDO dutyStatDTO);



	PageReportsSearchDO map(PageReportsSearch search);

	ReportsDTO map(ReportsDO reportsDO);
	ReportsDO map(ReportsDTO dutyDTO);
	ReportsStatDO map(ReportsStatDTO reportsStatDTO);
	ReportsStatDTO map(ReportsStatDO reportsStatDO);
}
