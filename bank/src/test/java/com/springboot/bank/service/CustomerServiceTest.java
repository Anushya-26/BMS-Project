package com.springboot.bank.service;

import com.springboot.bank.dto.request.CustomerRegisterDto;
import com.springboot.bank.dto.request.CustomerUpdateDto;
import com.springboot.bank.dto.response.CustomerResponseDto;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.CustomerResponseMapper;
import com.springboot.bank.model.Branch;
import com.springboot.bank.model.Customer;
import com.springboot.bank.model.Employee;
import com.springboot.bank.model.User;
import com.springboot.bank.repository.BranchRepository;
import com.springboot.bank.repository.CustomerRepository;
import com.springboot.bank.repository.EmployeeRepository;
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
import com.springboot.bank.enums.KycsStatus;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceTest {
    @InjectMocks
    private CustomerService customerService;
    @Mock
    private CustomerRepository customerRepository;
    @Mock
    private BranchRepository branchRepository;
    @Mock
    private EmployeeRepository employeeRepository;
    @Mock
    private UserRepository userRepository;
    @Mock
    private PasswordEncoder passwordEncoder;

    private Customer customer1;
    private Customer customer2;
    private Customer customer3;

    private User user1;
    private User user2;
    private User user3;

    @BeforeEach
    public void init() {
        user1 = new User();
        user1.setName("John Doe");
        user1.setEmail("john@gmail.com");
        user1.setPhoneNumber("9876543210");
        user1.setAddress("Kochi");
        user1.setActive(true);

        customer1 = new Customer();
        customer1.setId(1L);
        customer1.setUser(user1);
        customer1.setOccupation("Engineer");
        customer1.setDob(LocalDate.of(2000, 1, 1));


        user2 = new User();
        user2.setName("Jane Doe");
        user2.setEmail("jane@gmail.com");
        user2.setPhoneNumber("9876543211");
        user2.setAddress("Mysore");
        user2.setActive(true);

        customer2 = new Customer();
        customer2.setId(2L);
        customer2.setUser(user2);
        customer2.setOccupation("Doctor");
        customer2.setDob(LocalDate.of(1999, 2, 2));


        user3 = new User();
        user3.setName("Jack Doe");
        user3.setEmail("jack@gmail.com");
        user3.setPhoneNumber("9876543212");
        user3.setAddress("Ooty");
        user3.setActive(true);

        customer3 = new Customer();
        customer3.setId(3L);
        customer3.setUser(user3);
        customer3.setOccupation("Teacher");
        customer3.setDob(LocalDate.of(1998, 3, 3));
    }


    @Test
    public void registerTest() {

        CustomerRegisterDto customerRegisterDto =
                new CustomerRegisterDto(
                        "John Doe",
                        "john123",
                        "john@123",
                        "john@gmail.com",
                        "9876543210",
                        "London",
                        LocalDate.of(1998, 5, 10),
                        "Software Engineer",
                        "ABCDE1234F",
                        "123456789012"
                );

        Branch branch = new Branch();
        Employee employee = new Employee();

        when(branchRepository.findById(1L)).thenReturn(Optional.of(branch));
        when(employeeRepository.findById(2L)).thenReturn(Optional.of(employee));
        when(passwordEncoder.encode("john@123")).thenReturn("encodedPassword");

        customerService.register(
                customerRegisterDto,
                1L,
                2L
        );

        verify(branchRepository, times(1)).findById(1L);
        verify(employeeRepository, times(1)).findById(2L);
        verify(passwordEncoder, times(1)).encode("john@123");
        verify(userRepository, times(1)).save(any(User.class));
        verify(customerRepository, times(1)).save(any(Customer.class));
    }
    @Test
    public void getByIdTestPresent(){
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer1));
        CustomerResponseDto customerRespDto = CustomerResponseMapper.mapEntityToDto(customer1);
        Assertions.assertEquals(customerRespDto , customerService.getById(1));
        verify(customerRepository, times(1)).findById(1L);
    }
    @Test
    public void getByIdTestNotPresent(){
        when(customerRepository.findById(10L)).thenReturn(Optional.empty());
        Assertions.assertEquals("Customer id is invalid" ,
                Assertions.assertThrows(ResourceNotFoundException.class, ()-> {
                    customerService.getById(10);
                }).getMessage() );
    }

    @Test
    public void getAllTest() {
        int page = 0;
        int size = 2;
        Pageable pageable1 = PageRequest.of(page,size);
        List<Customer> list = List.of(customer1,customer2);
        when(customerRepository.findAllByUserIsActiveTrue(pageable1)).thenReturn(list);

        size = 3;
        Pageable pageable2 = PageRequest.of(page,size);
        list = List.of(customer1,customer2,customer3);
        when(customerRepository.findAllByUserIsActiveTrue(pageable2)).thenReturn(list);

        Assertions.assertEquals(2, customerService.getAll(0,2).size());
        Assertions.assertEquals(3, customerService.getAll(0,3).size());

        Assertions.assertThrows(RuntimeException.class, ()-> customerService.getAll(0,0));

        verify(customerRepository , times(1)).findAllByUserIsActiveTrue(pageable1);
        verify(customerRepository , times(1)).findAllByUserIsActiveTrue(pageable2);
    }

    @Test
    public void updateTest() {
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer1));
        CustomerUpdateDto customerUpdateDto =
                new CustomerUpdateDto(
                        "John J. Doe",
                        "9999999999",
                        "johnnew@gmail.com",
                        "Software Engineer",
                        "Trivandrum",
                        LocalDate.of(2000, 1, 1)
                );
        customerService.update(1L,customerUpdateDto);
        verify(customerRepository, times(1)).findById(1L);
        verify( customerRepository,times(1)).save(customer1);
    }

    @Test
    public void deleteTest() {
        when(customerRepository.findById(10L)).thenReturn(Optional.of(customer1));
        customerService.delete(10L);
        Assertions.assertFalse(customer1.getUser().isActive());
        verify(customerRepository, times(1)).findById(10L);
        verify(customerRepository, times(1)).save(customer1);
    }

    @Test
    public void deleteTestNotFound() {
        when(customerRepository.findById(10L)).thenReturn(Optional.empty());
        Assertions.assertEquals("Customer id is invalid",
                Assertions.assertThrows(ResourceNotFoundException.class,
                        () -> customerService.delete(10L)).getMessage());
        verify(customerRepository,times(1)).findById(10L);
        verify(customerRepository,never()).save(any(Customer.class));
    }

}