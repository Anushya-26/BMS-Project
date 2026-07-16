package com.springboot.bank.mapper;

import com.springboot.bank.dto.request.EmployeeRegisterDto;
import com.springboot.bank.enums.UserRole;
import com.springboot.bank.model.Employee;
import com.springboot.bank.model.User;
import org.springframework.stereotype.Component;

@Component
public class EmployeeRegisterMapper {
    public static Employee mapDtoToEntity(EmployeeRegisterDto employeeRegisterDto) {
        Employee employee = new Employee();
        employee.setDepartment(employeeRegisterDto.department());
        employee.setDesignation(employeeRegisterDto.designation());
        employee.setSalary(employeeRegisterDto.salary());
        return employee;
    }
}
