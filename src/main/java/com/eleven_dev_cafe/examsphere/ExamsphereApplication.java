package com.eleven_dev_cafe.examsphere;

import com.eleven_dev_cafe.examsphere.exception.DuplicateDataException;
import com.eleven_dev_cafe.examsphere.mapper.UserMapper;
import com.eleven_dev_cafe.examsphere.model.dto.UserDTO;
import com.eleven_dev_cafe.examsphere.model.enums.Role;
import com.eleven_dev_cafe.examsphere.repository.UserRepository;
import com.eleven_dev_cafe.examsphere.util.PasswordUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Collections;

@SpringBootApplication
@RequiredArgsConstructor
public class ExamsphereApplication implements CommandLineRunner {

	private final UserRepository userRepository;

	public static void main(String[] args) {
		SpringApplication.run(ExamsphereApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("ExamSphere Application is running...");

		UserDTO userDTO = new UserDTO();
		userDTO.setUsername("superadmin");
		userDTO.setFirstName("Super");
		userDTO.setLastName("Admin");
		userDTO.setPassword("Super@123");
		userDTO.setEmail("superadmin@examsphere.com");
		userDTO.setPhone("1234567890");
		userDTO.setRoles(Collections.singletonList(Role.SUPER_ADMIN));

		try{
			if (userRepository.findByUsername(userDTO.getUsername()).isPresent()) {
				throw new DuplicateDataException(userDTO.getUsername() + " already exists");
			}
			userRepository.save(UserMapper.toEntity(userDTO));
			System.out.println("Default user created: " + userDTO.getUsername());
		} catch (Exception e) {
			System.out.println("Error creating default user: " + e.getMessage());
		}
	}
}
