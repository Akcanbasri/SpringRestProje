package com.basri.SpringRestProje.Service;

import com.basri.SpringRestProje.Models.Employee;
import com.basri.SpringRestProje.Models.UpdateEmployeeRequest;
import com.basri.SpringRestProje.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> getEmployees() {
        return employeeRepository.getEmployees();
    }

    public Optional<Employee> getEmployee(int id) {
        return employeeRepository.getEmployee(id);
    }

    public List<Employee> getEmployeesWithParams(String firstName, String lastName) {
        return employeeRepository.getEmployeesWithParams(firstName, lastName);
    }

    public Employee createEmployee(Employee employee) {
        return employeeRepository.createEmployee(employee);
    }


    public boolean deleteEmployee(int id) {
       return employeeRepository.deleteEmployee(id);
    }


    public Employee updateEmployee(int id, UpdateEmployeeRequest updateEmployeeRequest) {
        return employeeRepository.updateEmployee(id,updateEmployeeRequest);
    }
}
