package com.ismayilov.spring.rest.client;


import com.ismayilov.spring.rest.client.dto.EmployeeDTO;
import com.sun.net.httpserver.HttpPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class Communication {

    @Autowired
    private RestTemplate restTemplate;

    private final String URL = "http://localhost:8080/spring_rest_app/api/employees/";

    public List<EmployeeDTO> getAllEmployee() {
        ResponseEntity<List<EmployeeDTO>> exchange =
                restTemplate.exchange(
                        URL, HttpMethod.GET, null,
                        new ParameterizedTypeReference<List<EmployeeDTO>>() {
                        }
                );

        return exchange.getBody();
    }

    public EmployeeDTO getEmployee(int id) {
        return restTemplate.getForObject(URL + id, EmployeeDTO.class);
    }

    public void saveEmployee(EmployeeDTO employeeDTO) {
        int id = employeeDTO.getId();
        if (id == 0) {
            // CREATE (POST)
            ResponseEntity<String> responseEntity = restTemplate.postForEntity(
                    URL, employeeDTO, String.class
            );
            System.out.println("New Employee was added to DB");
            System.out.println(responseEntity.getBody());
        } else {
            // UPDATE (PUT)
            restTemplate.put(URL, employeeDTO);
            System.out.println("Employee with id = " + id + " was updated");
        }
    }

    public void deleteEmployee(int id) {
        restTemplate.delete(URL + id);
        System.out.println("id =" + id + " deleted !");
    }

}
