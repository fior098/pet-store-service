package org.example.gateway.service;

import org.example.gateway.dto.UserDTO;
import org.example.gateway.mapper.UserMapper;
import org.example.gateway.model.User;
import org.example.gateway.model.Role;
import org.example.gateway.model.enums.RoleEnum;
import org.example.gateway.repository.UserRepository;
import org.example.gateway.repository.RoleRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserDTO registerUser(UserDTO userDTO) {
        if (userRepository.existsByUsername(userDTO.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        User user = UserMapper.toEntity(userDTO);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        Set<Role> roles = user.getRoles().isEmpty() ?
                Set.of(getOrCreateRole(RoleEnum.USER)) : user.getRoles();
        user.setRoles(roles);

        User saved = userRepository.save(user);
        return UserMapper.toDTO(saved);
    }

    public Optional<UserDTO> getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(UserMapper::toDTO);
    }

    private Role getOrCreateRole(RoleEnum roleEnum) {
        return roleRepository.findByName(roleEnum)
                .orElseGet(() -> roleRepository.save(new Role(roleEnum)));
    }
}