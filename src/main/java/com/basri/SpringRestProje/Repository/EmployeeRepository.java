package com.basri.SpringRestProje.Repository;

import com.basri.SpringRestProje.Models.Employee;
import com.basri.SpringRestProje.Models.UpdateEmployeeRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class EmployeeRepository {

    @Autowired
    private List<Employee> getEmployees;

    public List<Employee> getEmployees() {
        // order employees by id asc
        getEmployees.sort(Comparator.comparing(Employee::getId));
        return getEmployees;
    }

    public Optional<Employee> getEmployee(int id) {
        return getEmployees.stream().filter(employee -> employee.getId() == id).findFirst();
    }


    public List<Employee> getEmployeesWithParams(String firstName, String lastName) {
        // Eğer her iki parametre de null ise listenin tamamını dön
        if (firstName == null && lastName == null) {
            getEmployees.sort(Comparator.comparing(Employee::getId));
            return getEmployees;
        }

        getEmployees.stream().filter(e -> (firstName == null || e.getFirstName().equalsIgnoreCase(firstName))).filter(e -> (lastName == null || e.getLastName().equalsIgnoreCase(lastName))).collect(Collectors.toList());
        getEmployees.sort(Comparator.comparing(Employee::getId));
        return getEmployees;
    }

    public Employee createEmployee(Employee employee) {
        getEmployees.add(employee);
        return employee;
    }

    public boolean deleteEmployee(int id) {
        getEmployees.removeIf(employee -> employee.getId() == id);

        return true;
    }

    public Employee updateEmployee(int id, UpdateEmployeeRequest updateEmployeeRequest) {
        //find employee by id and delete it then add a new employee to list
        getEmployees.removeIf(employee -> employee.getId() == id);
        getEmployees.add(new Employee(id, updateEmployeeRequest.getFirstName(), updateEmployeeRequest.getLastName()));
        return getEmployees.stream().filter(employee -> employee.getId() == id).findFirst().orElse(null);
    }
}
