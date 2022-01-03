package com.arenim.project.translator.repository.bank;

import com.arenim.project.translator.domain.bank.BankDO;
import com.arenim.project.translator.domain.bank.PageBankSearchDO;
import com.arenim.project.translator.domain.common.PagedRequest;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BankDaoMapper {
    List<BankDO> page(@Param("page") PagedRequest pagedRequest,@Param("param")  PageBankSearchDO searchParams);

	Long count(@Param("param") PageBankSearchDO searchParams);
}
