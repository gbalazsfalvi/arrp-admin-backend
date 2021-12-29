package com.arenim.project.translator.springboot.config;

import com.arenim.project.translator.repository.admin.AdminDaoMapper;
import com.arenim.project.translator.repository.auth.AdminSessionDaoMapper;
import com.arenim.project.translator.repository.language.LanguageDaoMapper;
import com.arenim.project.translator.repository.project.ProjectDaoMapper;
import com.arenim.project.translator.repository.project.ProjectDetailsKeyDaoMapper;
import com.arenim.project.translator.repository.project.ProjectDetailsValueDaoMapper;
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
	public ProjectDaoMapper projectDaoMapper(@Qualifier("translatorSqlSessionTemplate") SqlSessionTemplate sqlSessionTemplate) {
		return sqlSessionTemplate.getMapper(ProjectDaoMapper.class);
	}

	@Bean
	public ProjectDetailsKeyDaoMapper projectDetailsDaoMapper(@Qualifier("translatorSqlSessionTemplate") SqlSessionTemplate sqlSessionTemplate) {
		return sqlSessionTemplate.getMapper(ProjectDetailsKeyDaoMapper.class);
	}

	@Bean
	public ProjectDetailsValueDaoMapper projectDetailsValueDaoMapper(@Qualifier("translatorSqlSessionTemplate") SqlSessionTemplate sqlSessionTemplate) {
		return sqlSessionTemplate.getMapper(ProjectDetailsValueDaoMapper.class);
	}

	@Bean
	public LanguageDaoMapper languageDaoMapper(@Qualifier("translatorSqlSessionTemplate") SqlSessionTemplate sqlSessionTemplate) {
		return sqlSessionTemplate.getMapper(LanguageDaoMapper.class);
	}
	@Bean
	public AdminDaoMapper adminDaoMapper(@Qualifier("translatorSqlSessionTemplate") SqlSessionTemplate sqlSessionTemplate) {
		return sqlSessionTemplate.getMapper(AdminDaoMapper.class);
	}

	@Bean
	public AdminSessionDaoMapper adminSessionDaoMapper(@Qualifier("translatorSqlSessionTemplate") SqlSessionTemplate sqlSessionTemplate) {
		return sqlSessionTemplate.getMapper(AdminSessionDaoMapper.class);
	}


}
