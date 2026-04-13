package org.example.session9.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.session9.dto.request.DepartmentDTO;
import org.example.session9.entities.Department;
import org.example.session9.services.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<Department> create(@Valid @RequestBody DepartmentDTO departmentDTO) {
        return new ResponseEntity<>(departmentService.save(departmentDTO), HttpStatus.CREATED);
    }
}
