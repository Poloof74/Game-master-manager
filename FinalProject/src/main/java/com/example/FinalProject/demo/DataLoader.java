package com.example.FinalProject.demo;


import com.example.FinalProject.model.Role;
import com.example.FinalProject.model.User;
import com.example.FinalProject.service.RoleService;
import com.example.FinalProject.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UserService userService;
    private final RoleService roleService;

    @Override
    public void run(String... args) throws Exception {
        roleService.save(new Role("ROLE_USER"));
        roleService.save(new Role("ROLE_ADMIN"));

        userService.saveUser(new User("Loïs", "Lolo", "1234"));
        userService.saveUser(new User("Gauthier", "TheG", "1234"));
        userService.saveUser(new User("Nicolas", "Nicoco", "1234"));
        userService.saveUser(new User("Stephan", "Gsteph", "1234"));
        userService.saveUser(new User("Paul", "Polo", "1234"));

        roleService.addRoleToUser("Lolo", "ROLE_USER");
        roleService.addRoleToUser("TheG", "ROLE_USER");
        roleService.addRoleToUser("Nicoco", "ROLE_USER");
        roleService.addRoleToUser("Gsteph", "ROLE_USER");
        roleService.addRoleToUser("Polo", "ROLE_ADMIN");
    }
}
