package com.accenture.processor;

import com.accenture.model.Employee;

import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class EmployeeProcessor
        implements ItemProcessor<Employee, Employee> {

    @Override
    public Employee process(Employee employee) {

        if (employee.getId() == null) {
            return null;
        }

        if (employee.getName() == null ||
                employee.getName().isBlank()) {
            return null;
        }

        if (employee.getEmail() == null ||
                !employee.getEmail().contains("@")) {
            return null;
        }

        if (employee.getSalary() == null ||
                employee.getSalary() <= 0) {
            return null;
        }

        // Transformation
        employee.setName(
                employee.getName().toUpperCase());

        return employee;
    }
}
