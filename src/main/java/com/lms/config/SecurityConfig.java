package com.lms.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.web.filter.HiddenHttpMethodFilter;

import com.lms.entity.User;
import com.lms.repository.UserRepository;


@Configuration
@EnableWebSecurity
public class SecurityConfig {
	@Autowired
	private CustomUserDetailsService userDetailsService;
	@Autowired
	private LoginSuccessHandler loginSuccessHandler;
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(requests -> requests.requestMatchers("/login", "/css/**", "/js/**").permitAll()
				.requestMatchers("/admin").hasRole("ADMIN") //  Only ADMIN
				.requestMatchers("/home").hasAnyRole("USER","ADMIN") //  Only USEr
				.anyRequest().authenticated())
				.formLogin(form -> form.loginPage("/login")
						.loginProcessingUrl("/login")
						.usernameParameter("gmail") // matches your login form field
						.successHandler(loginSuccessHandler) // Custom success handler
//						.defaultSuccessUrl("/home", true) // no need when using custom success handler
						.failureUrl("/login?error=true").permitAll())
				
				.logout(logout -> logout.logoutSuccessUrl("/login?logout").deleteCookies("JSESSIONID").permitAll())
				.csrf(csrf -> csrf.disable())
				;

		return http.userDetailsService(userDetailsService).build();
	}
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	@Bean
	 CommandLineRunner initAdmin(UserRepository userRepo, PasswordEncoder encoder) {
		return args -> {
			if (userRepo.findByGmail("admin@gmail.com") == null) {
				User admin = new User();
				admin.setGmail("admin@gmail.com");
				admin.setName("admin");
				admin.setPassword(encoder.encode("admin123"));
				admin.setRole("ROLE_ADMIN");
				admin.setUserType("ADMIN");
				userRepo.save(admin);
				System.out.println("✅ Default admin created.");
				User u1 = new User();
				u1.setGmail("user@gmail.com");
				u1.setName("user");
				u1.setPassword(encoder.encode("user123"));
				u1.setRole("ROLE_USER");
				u1.setUserType("USER");
				userRepo.save(u1);
				System.out.println("✅ Default user created.");
			}
		};
	}

}
