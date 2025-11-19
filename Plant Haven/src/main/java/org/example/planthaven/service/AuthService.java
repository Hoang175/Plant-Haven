package org.example.planthaven.service;

import lombok.RequiredArgsConstructor;
import org.example.planthaven.dto.request.UserRegisterRequest;
import org.example.planthaven.dto.response.UserResponse;
import org.example.planthaven.entity.Role;
import org.example.planthaven.entity.User;
import org.example.planthaven.enums.Gender;
import org.example.planthaven.enums.UserStatus;
import org.example.planthaven.repository.RoleRepository;
import org.example.planthaven.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponse register(UserRegisterRequest req) {

        if (userRepository.existsByEmail(req.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Role role = roleRepository.findByName("CUSTOMER")
                .orElseThrow(() -> new RuntimeException("Role CUSTOMER not found"));

        User user = User.builder()
                .fullName(req.getFullName())
                .email(req.getEmail())
                .passwordHash(passwordEncoder.encode(req.getPassword()))
                .phone(req.getPhone())
                .dob(req.getDob())
                .gender(req.getGender() != null ? req.getGender() : Gender.MALE)
                .status(UserStatus.ACTIVE)
                .roles(Set.of(role))
                .build();

        userRepository.save(user);

        UserResponse res = new UserResponse();
        res.setId(user.getId());
        res.setFullName(user.getFullName());
        res.setEmail(user.getEmail());
        res.setPhone(user.getPhone());
        res.setDob(user.getDob()); // filde thiếu
        res.setGender(user.getGender()); // đây dúng không

        return res;
    }
}
