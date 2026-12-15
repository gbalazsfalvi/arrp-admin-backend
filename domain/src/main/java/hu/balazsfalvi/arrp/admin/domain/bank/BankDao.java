package hu.balazsfalvi.arrp.admin.domain.bank;

import hu.balazsfalvi.arrp.admin.domain.common.PagedData;
import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;

public interface BankDao {
	PagedData<BankDO> pageBanks(PagedRequest pageCriteria, PageBankSearchDO searchCriteria);
}
