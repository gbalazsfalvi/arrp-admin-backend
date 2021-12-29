package com.arenim.project.translator.springboot.config;

import com.arenim.project.translator.domain.admin.AdminDao;
import com.arenim.project.translator.domain.admin.AdminSecurityManager;
import com.arenim.project.translator.domain.adminsession.AdminSessionDao;
import com.arenim.project.translator.domain.adminsession.ValidateOtpToken;
import com.arenim.project.translator.repository.auth.AdminSessionDaoMapper;
import com.arenim.project.translator.springboot.security.AuthenticationFilter;
import com.arenim.project.translator.springboot.security.authenticationprovider.HotpAuthenticationProvider;
import com.arenim.project.translator.springboot.security.authenticationprovider.PasswordAuthenticationProvider;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig extends WebSecurityConfigurerAdapter {

	private AuthenticationEntryPoint authenticationEntryPoint;
	private AuthenticationFilter authenticationFilter;
	private PasswordAuthenticationProvider passwordAuthenticationProvider;
	private HotpAuthenticationProvider hotpAuthenticationProvider;

	public SecurityConfig(AuthenticationEntryPoint authenticationEntryPoint,
						  AdminDao adminDao,
						  AdminSessionDao adminSessionDao,
						  AdminSessionDaoMapper adminSessionDaoMapper,
						  ValidateOtpToken validateOtpToken,
						  AdminSecurityManager adminSecurityManager) {
		this.authenticationEntryPoint = authenticationEntryPoint;
		this.authenticationFilter = new AuthenticationFilter();
		this.passwordAuthenticationProvider = new PasswordAuthenticationProvider(adminDao, adminSessionDao, adminSessionDaoMapper, adminSecurityManager);
		this.hotpAuthenticationProvider = new HotpAuthenticationProvider(adminSessionDao, validateOtpToken);
	}

	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {
		auth.authenticationProvider(passwordAuthenticationProvider);
		auth.authenticationProvider(hotpAuthenticationProvider);
	}

	@Override
	protected void configure(HttpSecurity http) throws Exception {
		authenticationFilter.setAuthenticationManager(authenticationManager());
		http
			.csrf().disable()
			.sessionManagement()
			.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
			.and()
			.addFilterAfter(authenticationFilter, UsernamePasswordAuthenticationFilter.class)
			.authorizeRequests()

			.anyRequest().authenticated()
			.and()
			.exceptionHandling().authenticationEntryPoint(authenticationEntryPoint);
	}

	@Override
	public void configure(WebSecurity web) {
		web.ignoring()
			.antMatchers("/templates/**")
//			.antMatchers("/translator/service/**")
			.antMatchers("/translator/service/client-api/**")
			.antMatchers("/translator/service/activecheck/isalive")
			.antMatchers("/devops/**");
	}
}