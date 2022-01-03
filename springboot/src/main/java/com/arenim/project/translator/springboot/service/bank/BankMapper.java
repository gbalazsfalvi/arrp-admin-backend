package com.arenim.project.translator.springboot.service.bank;

import com.arenim.project.translator.domain.bank.BankDO;
import com.arenim.project.translator.domain.bank.PageBankSearchDO;
import com.arenim.project.translator.springboot.model.BankDTO;
import com.arenim.project.translator.springboot.model.PageBankSearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BankMapper {
	BankMapper INSTANCE = Mappers.getMapper(BankMapper.class);

	PageBankSearchDO map(PageBankSearch search);

	BankDTO map(BankDO bankDO);
}
