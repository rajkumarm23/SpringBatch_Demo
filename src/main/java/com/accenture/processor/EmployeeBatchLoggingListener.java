package com.accenture.processor;

import com.accenture.model.Employee;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.listener.ItemReadListener;
import org.springframework.batch.core.listener.ItemWriteListener;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.stereotype.Component;

@Component
public class EmployeeBatchLoggingListener
        implements ItemReadListener<Employee>, ItemWriteListener<Employee> {

    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeBatchLoggingListener.class);

    @Override
    public void afterRead(Employee employee) {
        logger.info("Read employee: {}", format(employee));
    }

    @Override
    public void afterWrite(Chunk<? extends Employee> employees) {
        for (Employee employee : employees) {
            logger.info("Wrote employee: {}", format(employee));
        }
    }

    private String format(Employee employee) {
        return "id=%s, name=%s, email=%s, salary=%s".formatted(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                employee.getSalary());
    }
}
