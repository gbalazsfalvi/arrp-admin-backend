package hu.balazsfalvi.arrp.admin.repository.bank;

import hu.balazsfalvi.arrp.admin.domain.bank.BankDO;
import hu.balazsfalvi.arrp.admin.domain.bank.BankDao;
import hu.balazsfalvi.arrp.admin.domain.bank.PageBankSearchDO;
import hu.balazsfalvi.arrp.admin.domain.common.PagedData;
import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;

import java.util.List;

public class BankDaoImpl implements BankDao {

	private BankDaoMapper bankDaoMapper;

	public BankDaoImpl(BankDaoMapper bankDaoMapper) {
		this.bankDaoMapper = bankDaoMapper;
	}

	@Override
	public PagedData<BankDO> pageBanks(PagedRequest pagedRequest, PageBankSearchDO searchParams) {
		List<BankDO> list = bankDaoMapper.page(pagedRequest, searchParams);
		Long totalCount = bankDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}
}
