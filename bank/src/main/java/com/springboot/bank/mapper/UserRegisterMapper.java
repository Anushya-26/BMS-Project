package com.springboot.bank.mapper;

import com.springboot.bank.enums.UserRole;
import com.springboot.bank.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserRegisterMapper {
    public static User mapDtoToEntity(String name, String username, String password, String email, String phoneNumber, String address, UserRole userRole) {
        User user = new User();
        user.setName(name);
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setPhoneNumber(phoneNumber);
        user.setAddress(address);
        user.setUserRole(userRole);
        return user;
    }
}
