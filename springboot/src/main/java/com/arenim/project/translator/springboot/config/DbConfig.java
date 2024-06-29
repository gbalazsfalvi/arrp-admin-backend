package com.arenim.project.translator.springboot.config;

import com.arenim.project.translator.repository.admin.AdminDaoMapper;
import com.arenim.project.translator.repository.auth.AdminSessionDaoMapper;
import com.arenim.project.translator.repository.bank.BankDaoMapper;
import com.arenim.project.translator.repository.banlist.BanListDaoMapper;
import com.arenim.project.translator.repository.cars.CarDaoMapper;
import com.arenim.project.translator.repository.carshop.CarShopDaoMapper;
import com.arenim.project.translator.repository.community.CommunityDaoMapper;
import com.arenim.project.translator.repository.duty.DutyDaoMapper;
import com.arenim.project.translator.repository.inventory.InventoryDaoMapper;
import com.arenim.project.translator.repository.jobgrades.JobGradesDaoMapper;
import com.arenim.project.translator.repository.jobs.JobDaoMapper;
import com.arenim.project.translator.repository.user.UserDaoMapper;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.ClassPathResource;

import javax.sql.DataSource;

@Configuration
public class DbConfig {
	@Primary
	@Bean(name = "translatorDataSourceProperties")
	@ConfigurationProperties(prefix = "spring.datasource")
	public DataSourceProperties dataSourceProperties() {
		return new DataSourceProperties();
	}

	@Primary
	@Bean(name = "translatorDataSource")
	@ConfigurationProperties("spring.datasource.hikari")
	public DataSource dataSource(@Qualifier("translatorDataSourceProperties") DataSourceProperties dataSourceProperties) {
		return dataSourceProperties.initializeDataSourceBuilder().build();
	}

	@Bean(name = "translatorSqlSessionFactoryBean")
	public SqlSessionFactoryBean sqlSessionFactoryBean(@Qualifier("translatorDataSource") DataSource dataSource) {
		SqlSessionFactoryBean sqlSessionFactoryBean = new SqlSessionFactoryBean();
		sqlSessionFactoryBean.setDataSource(dataSource);
		sqlSessionFactoryBean.setConfigLocation(
			new ClassPathResource("com/arenim/project/translator/repository/config.xml")
		);
		return sqlSessionFactoryBean;
	}

	@Primary
	@Bean(name = "translatorSqlSessionTemplate")
	public SqlSessionTemplate sqlSessionTemplate(@Qualifier("translatorSqlSessionFactoryBean") SqlSessionFactory sqlSessionFactory) {
		return new SqlSessionTemplate(sqlSessionFactory);
	}


	@Bean
	public AdminDaoMapper adminDaoMapper(@Qualifier("translatorSqlSessionTemplate") SqlSessionTemplate sqlSessionTemplate) {
		return sqlSessionTemplate.getMapper(AdminDaoMapper.class);
	}

	@Bean
	public AdminSessionDaoMapper adminSessionDaoMapper(@Qualifier("translatorSqlSessionTemplate") SqlSessionTemplate sqlSessionTemplate) {
		return sqlSessionTemplate.getMapper(AdminSessionDaoMapper.class);
	}

	@Bean
	public UserDaoMapper userDaoMapper(@Qualifier("translatorSqlSessionTemplate") SqlSessionTemplate sqlSessionTemplate) {
		return sqlSessionTemplate.getMapper(UserDaoMapper.class);
	}

	@Bean
	public BanListDaoMapper banListDaoMapper(@Qualifier("translatorSqlSessionTemplate") SqlSessionTemplate sqlSessionTemplate) {
		return sqlSessionTemplate.getMapper(BanListDaoMapper.class);
	}

	@Bean
	public JobDaoMapper jobDaoMapper(@Qualifier("translatorSqlSessionTemplate") SqlSessionTemplate sqlSessionTemplate) {
		return sqlSessionTemplate.getMapper(JobDaoMapper.class);
	}

	@Bean
	public JobGradesDaoMapper jobGradesDaoMapper(@Qualifier("translatorSqlSessionTemplate") SqlSessionTemplate sqlSessionTemplate) {
		return sqlSessionTemplate.getMapper(JobGradesDaoMapper.class);
	}

	@Bean
	public CarDaoMapper carDaoMapper(@Qualifier("translatorSqlSessionTemplate") SqlSessionTemplate sqlSessionTemplate) {
		return sqlSessionTemplate.getMapper(CarDaoMapper.class);
	}

	@Bean
	public BankDaoMapper bankDaoMapper(@Qualifier("translatorSqlSessionTemplate") SqlSessionTemplate sqlSessionTemplate) {
		return sqlSessionTemplate.getMapper(BankDaoMapper.class);
	}

	@Bean
	public InventoryDaoMapper inventoryDaoMapper(@Qualifier("translatorSqlSessionTemplate") SqlSessionTemplate sqlSessionTemplate) {
		return sqlSessionTemplate.getMapper(InventoryDaoMapper.class);
	}

	@Bean
	public DutyDaoMapper dutyDaoMapper(@Qualifier("translatorSqlSessionTemplate") SqlSessionTemplate sqlSessionTemplate) {
		return sqlSessionTemplate.getMapper(DutyDaoMapper.class);
	}

	@Bean
	public CarShopDaoMapper carShopDaoMapper(@Qualifier("translatorSqlSessionTemplate") SqlSessionTemplate sqlSessionTemplate) {
		return sqlSessionTemplate.getMapper(CarShopDaoMapper.class);
	}

	@Bean
	public CommunityDaoMapper communityDaoMapper(@Qualifier("translatorSqlSessionTemplate") SqlSessionTemplate sqlSessionTemplate) {
		return sqlSessionTemplate.getMapper(CommunityDaoMapper.class);
	}
}
