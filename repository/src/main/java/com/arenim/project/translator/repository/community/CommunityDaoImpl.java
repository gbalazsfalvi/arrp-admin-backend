package com.arenim.project.translator.repository.community;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.community.CommunityDO;
import com.arenim.project.translator.domain.community.CommunityDao;
import com.arenim.project.translator.domain.community.PageCommunitySearchDO;

import java.util.Collections;

public class CommunityDaoImpl implements CommunityDao {

	private CommunityDaoMapper communityDaoMapper;

	public CommunityDaoImpl(CommunityDaoMapper communityDaoMapper) {
		this.communityDaoMapper = communityDaoMapper;
	}

	@Override
	public PagedData<CommunityDO> page(PagedRequest pageRequest, PageCommunitySearchDO searchParams) {
		var ids = communityDaoMapper.getIds(pageRequest, searchParams);
		if (ids.isEmpty()) {
			return new PagedData<>(Collections.emptyList(), 0L);
		}
		var caseList = communityDaoMapper.page(pageRequest, ids);
		var totalCount = communityDaoMapper.count(searchParams);
		return new PagedData<>(caseList, totalCount);
	}

	@Override
	public void delete(String identifier) {
		communityDaoMapper.delete(identifier);
	}
}
