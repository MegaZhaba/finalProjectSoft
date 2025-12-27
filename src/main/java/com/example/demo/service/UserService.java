package com.example.demo.service;

import com.example.demo.entity.User;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

public interface UserService extends UserDetailsService {
    Boolean signUp(String email, String password, String repeatPassword, String fullName);
    Boolean updatePassword(String oldPassword, String newPassword, String repeatNewPassword);
    User updateProfile(String fullName);
    Boolean adminCreateUser(String email, String password, String repeatPassword, String fullName, List<String> roles);
}
