package org.example.session9.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DepartmentDTO {
    @Size(min = 5, max = 50, message = "Tên phải có độ dài 5-50 ký tự")
    @NotBlank
    private String name;
    @Size(max = 100, message = "Mô tả có độ dài tối đa 100 ký tự")
    private String description;
}
