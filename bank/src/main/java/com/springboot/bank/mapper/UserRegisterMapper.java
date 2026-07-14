package com.springboot.bank.mapper;

import com.springboot.bank.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserRegisterMapper {
    public static User mapDtoToEntity(String username, String password, String email, String phoneNumber, String address) {
        User user = new User();
        user.setUserName(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setPhoneNumber(phoneNumber);
        return user;
    }
}
