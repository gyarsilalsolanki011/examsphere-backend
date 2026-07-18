package com.eleven_dev_cafe.examsphere;

import com.eleven_dev_cafe.examsphere.model.dto.UserDTO;
import com.eleven_dev_cafe.examsphere.model.entity.User;
import com.eleven_dev_cafe.examsphere.model.enums.Role;
import com.eleven_dev_cafe.examsphere.repository.UserRepository;
import com.eleven_dev_cafe.examsphere.service.AuthService;
import com.eleven_dev_cafe.examsphere.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Collections;

@SpringBootApplication
@RequiredArgsConstructor
public class ExamsphereApplication implements CommandLineRunner {

	private final AuthService authService;

	public static void main(String[] args) {
		SpringApplication.run(ExamsphereApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("ExamSphere Application is running...");

		UserDTO user = new UserDTO();
		user.setUsername("admin");
		user.setFirstName("Gsl");
		user.setLastName("Admin");
		user.setPassword("admin123");
		user.setEmail("gsl@yahu.in");
		user.setPhone("1234567890");
		user.setRoles(Collections.singletonList(Role.USER));

		authService.registerUser(user);

		System.out.println("Default user created: " + user.getUsername());
	}
}
