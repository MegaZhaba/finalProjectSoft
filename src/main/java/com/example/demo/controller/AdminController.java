package com.example.demo.controller;

import com.example.demo.dto.request.AdminCreateUserRequestDto;
import com.example.demo.dto.request.UpdateRolesRequestDto;
import com.example.demo.entity.Permission;
import com.example.demo.entity.User;
import com.example.demo.repository.PermissionRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasAuthority('ROLE_ADMIN')") // можно ставить на весь контроллер
public class AdminController {

    private final UserRepository userRepository;
    private final PermissionRepository permissionRepository;
    private final UserService userService;


    @PatchMapping("/users/{id}/block")
    public ResponseEntity<?> block(@PathVariable Long id) {
        return userRepository.findById(id)
                .map(u -> {
                    u.setBlocked(true);
                    userRepository.save(u);
                    return ResponseEntity.ok().build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PatchMapping("/users/{id}/unblock")
    public ResponseEntity<?> unblock(@PathVariable Long id) {
        return userRepository.findById(id)
                .map(u -> {
                    u.setBlocked(false);
                    userRepository.save(u);
                    return ResponseEntity.ok().build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (!userRepository.existsById(id)) return ResponseEntity.notFound().build();
        userRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/users/{id}/roles")
    public ResponseEntity<?> updateRoles(@PathVariable Long id, @RequestBody UpdateRolesRequestDto dto) {


        if (dto == null || dto.getRoles() == null || dto.getRoles().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("roles[] is required. Example: {\"roles\":[\"ROLE_MANAGER\"]}");
        }


        User u = userRepository.findById(id).orElse(null);
        if (u == null) return ResponseEntity.notFound().build();

        // 3) roles exist in DB?
        List<Permission> perms = dto.getRoles().stream()
                .map(String::trim)
                .map(permissionRepository::findByName)
                .toList();

        if (perms.contains(null)) {
            return ResponseEntity.badRequest()
                    .body("Unknown role. Allowed: ROLE_USER, ROLE_MANAGER, ROLE_ADMIN");
        }

        // 4) save
        u.setPermissions(perms);
        userRepository.save(u);

        return ResponseEntity.ok().build();
    }
    @PostMapping("/users")
    public ResponseEntity<?> createUser(@RequestBody AdminCreateUserRequestDto dto) {

        Boolean result = userService.adminCreateUser(
                dto.getEmail(),
                dto.getPassword(),
                dto.getRepeatPassword(),
                dto.getFullName(),
                dto.getRoles()
        );

        if (result == null) {
            return ResponseEntity.status(409).body("Email is already occupied");
        }
        if (!result) {
            return ResponseEntity.badRequest().body("Passwords mismatch");
        }

        return ResponseEntity.status(201).build();
    }
}
