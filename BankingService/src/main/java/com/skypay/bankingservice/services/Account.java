package com.skypay.bankingservice.services;

import com.skypay.bankingservice.exceptions.InsufficientBalanceException;
import com.skypay.bankingservice.exceptions.InvalidAmountException;
import com.skypay.bankingservice.models.Transaction;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@Getter
@Setter
public class Account implements AccountService{

    private int balance = 0;
    private final List<Transaction> transactions = new ArrayList<>();

    @Override
    public void deposit(int amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be positive.");
        }
        executeTransaction(amount);
    }

    @Override
    public void withdraw(int amount) {
        if (balance < amount) {
            throw new InsufficientBalanceException("Insufficient balance for this transaction. Current balance: " + balance);
        }
        executeTransaction(-amount);
    }

    @Override
    public void printStatement() {
        if (transactions.isEmpty()) {
            log.info("No transactions to display.");
            return;
        }
        System.out.println("Date || Amount || Balance");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        for (int i = transactions.size() - 1; i >= 0; i--) {
            Transaction transaction = transactions.get(i);
            System.out.printf("%s || %d || %d%n",
                    transaction.getDate().format(formatter),
                    transaction.getAmount(),
                    transaction.getBalance());
        }
    }

    private void executeTransaction(int amount) {
        balance += amount;
        Transaction transaction = new Transaction(LocalDate.now(), amount, balance);
        transactions.add(transaction);
    }
}
