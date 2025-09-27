package config.security;

import java.util.Collections;
import java.util.Map;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.event.LoggerListener;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.core.GrantedAuthorityDefaults;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.session.HttpSessionEventPublisher;
import seguridad.servicios.MyAuthenticationFailureHandler;
import seguridad.servicios.MyAuthenticationProvider;
import seguridad.servicios.MyAuthenticationSuccessHandler;

@ComponentScan(basePackages = {
        "alertas",
        "analisisconsumos",
        "calidad",
        "cas",
        "catastro",
        "cobranza",
        "com",
        "comercial",
        "config",
        "contabilidad",
        "controlador",
        "controlmedidores",
        "ecoeficiencia",
        "exceptions",
        "facturacion",
        "facturacionelectronica",
        "filtros",
        "gerencial",
        "gisteco",
        "helper",
        "helperWeb",
        "herramientasdesarrollo",
        "incidencias",
        "mac",
        "medicion",
        "micomet",
        "otass",
        "pojo",
        "recaudacion",
        "reclamos",
        "reportes",
        "resources",
        "seguridad",
        "service",
        "service.business",
        "servicio",
        "sisgeco",
        "sisgeco.seguridad.delegate",
        "tareasprogramada",
        "tesoreria",
        "to",
        "vma",
        "lemmap",
        "cortes",
        "rehabilitaciones",
        "repartorecibos",
        "consumos",
        "avalon"
})
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true, securedEnabled = true)
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable()
                .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))
                .authorizeHttpRequests(auth -> auth

                                .anyRequest().permitAll()
			
				/*
			.requestMatchers("/seguridad/**").hasRole("ADMUSU")
			.requestMatchers("/seguridadComercial/**").hasRole("SISGECO")
			.requestMatchers("/reportes/**").hasRole("SISGECO")
			.requestMatchers("/login.htm").permitAll()
			.requestMatchers("/cambiarContrasena.htm").hasAnyRole("SISGECO", "ANONYMOUS")
			.requestMatchers("/libre/**").hasAnyRole("ANONYMOUS")
			.requestMatchers("/cambiarContrasena_.htm").hasAnyRole("ANONYMOUS")
			.requestMatchers("/flujo/**").hasRole("SISGECO")
			.requestMatchers("/sistemaComercial.htm").hasRole("SISGECO")
			.requestMatchers("/redirectSession.htm").hasAnyRole("ANONYMOUS")
			.requestMatchers("/cometajax").hasAnyRole("ANONYMOUS")
			.requestMatchers("/sisgecosoa/**").access(new WebExpressionAuthorizationManager(
				"hasRole('ROLE_ANONYMOUS') and hasIpAddress('127.0.0.1')")
			).anyRequest()
			.authenticated()
			*/
                )
                .formLogin(form -> form
                        .loginPage("/redirectSession.htm")
                        .loginProcessingUrl("/login-submit-sisgeco")
                        .defaultSuccessUrl("/sistemaComercial.htm", true)
                        .successHandler(authenticationSuccessHandler())
                        .failureHandler(authenticationFailureHandler())
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/salirsistema.htm")
                        .logoutSuccessUrl("/login.htm")
                )
                .exceptionHandling(ex -> ex
                        .accessDeniedPage("/error.htm?sinacceso=true")
                )
                .sessionManagement(session -> session
                        .maximumSessions(1)
                        .expiredUrl("/login.htm")
                );

        return http.getOrBuild();
    }

    @Bean
    public GrantedAuthorityDefaults grantedAuthorityDefaults() {
        return new GrantedAuthorityDefaults(""); // No role prefix
    }

    @Bean
    public AuthenticationManager authenticationManager(MyAuthenticationProvider authenticationProvider) {
        return new ProviderManager(Collections.singletonList(authenticationProvider));
    }

    @Bean
    public Md5PasswordEncoder md5PasswordEncoder() {
        return new Md5PasswordEncoder();
    }
	
	/*
	@Bean
	public PasswordEncoder passwordEncoder() {
	return new BCryptPasswordEncoder();
	}*/

    @Bean
    public MyAuthenticationSuccessHandler authenticationSuccessHandler() {
        return new MyAuthenticationSuccessHandler();
    }

    @Bean
    public MyAuthenticationFailureHandler authenticationFailureHandler() {
        MyAuthenticationFailureHandler handler = new MyAuthenticationFailureHandler();
        handler.setExceptionMappings(
                Map.of(
                        "org.springframework.security.authentication.BadCredentialsException",
                        "/login.htm?badCredentials=true",
                        "org.springframework.security.authentication.CredentialsExpiredException",
                        "/login.htm?newpassword=true",
                        "org.springframework.security.authentication.LockedException",
                        "/login.htm?acclocked=true",
                        "org.springframework.security.authentication.DisabledException",
                        "/login.htm?accdisabled=true"
                )
        );
        return handler;
    }

    @Bean
    public HttpSessionEventPublisher httpSessionEventPublisher() {
        return new HttpSessionEventPublisher();
    }

    @Bean
    public LoggerListener loggerListener() {
        return new LoggerListener();
    }

    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        return web -> web.ignoring()
                .requestMatchers("/resources/**");
    }
}