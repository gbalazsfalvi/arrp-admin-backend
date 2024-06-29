package com.arenim.project.translator.springboot.service.community;

import com.arenim.project.translator.domain.community.CommunityDao;
import com.arenim.project.translator.springboot.api.CommunityApiDelegate;
import com.arenim.project.translator.springboot.model.PageCommunityRequest;
import com.arenim.project.translator.springboot.model.PageCommunityResponse;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.springframework.http.ResponseEntity;

import java.util.stream.Collectors;

public class CommunityService implements CommunityApiDelegate {

	private CommunityDao communityDao;

	public CommunityService(CommunityDao communityDao) {
		this.communityDao = communityDao;
	}

	@Override
	public ResponseEntity<PageCommunityResponse> pageCommunity(PageCommunityRequest request) throws Exception {
		var searchCriteria = CommunityMapper.INSTANCE.map(request.getSearch());
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = communityDao.page(pageCriteria, searchCriteria);
		var data = pageData.getData().stream().map(CommunityMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageCommunityResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}
}
