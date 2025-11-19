package org.example.planthaven.dto.response;

import lombok.Data;
import org.example.planthaven.enums.Gender;

import java.time.LocalDate;

@Data
public class UserResponse {
    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private LocalDate dob;
    private Gender gender;
}
