package com.skypay.bankingservice.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
public class Transaction {
    private final LocalDate date;
    private final int amount;
    private final int balance;
}
