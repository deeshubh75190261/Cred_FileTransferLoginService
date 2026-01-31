package com.credentek.fantailpm.config;

import java.util.Arrays;

import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@EnableWebSecurity
public class DefaultWebSecurityConfig extends WebSecurityConfigurerAdapter  {
	
	
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
                .cors().and()
                .csrf().disable()
                .authorizeRequests()
                .antMatchers("/rest/*").authenticated().and()
                .httpBasic().and()
                .headers().frameOptions().disable()
                //Rememberme configuration
                .and()
                .rememberMe()
                .rememberMeCookieDomain("domain")
                .tokenValiditySeconds(900)
                .useSecureCookie(true)
                //login configuration
                /*.and()
                .formLogin().defaultSuccessUrl("/login/index")
                .loginPage("/login")
                .failureUrl("/login")*/
                //logout configuration
                .and()
                .logout().deleteCookies("dummy")
                .logoutSuccessUrl("/login")
                //sessionManagement
                .and()
                .sessionManagement().invalidSessionUrl("/")
                .maximumSessions(1).maxSessionsPreventsLogin(false);
    }
	
	  @Bean
	    CorsConfigurationSource corsConfigurationSource() {
	        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
	        CorsConfiguration corsConfiguration = new CorsConfiguration();
	        corsConfiguration.setAllowedOrigins(Arrays.asList("*"));
	        corsConfiguration.setAllowCredentials(false);
	        corsConfiguration.setAllowedMethods(Arrays.asList("*"));
	        /*corsConfiguration.setAllowedMethods(Arrays.asList(HttpMethod.GET.name(), HttpMethod.HEAD.name(),
	                                                          HttpMethod.POST.name(), HttpMethod.DELETE.name(), HttpMethod.PUT.name()));*/
	       // corsConfiguration.setAllowedMethods(Arrays.asList(HttpMethod.GET.name(), HttpMethod.POST.name()));
	        corsConfiguration.applyPermitDefaultValues();
	        source.registerCorsConfiguration("/**", corsConfiguration);
	        return source;
	    }

}
