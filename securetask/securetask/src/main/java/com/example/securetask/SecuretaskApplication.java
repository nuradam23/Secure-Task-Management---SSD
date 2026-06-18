package com.example.securetask;

import com.example.securetask.model.Role;
import com.example.securetask.model.User;
import com.example.securetask.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class SecuretaskApplication {

	public static void main(String[] args) {
		SpringApplication.run(SecuretaskApplication.class, args);
	}

	@Bean
	CommandLineRunner createAdmin(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			try {
				User admin;
				if (userRepository.findByUsername("admin").isEmpty()) {
					admin = User.builder()
							.username("admin")
							.email("admin@example.com")
							.password(passwordEncoder.encode("Admin@1234"))
							.role(Role.ROLE_ADMIN)
							.enabled(true)
							.build();
				} else {
					admin = userRepository.findByUsername("admin").get();
					admin.setPassword(passwordEncoder.encode("Admin@1234"));
				}
				userRepository.save(admin);
				System.out.println("✅ Admin ready!");
			} catch (Exception e) {
				System.out.println("❌ Error: " + e.getMessage());
				e.printStackTrace();
			}
		};
	}
}