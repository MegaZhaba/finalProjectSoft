package com.example.demo.controller;

import com.example.demo.dto.request.ChangePasswordRequestDto;
import com.example.demo.dto.request.UpdateProfileRequestDto;
import com.example.demo.dto.respone.UserResponseDto;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public UserResponseDto me(Authentication auth) {
        User user = (User) auth.getPrincipal();
        return new UserResponseDto(
                user.getId(),
                user.getEmail(),
                user.getFullName(),
                user.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList()
        );
    }

    @PostMapping("/me/password")
    public ResponseEntity<?> changePassword(@RequestBody ChangePasswordRequestDto dto) {
        Boolean result = userService.updatePassword(dto.getOldPassword(), dto.getNewPassword(), dto.getRepeatNewPassword());
        if (result == null) return ResponseEntity.status(400).body("Old password mismatch (or not authorized)");
        if (!result) return ResponseEntity.badRequest().body("New passwords mismatch");
        return ResponseEntity.ok().build();
    }

    @PutMapping("/me")
    public ResponseEntity<?> updateMe(@RequestBody UpdateProfileRequestDto dto) {
        User updated = userService.updateProfile(dto.getFullName());
        if (updated == null) return ResponseEntity.status(401).build();
        return ResponseEntity.ok().build();
    }

}