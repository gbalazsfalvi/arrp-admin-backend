package com.arenim.project.translator.repository.bank;

import com.arenim.project.translator.domain.bank.BankDO;
import com.arenim.project.translator.domain.bank.BankDao;
import com.arenim.project.translator.domain.bank.PageBankSearchDO;
import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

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
