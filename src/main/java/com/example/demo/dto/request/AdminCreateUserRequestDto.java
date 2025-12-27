package com.example.demo.dto.request;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class AdminCreateUserRequestDto {
    private String email;
    private String password;
    private String repeatPassword;
    private String fullName;
    private List<String> roles;
}

