package com.arenim.project.translator.springboot.service.duty;

import com.arenim.project.translator.domain.duty.DutyDO;
import com.arenim.project.translator.domain.duty.DutyStatDO;
import com.arenim.project.translator.domain.duty.PageDutySearchDO;
import com.arenim.project.translator.springboot.model.DutyDTO;
import com.arenim.project.translator.springboot.model.DutyStatDTO;
import com.arenim.project.translator.springboot.model.PageDutySearch;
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
}
