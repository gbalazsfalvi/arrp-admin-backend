package hu.balazsfalvi.arrp.admin.repository.user;

import hu.balazsfalvi.arrp.admin.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.admin.domain.user.ModifyUserDO;
import hu.balazsfalvi.arrp.admin.domain.user.MoneyCountDO;
import hu.balazsfalvi.arrp.admin.domain.user.PageUserSearchDO;
import hu.balazsfalvi.arrp.admin.domain.user.UserDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserDaoMapper {
	List<UserDO> page(@Param("page") PagedRequest page, @Param("param") PageUserSearchDO searchParams);

	Long count(@Param("param") PageUserSearchDO searchParams);

	void modify(@Param("user") ModifyUserDO mappedRequest);

	void delete(String id);

	Long getCount();

    void setMoney(@Param("identifier") String identifier);

    List<MoneyCountDO> getMoneyStats(@Param("count")Long count);

	List<MoneyCountDO> getBankStats(@Param("count") Long count);

	Long getTotalBank();

	Long getTotalMoney();

	Long getTotalCars();

	Long getTotalFemale();

	Long getTotalMale();

	Long getTotalUnknown();

	Long getTotalUsers();

	Long getTotalJobs();

	Long getTotalHouses();

	Long getTotalStored();

	Long getTotalUnique();

	Long getTotalUnemployed();

	List<MoneyCountDO> getOnlineStats(@Param("count") Long count);

	List<MoneyCountDO> getUserStats(@Param("count") Long count);
}
