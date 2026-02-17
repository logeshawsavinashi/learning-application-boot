package com.example.userservice.init;

import com.example.userservice.model.Role;
import com.example.userservice.model.RoleType;
import com.example.userservice.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public void run(String... args) throws Exception {
        // Initialize roles
        if (roleRepository.count() == 0) {
            Role contentCreatorRole = new Role();
            contentCreatorRole.setName(RoleType.ROLE_CONTENT_CREATOR);
            contentCreatorRole.setDescription("Content Authors/Creators who create courses");
            roleRepository.save(contentCreatorRole);

            Role userRole = new Role();
            userRole.setName(RoleType.ROLE_USER);
            userRole.setDescription("General users who can browse and purchase courses");
            roleRepository.save(userRole);

            Role learnerRole = new Role();
            learnerRole.setName(RoleType.ROLE_LEARNER);
            learnerRole.setDescription("Users who have purchased courses");
            roleRepository.save(learnerRole);

            Role adminRole = new Role();
            adminRole.setName(RoleType.ROLE_ADMIN);
            adminRole.setDescription("Site administrators");
            roleRepository.save(adminRole);

            System.out.println("Roles initialized successfully");
        }
    }
}
