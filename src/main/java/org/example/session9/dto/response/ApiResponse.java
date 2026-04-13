package org.example.session9.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ApiResponse <T> {
    Status status;
    String message;
    T data;
}
