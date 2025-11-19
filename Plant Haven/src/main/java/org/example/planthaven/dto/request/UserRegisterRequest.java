package org.example.planthaven.dto.request;

import lombok.Data;
import org.example.planthaven.enums.Gender;

import java.time.LocalDate;

@Data
public class UserRegisterRequest {
    private String fullName;
    private String email;
    private String password;
    private String phone;
    private LocalDate dob;
    private Gender gender;
}
