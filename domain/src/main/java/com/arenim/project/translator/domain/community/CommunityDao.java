package com.arenim.project.translator.domain.community;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

public interface CommunityDao {

	PagedData<CommunityDO> page(PagedRequest pageCriteria, PageCommunitySearchDO searchCriteria);

	void delete(String identifier);
}
