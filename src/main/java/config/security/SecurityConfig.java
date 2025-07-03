package config.security;

import java.util.Map;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.expression.WebExpressionAuthorizationManager;
import seguridad.servicios.MyAuthenticationFailureHandler;
import seguridad.servicios.MyAuthenticationProvider;
import seguridad.servicios.MyAuthenticationSuccessHandler;
import seguridad.servicios.MyUserDetailsService;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfig {

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .authorizeHttpRequests(auth -> auth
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
            .requestMatchers("/sisgecosoa/**")
            .access(new WebExpressionAuthorizationManager(
                "hasRole('ROLE_ANONYMOUS') and hasIpAddress('127.0.0.1')"))
            .anyRequest().authenticated()
        )
        .formLogin(form -> form
            .loginPage("/redirectSession.htm")
            .successHandler(authenticationSuccessHandler())
            .failureHandler(authenticationFailureHandler())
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
    return http.build();
  }

  @Bean
  public UserDetailsService userDetailsService() {
    return new MyUserDetailsService();
  }

  @Bean
  public MyAuthenticationProvider authenticationProvider() {
    MyAuthenticationProvider provider = new MyAuthenticationProvider();
    provider.setUserDetailsService(userDetailsService());
    provider.setPasswordEncoder(passwordEncoder());
    return provider;
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  public MyAuthenticationSuccessHandler authenticationSuccessHandler() {
    return new MyAuthenticationSuccessHandler();
  }

  @Bean
  public MyAuthenticationFailureHandler authenticationFailureHandler() {
    MyAuthenticationFailureHandler handler = new MyAuthenticationFailureHandler();
    handler.setExceptionMappings(Map.of(
        "org.springframework.security.authentication.BadCredentialsException",
        "/login.htm?badCredentials=true",
        "org.springframework.security.authentication.CredentialsExpiredException",
        "/login.htm?newpassword=true",
        "org.springframework.security.authentication.LockedException",
        "/login.htm?acclocked=true",
        "org.springframework.security.authentication.DisabledException",
        "/login.htm?accdisabled=true"
    ));
    return handler;
  }
}