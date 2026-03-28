package hos.demo.auth;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{

        http 
           .cors(cors -> {})
           .csrf(csrf ->csrf.disable())
           .formLogin(form -> form.disable())
            .httpBasic(basic -> basic.disable())
           .addFilterBefore(new JwtFilter() , UsernamePasswordAuthenticationFilter.class)

           .authorizeHttpRequests(auth ->auth 
                 .requestMatchers(
                    "/swagger-ui/**",
                    "/v3/api-docs/**",
                    "/swagger-resources/**",
                    "/swagger-ui.html"
                ).permitAll()
                
                .requestMatchers("/login").permitAll()
                .requestMatchers("/register").permitAll()
                .requestMatchers("/patient/**").hasAuthority("PATIENT")
                .requestMatchers("/head-doctor/**").hasAuthority("HEAD_DOCTOR")
                .requestMatchers("/doctor/**").hasAuthority("DOCTOR")
                .requestMatchers("/admin/**").hasAuthority("ADMIN")
                .anyRequest().authenticated()
           );


           return http.build();
    }
    
}
