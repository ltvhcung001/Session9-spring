package org.example.session9.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.session9.dto.request.EmployeeCreateDTO;
import org.example.session9.dto.response.ApiResponse;
import org.example.session9.dto.response.Status;
import org.example.session9.entities.Employee;
import org.example.session9.services.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse<Employee>> create(@Valid @RequestBody EmployeeCreateDTO dto) {
        ApiResponse<Employee> response = ApiResponse.<Employee>builder()
                .status(Status.SUCCESS)
                .message("Thêm nhân viên thành công")
                .data(employeeService.save(dto))
                .build();
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
