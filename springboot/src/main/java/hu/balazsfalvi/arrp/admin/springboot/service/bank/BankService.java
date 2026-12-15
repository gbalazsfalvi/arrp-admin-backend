package hu.balazsfalvi.arrp.admin.springboot.service.bank;

import hu.balazsfalvi.arrp.admin.domain.bank.BankDao;
import hu.balazsfalvi.arrp.admin.springboot.api.BankApiDelegate;
import hu.balazsfalvi.arrp.admin.springboot.model.PageBankRequest;
import hu.balazsfalvi.arrp.admin.springboot.model.PageBankResponse;
import hu.balazsfalvi.arrp.admin.springboot.service.paging.PaginationCriteria;
import hu.balazsfalvi.arrp.admin.springboot.service.rc.SuccessReponse;
import org.springframework.http.ResponseEntity;

import java.util.stream.Collectors;

public class BankService implements BankApiDelegate {

	private BankDao bankDao;

	public BankService(BankDao bankDao) {
		this.bankDao = bankDao;
	}

	@Override
	public ResponseEntity<PageBankResponse> pageBank(PageBankRequest request) throws Exception {
		var searchCriteria = BankMapper.INSTANCE.map(request.getSearch());
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = bankDao.pageBanks(pageCriteria, searchCriteria);
		var data = pageData.getData().stream().map(BankMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageBankResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}
}
