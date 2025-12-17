package com.back.test.dto;

import com.back.test.modal.User;

import lombok.Data;

@Data
public class UserDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String pseudo;
    private String email;

    public User toEntity(UserDto userDto) {
        User user = new User();
        user.setId(id);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setPseudo(pseudo);
        user.setUsername(email);
        return user;
    }

     public UserDto toDto(User user) {
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setFirstName(user.getFirstName());
        userDto.setLastName(user.getLastName());
        userDto.setPseudo(user.getPseudo());
        userDto.setEmail(user.getUsername());
        return userDto;
    }
}
