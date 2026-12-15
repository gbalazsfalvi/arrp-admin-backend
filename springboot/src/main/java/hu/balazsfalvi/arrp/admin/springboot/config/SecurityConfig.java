package hu.balazsfalvi.arrp.admin.springboot.config;

import hu.balazsfalvi.arrp.admin.domain.admin.AdminDao;
import hu.balazsfalvi.arrp.admin.domain.admin.AdminSecurityManager;
import hu.balazsfalvi.arrp.admin.domain.adminsession.AdminSessionDao;
import hu.balazsfalvi.arrp.admin.domain.adminsession.ValidateOtpToken;
import hu.balazsfalvi.arrp.admin.repository.auth.AdminSessionDaoMapper;
import hu.balazsfalvi.arrp.admin.springboot.security.AuthenticationFilter;
import hu.balazsfalvi.arrp.admin.springboot.security.authenticationprovider.HotpAuthenticationProvider;
import hu.balazsfalvi.arrp.admin.springboot.security.authenticationprovider.PasswordAuthenticationProvider;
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