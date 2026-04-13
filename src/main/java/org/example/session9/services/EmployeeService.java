package org.example.session9.services;

import lombok.RequiredArgsConstructor;
import org.example.session9.dto.request.EmployeeCreateDTO;
import org.example.session9.entities.Department;
import org.example.session9.entities.Employee;
import org.example.session9.exceptions.DuplicateResourceException;
import org.example.session9.exceptions.ResourceNotFoundException;
import org.example.session9.repositories.DepartmentRepository;
import org.example.session9.repositories.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public Employee save(EmployeeCreateDTO dto) {
        if (employeeRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Email đã được sử dụng");
        }

        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Phòng ban không tồn tại"));

        Employee employee = Employee.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .salary(dto.getSalary())
                .department(department)
                .build();

        return employeeRepository.save(employee);
    }
}
