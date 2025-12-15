package com.skypay.bankingservice.dtos;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TransactionRequestDto {
    @NotNull(message = "Amount is required")
    @Min(value = 1, message = "Amount must be a positive number")
    private int amount;
}
