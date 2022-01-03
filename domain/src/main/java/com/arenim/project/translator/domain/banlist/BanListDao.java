package com.arenim.project.translator.domain.banlist;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

public interface BanListDao {
	PagedData<BanListDO> pageBanList(PagedRequest pageCriteria, PageBanListSearchDO searchCriteria);

	void createBan(String id, String reason);

	void deleteBan(String id);
}
