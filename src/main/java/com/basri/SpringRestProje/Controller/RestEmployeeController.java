package com.basri.SpringRestProje.Controller;

import com.basri.SpringRestProje.Models.Employee;
import com.basri.SpringRestProje.Models.UpdateEmployeeRequest;
import com.basri.SpringRestProje.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/rest/api/employee")
public class RestEmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping(path = "/list")
    public List<Employee> getEmployees() {
        return employeeService.getEmployees();
    }

    @GetMapping(path = "/list/{id}")
    public Optional<Employee> getEmployee(@PathVariable(name = "id", required = true) int id) {
        return employeeService.getEmployee(id);
    }

    @GetMapping(path = "/list-with-params")
    public List<Employee> getEmployeesWithParams(@RequestParam(name = "firstName", required = false) String firstName,
                                                 @RequestParam(name = "lastName", required = false) String lastName) {
        return employeeService.getEmployeesWithParams(firstName, lastName);
    }

    @PostMapping(path = "/create-employee")
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeService.createEmployee(employee);
    }

    @DeleteMapping(path = "/delete-employee/{id}")
    public boolean deleteEmployee(@PathVariable(name = "id", required = true) int id) {
        return employeeService.deleteEmployee(id);
    }

    @PutMapping(path = "update-employee/{id}")
    public Employee updateEmployee(@PathVariable(name = "id", required = true) int id,
                                   @RequestBody UpdateEmployeeRequest updateEmployeeRequest) {
        return employeeService.updateEmployee(id, updateEmployeeRequest);
    }
}

























