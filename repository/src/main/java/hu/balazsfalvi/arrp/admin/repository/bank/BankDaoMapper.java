package hu.balazsfalvi.arrp.admin.repository.bank;

import hu.balazsfalvi.arrp.admin.domain.bank.BankDO;
import hu.balazsfalvi.arrp.admin.domain.bank.PageBankSearchDO;
import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BankDaoMapper {
    List<BankDO> page(@Param("page") PagedRequest pagedRequest,@Param("param")  PageBankSearchDO searchParams);

	Long count(@Param("param") PageBankSearchDO searchParams);
}
