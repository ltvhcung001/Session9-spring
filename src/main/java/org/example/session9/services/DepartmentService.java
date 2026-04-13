package org.example.session9.services;

import lombok.RequiredArgsConstructor;

import org.example.session9.dto.request.DepartmentDTO;
import org.example.session9.entities.Department;
import org.example.session9.repositories.DepartmentRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentService {
    private final DepartmentRepository departmentRepository;

    public Department findById(Long id) {
        return departmentRepository.findById(id).orElse(null);
    }

    public Department save(DepartmentDTO departmentDTO) {
        Department department = Department.builder()
                .name(departmentDTO.getName())
                .description(departmentDTO.getDescription())
                .build();
        return departmentRepository.save(department);
    }
}
