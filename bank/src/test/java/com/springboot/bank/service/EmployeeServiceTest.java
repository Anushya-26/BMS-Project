package com.springboot.bank.service;

import com.springboot.bank.dto.request.EmployeeRegisterDto;
import com.springboot.bank.dto.response.EmployeeResponseDto;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.EmployeeResponseMapper;
import com.springboot.bank.model.Admin;
import com.springboot.bank.model.Branch;
import com.springboot.bank.model.Employee;
import com.springboot.bank.model.User;
import com.springboot.bank.repository.AdminRepository;
import com.springboot.bank.repository.BranchRepository;
import com.springboot.bank.repository.EmployeeRepository;
import com.springboot.bank.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @InjectMocks
    private EmployeeService employeeService;

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private AdminRepository adminRepository;

    @Mock
    private BranchRepository branchRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    private Employee employee1;
    private Employee employee2;
    private Employee employee3;

    private User user1;
    private User user2;
    private User user3;

    private Admin admin1;
    private Branch branch1;
    private Branch branch2;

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
        user1.setActive(true);

        user2 = new User();
        user2.setId(2L);
        user2.setName("Bob");
        user2.setUsername("bob123");
        user2.setPassword("password456");
        user2.setEmail("bob@gmail.com");
        user2.setPhoneNumber("9876543211");
        user2.setAddress("Kochi");
        user2.setActive(true);

        user3 = new User();
        user3.setId(3L);
        user3.setName("Alice");
        user3.setUsername("alice123");
        user3.setPassword("password789");
        user3.setEmail("alice@gmail.com");
        user3.setPhoneNumber("9876543212");
        user3.setAddress("Kollam");
        user3.setActive(true);

        admin1 = new Admin();
        admin1.setId(1L);

        branch1 = new Branch();
        branch1.setId(1L);
        branch1.setName("Main Branch");
        branch1.setLocation("Trivandrum");
        branch1.setIfsc("SBIN0001234");
        branch1.setContact("9876543000");
        branch1.setActive(true);

        branch2 = new Branch();
        branch2.setId(2L);
        branch2.setName("Kochi Branch");
        branch2.setLocation("Kochi");
        branch2.setIfsc("SBIN0005678");
        branch2.setContact("9876543001");
        branch2.setActive(true);

        employee1 = new Employee();
        employee1.setId(1L);
        employee1.setUser(user1);
        employee1.setAdmin(admin1);
        employee1.setBranch(branch1);
        employee1.setDepartment("Loans");
        employee1.setDesignation("Loan Officer");
        employee1.setSalary(40000.0);

        employee2 = new Employee();
        employee2.setId(2L);
        employee2.setUser(user2);
        employee2.setAdmin(admin1);
        employee2.setBranch(branch1);
        employee2.setDepartment("Accounts");
        employee2.setDesignation("Account Officer");
        employee2.setSalary(45000.0);

        employee3 = new Employee();
        employee3.setId(3L);
        employee3.setUser(user3);
        employee3.setAdmin(admin1);
        employee3.setBranch(branch2);
        employee3.setDepartment("Loans");
        employee3.setDesignation("Senior Loan Officer");
        employee3.setSalary(55000.0);
    }

    @Test
    public void registerTest() {

        EmployeeRegisterDto employeeRegisterDto =
                new EmployeeRegisterDto(
                        "John",
                        "john123",
                        "password123",
                        "john@gmail.com",
                        "9876543210",
                        "Trivandrum",
                        "Loans",
                        "Loan Officer",
                        40000.0
                );

        when(adminRepository.findById(1L))
                .thenReturn(Optional.of(admin1));

        when(branchRepository.findById(1L))
                .thenReturn(Optional.of(branch1));

        when(userRepository.existsByUsername("john123"))
                .thenReturn(false);

        when(passwordEncoder.encode("password123"))
                .thenReturn("encodedPassword");

        when(userRepository.save(any(User.class)))
                .thenReturn(user1);

        employeeService.register(
                employeeRegisterDto,
                1L,
                1L
        );

        verify(
                adminRepository,
                times(1)
        ).findById(1L);

        verify(
                branchRepository,
                times(1)
        ).findById(1L);

        verify(
                userRepository,
                times(1)
        ).existsByUsername("john123");

        verify(
                passwordEncoder,
                times(1)
        ).encode("password123");

        verify(
                userRepository,
                times(1)
        ).save(any(User.class));

        verify(
                employeeRepository,
                times(1)
        ).save(any(Employee.class));
    }

    @Test
    public void getAllTest() {

        int page = 0;
        int size = 2;

        Pageable pageable1 =
                PageRequest.of(page, size);

        when(employeeRepository.findAllByUserIsActiveTrue(pageable1))
                .thenReturn(List.of(employee1, employee2));

        size = 3;

        Pageable pageable2 =
                PageRequest.of(page, size);

        when(employeeRepository.findAllByUserIsActiveTrue(pageable2))
                .thenReturn(
                        List.of(
                                employee1,
                                employee2,
                                employee3
                        )
                );

        Assertions.assertEquals(
                2,
                employeeService.getAll(0, 2).size()
        );

        Assertions.assertEquals(
                3,
                employeeService.getAll(0, 3).size()
        );

        verify(
                employeeRepository,
                times(1)
        ).findAllByUserIsActiveTrue(pageable1);

        verify(
                employeeRepository,
                times(1)
        ).findAllByUserIsActiveTrue(pageable2);
    }

    @Test
    public void getByIdTestPresent() {

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee1));

        EmployeeResponseDto employeeResponseDto =
                EmployeeResponseMapper.mapEntityToDto(employee1);

        Assertions.assertEquals(
                employeeResponseDto,
                employeeService.getById(1L)
        );

        verify(
                employeeRepository,
                times(1)
        ).findById(1L);
    }

    @Test
    public void getByIdTestNotPresent() {

        when(employeeRepository.findById(10L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Employee id is invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> employeeService.getById(10L)
                ).getMessage()
        );

        verify(
                employeeRepository,
                times(1)
        ).findById(10L);
    }

    @Test
    public void deleteTest() {

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee1));

        employeeService.delete(1L);

        Assertions.assertFalse(
                employee1.getUser().isActive()
        );

        verify(
                employeeRepository,
                times(1)
        ).findById(1L);

        verify(
                employeeRepository,
                times(1)
        ).save(employee1);
    }

    @Test
    public void deleteTestNotFound() {

        when(employeeRepository.findById(10L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Employee id is invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> employeeService.delete(10L)
                ).getMessage()
        );

        verify(
                employeeRepository,
                times(1)
        ).findById(10L);

        verify(
                employeeRepository,
                never()
        ).save(any(Employee.class));
    }
}