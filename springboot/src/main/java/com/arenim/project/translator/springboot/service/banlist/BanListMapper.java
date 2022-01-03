package com.arenim.project.translator.springboot.service.banlist;

import com.arenim.project.translator.domain.banlist.BanListDO;
import com.arenim.project.translator.domain.banlist.PageBanListSearchDO;
import com.arenim.project.translator.springboot.model.BanListDTO;
import com.arenim.project.translator.springboot.model.PageBanListSearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BanListMapper {
	BanListMapper INSTANCE = Mappers.getMapper(BanListMapper.class);

	PageBanListSearchDO map(PageBanListSearch search);

	BanListDTO map(BanListDO banListDO);
}
