package com.arenim.project.translator.springboot.service.duty;

import com.arenim.project.translator.domain.duty.*;
import com.arenim.project.translator.springboot.model.*;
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
