package com.springboot.bank.controller;

import com.springboot.bank.dto.request.AdminRegisterDto;
import com.springboot.bank.dto.response.TokenDto;
import com.springboot.bank.model.User;
import com.springboot.bank.service.AdminService;
import com.springboot.bank.service.UserService;
import com.springboot.bank.utility.JwtUtility;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {
    private final UserService userService;
    private final AdminService adminService;
    private final JwtUtility jwtUtility;
    @PostMapping("/add/admin")
    public void addAdmin(@RequestBody AdminRegisterDto adminRegisterDto){
        adminService.register(adminRegisterDto);
    }
    @GetMapping("/login")
    public TokenDto login(Principal principal){
        String loggedInUsername = principal.getName();
        String token = jwtUtility.generateToken(loggedInUsername);
        User user =  userService.getUserDetails(loggedInUsername);
        return new TokenDto(
                token,
                jwtUtility.extractExpiration(token).toString(),
                user.getUserRole().toString(),
                user.getName()
        );
    }
}
