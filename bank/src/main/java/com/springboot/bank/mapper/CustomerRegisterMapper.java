package com.springboot.bank.mapper;

import com.springboot.bank.dto.request.CustomerRegisterDto;
import com.springboot.bank.model.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerRegisterMapper{
    public static Customer mapDtoToEntity(CustomerRegisterDto customerRegisterDto) {
        Customer customer = new Customer();
        customer.setDob(customerRegisterDto.dob());
        customer.setOccupation(customerRegisterDto.occupation());
        customer.setPan(customerRegisterDto.pan());
        customer.setAathar(customerRegisterDto.aathar());
        customer.setKycs(customerRegisterDto.kycs());
        return customer;
    }
}

