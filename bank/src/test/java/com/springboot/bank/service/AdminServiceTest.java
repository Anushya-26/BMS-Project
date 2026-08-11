package com.springboot.bank.service;

import com.springboot.bank.dto.request.AdminRegisterDto;
import com.springboot.bank.dto.response.AdminResponseDto;
import com.springboot.bank.enums.AdminRole;
import com.springboot.bank.enums.UserRole;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.AdminResponseMapper;
import com.springboot.bank.model.Admin;
import com.springboot.bank.model.User;
import com.springboot.bank.repository.AdminRepository;
import com.springboot.bank.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AdminServiceTest {

    @InjectMocks
    private AdminService adminService;

    @Mock
    private AdminRepository adminRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    private Admin admin1;
    private Admin admin2;

    private User user1;
    private User user2;

    @BeforeEach
    public void init() {

        user1 = new User();
        user1.setId(1L);
        user1.setName("John");
        user1.setUsername("john123");
        user1.setPassword("password123");
        user1.setEmail("john@gmail.com");
        user1.setPhoneNumber("9876543210");
        user1.setAddress("Trivandrum");
        user1.setUserRole(UserRole.ADMIN);
        user1.setActive(true);

        user2 = new User();
        user2.setId(2L);
        user2.setName("Bob");
        user2.setUsername("bob123");
        user2.setPassword("password456");
        user2.setEmail("bob@gmail.com");
        user2.setPhoneNumber("9876543211");
        user2.setAddress("Kochi");
        user2.setUserRole(UserRole.ADMIN);
        user2.setActive(true);

        admin1 = new Admin();
        admin1.setId(1L);
        admin1.setUser(user1);
        admin1.setAdminRole(AdminRole.HR_ADMINISTRATOR);

        admin2 = new Admin();
        admin2.setId(2L);
        admin2.setUser(user2);
        admin2.setAdminRole(AdminRole.HR_ADMINISTRATOR);
    }

    @Test
    public void registerTest() {

        AdminRegisterDto adminRegisterDto =
                new AdminRegisterDto(
                        "John",
                        "john123",
                        "password123",
                        "john@gmail.com",
                        "9876543210",
                        "Trivandrum",
                        AdminRole.HR_ADMINISTRATOR
                );

        when(passwordEncoder.encode("password123"))
                .thenReturn("encodedPassword");

        when(userRepository.save(any(User.class)))
                .thenReturn(user1);

        adminService.register(adminRegisterDto);

        verify(passwordEncoder, times(1))
                .encode("password123");

        verify(userRepository, times(1))
                .save(any(User.class));

        verify(adminRepository, times(1))
                .save(any(Admin.class));
    }

    @Test
    public void getAllTest() {

        int page = 0;
        int size = 2;

        Pageable pageable =
                PageRequest.of(page, size);

        Page<Admin> pageAdmin =
                new PageImpl<>(List.of(admin1, admin2));

        when(adminRepository.findAll(pageable))
                .thenReturn(pageAdmin);

        Assertions.assertEquals(
                2,
                adminService.getAll(0, 2).size()
        );

        verify(adminRepository, times(1))
                .findAll(pageable);
    }

    @Test
    public void getByIdTestPresent() {

        when(adminRepository.findById(1L))
                .thenReturn(Optional.of(admin1));

        AdminResponseDto adminResponseDto =
                AdminResponseMapper.mapEntityToDto(admin1);

        Assertions.assertEquals(
                adminResponseDto,
                adminService.getById(1L)
        );

        verify(adminRepository, times(1))
                .findById(1L);
    }

    @Test
    public void getByIdTestNotPresent() {

        when(adminRepository.findById(10L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Admin id is invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> adminService.getById(10L)
                ).getMessage()
        );

        verify(adminRepository, times(1))
                .findById(10L);
    }

    @Test
    public void deleteTest() {

        when(adminRepository.findById(1L))
                .thenReturn(Optional.of(admin1));

        adminService.delete(1L);

        Assertions.assertFalse(
                admin1.getUser().isActive()
        );

        verify(adminRepository, times(1))
                .findById(1L);

        verify(adminRepository, times(1))
                .save(admin1);
    }

    @Test
    public void deleteTestNotFound() {

        when(adminRepository.findById(10L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Admin id is invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> adminService.delete(10L)
                ).getMessage()
        );

        verify(adminRepository, times(1))
                .findById(10L);

        verify(adminRepository, never())
                .save(any(Admin.class));
    }
}