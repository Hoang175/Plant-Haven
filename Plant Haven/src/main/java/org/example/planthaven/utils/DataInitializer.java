//package org.example.planthaven.utils;
//
//import lombok.RequiredArgsConstructor;
//import org.example.planthaven.entity.Role;
//import org.example.planthaven.repository.RoleRepository;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//@Component
//@RequiredArgsConstructor
//public class DataInitializer implements CommandLineRunner {
//
//    private final RoleRepository roleRepository;
//
//    @Override
//    public void run(String... args) {
//        createRole("CUSTOMER");
//        createRole("CONTENT_CREATOR");
//        createRole("WAREHOUSE_MANAGER");
//        createRole("SHIPPER");
//        createRole("ADMIN");
//    }
//
//    private void createRole(String name) {
//        if (!roleRepository.existsByName(name)) {
//            roleRepository.save(Role.builder().name(name).build());
//        }
//    }
//}
//
