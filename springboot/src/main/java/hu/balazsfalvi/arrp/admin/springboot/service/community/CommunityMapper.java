package hu.balazsfalvi.arrp.admin.springboot.service.community;

import hu.balazsfalvi.arrp.admin.domain.community.CommunityDO;
import hu.balazsfalvi.arrp.admin.domain.community.PageCommunitySearchDO;
import hu.balazsfalvi.arrp.admin.springboot.model.CommunityDTO;
import hu.balazsfalvi.arrp.admin.springboot.model.PageCommunitySearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CommunityMapper {

	CommunityMapper INSTANCE = Mappers.getMapper(CommunityMapper.class);

	PageCommunitySearchDO map(PageCommunitySearch search);


	CommunityDTO map(CommunityDO communityDTO);
}
