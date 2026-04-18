package org.example.gateway.mapper;

import lombok.experimental.UtilityClass;
import org.example.gateway.dto.UserDTO;
import org.example.gateway.model.User;
import org.example.gateway.model.Role;
import org.example.gateway.model.enums.RoleEnum;
import java.util.stream.Collectors;
import java.util.HashSet;

@UtilityClass
public class UserMapper {

    public UserDTO toDTO(User user) {
        if (user == null) return null;
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setRoles(
                user.getRoles().stream()
                        .map(role -> role.getName().name())
                        .collect(Collectors.toSet())
        );
        return dto;
    }

    public User toEntity(UserDTO dto) {
        if (dto == null) return null;
        User user = new User();
        user.setId(dto.getId());
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword()); // пароль можно брать при регистрации
        if (dto.getRoles() != null) {
            user.setRoles(
                    dto.getRoles().stream()
                            .map(roleStr -> new Role(RoleEnum.valueOf(roleStr)))
                            .collect(Collectors.toSet())
            );
        } else {
            user.setRoles(new HashSet<>());
        }
        return user;
    }
}