package com.cognizant.uams.config;

import com.cognizant.uams.entity.Student;
import com.cognizant.uams.entity.User;
import com.cognizant.uams.enums.Department;
import com.cognizant.uams.enums.Role;
import com.cognizant.uams.repository.StudentRepository;
import com.cognizant.uams.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(UserRepository userRepository, StudentRepository studentRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // 1. Create Default Admin
            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole(Role.ADMIN);
                admin.setFullName("System Administrator");
                admin.setFirstLogin(false); // Admins don't need the first-login prompt
                userRepository.save(admin);
            }

            // 2. Create Default Registrar
            if (userRepository.findByUsername("registrar").isEmpty()) {
                User registrar = new User();
                registrar.setUsername("registrar");
                registrar.setPassword(passwordEncoder.encode("registrar123"));
                registrar.setRole(Role.REGISTRAR);
                registrar.setFullName("University Registrar");
                registrar.setFirstLogin(false);
                userRepository.save(registrar);
            }

            // 3. Create Default Faculty (With First-Time Login flagged to TRUE)
            if (userRepository.findByUsername("faculty").isEmpty()) {
                User faculty = new User();
                faculty.setUsername("faculty");
                faculty.setPassword(passwordEncoder.encode("faculty123"));
                faculty.setRole(Role.FACULTY);
                faculty.setFullName("Dr. Alan Turing");
                faculty.setFirstLogin(true); // Triggers the mandatory password change
                userRepository.save(faculty);
            }

            // 4. Create Default Student
            if (userRepository.findByUsername("student").isEmpty()) {
                Student studentProfile = new Student();
                studentProfile.setName("Jane Doe");
                studentProfile.setEmail("jane@university.edu");
                studentProfile.setContactNumber("555-8888");
                studentProfile.setDepartment(Department.valueOf("COMPUTER_SCIENCE"));
                studentProfile.setEnrollmentYear(2026);
                studentRepository.save(studentProfile);

                User studentUser = new User();
                studentUser.setUsername("student");
                studentUser.setPassword(passwordEncoder.encode("student123"));
                studentUser.setRole(Role.STUDENT);
                studentUser.setFullName("Jane Doe");
                studentUser.setFirstLogin(false);
                studentUser.setStudent(studentProfile);
                userRepository.save(studentUser);
            }
        };
    }
}