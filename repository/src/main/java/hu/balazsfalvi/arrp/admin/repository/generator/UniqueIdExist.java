package hu.balazsfalvi.arrp.admin.repository.generator;

import org.apache.ibatis.annotations.Param;

public interface UniqueIdExist {
	Boolean existById(@Param("id") Long id);
}
