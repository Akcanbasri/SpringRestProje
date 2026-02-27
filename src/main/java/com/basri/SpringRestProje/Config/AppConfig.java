package com.basri.SpringRestProje.Config;

import com.basri.SpringRestProje.Models.Employee;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class AppConfig {

    @Bean
    public List<Employee> getEmployees() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1,"Hasan Basri", "Akcan"));
        employees.add(new Employee(2,"Mevlüt", "Aydoğdu"));
        employees.add(new Employee(3,"Cengiz", "Selvi"));

        return employees;
    }
}
