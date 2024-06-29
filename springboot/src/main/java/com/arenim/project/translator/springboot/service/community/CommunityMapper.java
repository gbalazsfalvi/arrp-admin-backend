package com.arenim.project.translator.springboot.service.community;

import com.arenim.project.translator.domain.community.CommunityDO;
import com.arenim.project.translator.domain.community.PageCommunitySearchDO;
import com.arenim.project.translator.springboot.model.CommunityDTO;
import com.arenim.project.translator.springboot.model.PageCommunitySearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CommunityMapper {

	CommunityMapper INSTANCE = Mappers.getMapper(CommunityMapper.class);

	PageCommunitySearchDO map(PageCommunitySearch search);


	CommunityDTO map(CommunityDO communityDTO);
}
