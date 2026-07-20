package com.springboot.bank.mapper;

import com.springboot.bank.dto.response.CustomerResponseDto;
import com.springboot.bank.model.Customer;

public class CustomerResponseMapper {

    public static CustomerResponseDto mapEntityToDto(Customer customer) {

        return new CustomerResponseDto(

                customer.getId(),

                customer.getUser().getName(),

                customer.getUser().getUsername(),

                customer.getUser().getEmail(),

                customer.getUser().getPhoneNumber(),

                customer.getUser().getAddress(),

                customer.getDob(),

                customer.getOccupation(),

                customer.getPan(),

                customer.getAathar(),

                customer.getKycs()

        );

    }

}