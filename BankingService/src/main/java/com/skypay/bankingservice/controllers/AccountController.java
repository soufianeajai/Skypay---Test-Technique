package com.skypay.bankingservice.controllers;


import com.skypay.bankingservice.dtos.TransactionRequestDto;
import com.skypay.bankingservice.services.AccountService;
import jakarta.validation.Valid;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("api/v1/account")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping("/deposit")
    public ResponseEntity<@NonNull Void> deposit(@Valid @RequestBody TransactionRequestDto transactionRequestDto) {
        accountService.deposit(transactionRequestDto.getAmount());
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PostMapping("/withdraw")
    public ResponseEntity<@NonNull Void> withdraw(@Valid @RequestBody TransactionRequestDto transactionRequestDto) {
        accountService.withdraw(transactionRequestDto.getAmount());
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/statement")
    public ResponseEntity<@NonNull Void> printStatement() {
        accountService.printStatement();
        return ResponseEntity.ok().build();
    }
}
