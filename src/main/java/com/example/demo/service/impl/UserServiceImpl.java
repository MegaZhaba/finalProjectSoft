package com.example.demo.service.impl;

import com.example.demo.entity.Permission;
import com.example.demo.entity.User;
import com.example.demo.repository.PermissionRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PermissionRepository permissionRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(username);
        if (user == null) throw new UsernameNotFoundException("User Not Found: " + username);
        if (user.isBlocked()) throw new UsernameNotFoundException("User is blocked");
        return user;
    }

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth instanceof AnonymousAuthenticationToken) return null;
        return (User) auth.getPrincipal();
    }

    @Override
    public Boolean signUp(String email, String password, String repeatPassword, String fullName) {
        User existing = userRepository.findByEmail(email);
        if (existing != null) return null; // email occupied

        if (!password.equals(repeatPassword)) return false;

        Permission roleUser = permissionRepository.findByName("ROLE_USER");
        if (roleUser == null) {
            // чтобы не было NPE, если в БД ещё нет ROLE_USER
            throw new IllegalStateException("Permission ROLE_USER not found in DB");
        }

        List<Permission> permissions = new ArrayList<>();
        permissions.add(roleUser);

        User newUser = new User();
        newUser.setEmail(email);
        newUser.setPassword(passwordEncoder.encode(password));
        newUser.setFullName(fullName);
        newUser.setPermissions(permissions);

        userRepository.save(newUser);
        return true;
    }

    @Override
    public Boolean updatePassword(String oldPassword, String newPassword, String repeatNewPassword) {
        User currentUser = getCurrentUser();
        if (currentUser == null) return null; // not authenticated

        if (!passwordEncoder.matches(oldPassword, currentUser.getPassword())) return null;

        if (!newPassword.equals(repeatNewPassword)) return false;

        currentUser.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(currentUser);
        return true;
    }

    @Override
    public User updateProfile(String fullName) {
        User current = getCurrentUser();
        if (current == null) return null;
        current.setFullName(fullName);
        return userRepository.save(current);
    }

    @Override
    public Boolean adminCreateUser(String email, String password, String repeatPassword, String fullName, List<String> roles) {
        User existing = userRepository.findByEmail(email);
        if (existing != null) return null; // email занят

        if (!password.equals(repeatPassword)) return false;

        List<Permission> permissions;

        // если роли не передали — ставим ROLE_USER
        if (roles == null || roles.isEmpty()) {
            Permission roleUser = permissionRepository.findByName("ROLE_USER");
            if (roleUser == null) {
                throw new IllegalStateException("Permission ROLE_USER not found in DB");
            }
            permissions = List.of(roleUser);
        } else {
            permissions = roles.stream()
                    .map(String::trim)
                    .map(permissionRepository::findByName)
                    .toList();

            // если хотя бы одна роль не найдена в БД
            if (permissions.contains(null)) {
                return null; // можно трактовать как "unknown role"
            }
        }

        User newUser = new User();
        newUser.setEmail(email);
        newUser.setPassword(passwordEncoder.encode(password));
        newUser.setFullName(fullName);
        newUser.setBlocked(false);
        newUser.setPermissions(permissions);

        userRepository.save(newUser);
        return true;
    }

}
