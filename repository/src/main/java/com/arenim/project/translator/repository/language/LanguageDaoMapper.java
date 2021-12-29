package com.arenim.project.translator.repository.language;

import com.arenim.project.translator.domain.language.LanguageDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface LanguageDaoMapper {

	/*
		@alpha2
	 */
	LanguageDO get(@Param("param") Map<String, Object> param);

    List<LanguageDO> getAll();

}
