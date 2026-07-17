package com.springboot.bank.mapper;

import com.springboot.bank.dto.response.EmployeeResponseDto;
import com.springboot.bank.model.Employee;

public class EmployeeResponseMapper {

    public static EmployeeResponseDto mapEntityToDto(Employee employee) {

        return new EmployeeResponseDto(

                employee.getId(),

                employee.getUser().getName(),

                employee.getUser().getUserName(),

                employee.getUser().getEmail(),

                employee.getUser().getPhoneNumber(),

                employee.getUser().getAddress(),

                employee.getEmployeeRole(),

                employee.getBranch().getId(),

                employee.getBranch().getName()

        );

    }

}