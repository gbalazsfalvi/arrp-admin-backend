package hu.balazsfalvi.arrp.admin.domain.community;

import hu.balazsfalvi.arrp.admin.domain.common.PagedData;
import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;

public interface CommunityDao {

	PagedData<CommunityDO> page(PagedRequest pageCriteria, PageCommunitySearchDO searchCriteria);

	void delete(String identifier);

	void create(String identifier, Long amount, String description, String adminnev);

	Boolean checkLicenseValidOrNot(String identifier);
}
