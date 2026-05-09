package com.oracle.patientapp.security;

import com.oracle.patientapp.security.service.UserDetailServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

/**
 * @author {ANAS DR}
 **/


@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
@AllArgsConstructor
public class SecurityConfig {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserDetailServiceImpl userDetailServiceImpl;


    @Bean
    public JdbcUserDetailsManager jdbcUserDetailsManager (DataSource dataSource){
        return new JdbcUserDetailsManager(dataSource);
    }





    //@Bean
    public InMemoryUserDetailsManager inMemoryUserDetailsManager() {
       return new InMemoryUserDetailsManager(
               User.withUsername("user").password(passwordEncoder.encode("1234")).roles("USER").build(),
               User.withUsername("anas").password(passwordEncoder.encode("5678")).roles("USER").build(),
               User.withUsername("admin").password(passwordEncoder.encode("admin")).roles("USER","ADMIN").build()
               );

    }

         //.formLogin(Customizer.withDefaults())
        //.authorizeHttpRequests(ar->ar.requestMatchers("/deletePatient/**").hasRole("ADMIN"))

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

        //.formLogin(Customizer.withDefaults())
        //.authorizeHttpRequests(ar->ar.requestMatchers("/deletePatient/**").hasRole("ADMIN"))

        return httpSecurity

                .csrf(csrf -> csrf
                        .ignoringRequestMatchers("/h2-console/**")
                )
                .headers(headers -> headers
                        .frameOptions(frame -> frame.sameOrigin())
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/")
                        .permitAll()
                )
                .rememberMe(remember -> remember
                        .key("uniqueAndSecret")
                        .userDetailsService(userDetailServiceImpl)
                )

                .authorizeHttpRequests(auth -> auth
                       // .requestMatchers("/admin/**").hasRole("ADMIN")
                       // .requestMatchers("/user/**").hasRole("USER")
                        .requestMatchers("/webjars/**","/h2-console/**").permitAll()
                        .anyRequest().authenticated()
                )

                .exceptionHandling(exception ->
                        exception.accessDeniedPage("/notAuthorized")
                )

                .userDetailsService(userDetailServiceImpl)

                .build();
    }
}
