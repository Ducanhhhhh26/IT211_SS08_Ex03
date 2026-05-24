package springboot.ex01.dto;

import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RefundRequest {
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "Invalid transaction code format")
    private String transactionCode;
    private Double amount;
}

