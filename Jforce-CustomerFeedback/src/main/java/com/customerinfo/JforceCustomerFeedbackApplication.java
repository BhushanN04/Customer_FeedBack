package com.customerinfo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JforceCustomerFeedbackApplication {

	public static void main(String[] args) {
		SpringApplication.run(JforceCustomerFeedbackApplication.class, args);
	}
	@org.springframework.context.annotation.Bean
	public org.springframework.boot.CommandLineRunner dataLoader(
			com.customerinfo.repository.UserRepository userRepository,
			org.springframework.security.crypto.password.PasswordEncoder passwordEncoder) {
		return args -> {
			if (userRepository.findByUsername("Jforce_admin") == null) {
				com.customerinfo.model.User admin = new com.customerinfo.model.User();
				admin.setUsername("Jforce_admin");
				admin.setPassword(passwordEncoder.encode("admin"));
				admin.setRole("ADMIN");
				admin.setEmail("jfadmin123@gmail.com");
				userRepository.save(admin);
				System.out.println("Default Admin created: username 'Jforce_admin', password 'admin'");
			}
		};
	}

}



