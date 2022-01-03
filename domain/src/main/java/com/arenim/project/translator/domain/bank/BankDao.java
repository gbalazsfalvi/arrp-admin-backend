package com.arenim.project.translator.domain.bank;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

public interface BankDao {
	PagedData<BankDO> pageBanks(PagedRequest pageCriteria, PageBankSearchDO searchCriteria);
}
