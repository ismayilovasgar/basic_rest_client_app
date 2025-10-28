package com.ismayilov.spring.rest.client;

import com.ismayilov.spring.rest.client.config.ApplicationConfig;
import com.ismayilov.spring.rest.client.dto.EmployeeDTO;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;
import java.util.stream.Stream;

public class App {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);

        Communication communication = context.getBean("communication", Communication.class);

        //* get all
//        List<EmployeeDTO> allEmployee = communication.getAllEmployee();
//        allEmployee.forEach(System.out::println);

        //* get
//        EmployeeDTO employeeDTO = communication.getEmployee(12);
//        Stream.of(employeeDTO).forEach(System.out::println);

        //* Save
//        EmployeeDTO employeeDTO = new EmployeeDTO("Zaman", "Zamanov", "HR", 2250);
//        communication.saveEmployee(employeeDTO);

        //* Update
//        EmployeeDTO employeeDTO = new EmployeeDTO(20,"Zaman", "Zamanov", "HR", 1250);
//        communication.saveEmployee(employeeDTO);

        //* Delete
//        communication.deleteEmployee(210);

        context.close();
    }
}
