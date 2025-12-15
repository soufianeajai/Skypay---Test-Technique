package com.skypay.bankingservice.services;

import com.skypay.bankingservice.exceptions.InsufficientBalanceException;
import com.skypay.bankingservice.exceptions.InvalidAmountException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    private Account account;
    private final String date = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));


    @BeforeEach
    void setUp() {
        account = new Account();
    }

    @Test
    void deposit_ShouldIncreaseBalanceAndRecordTransaction() {
        account.deposit(1000);
        assertThat(account.getBalance()).isEqualTo(1000);
        assertThat(account.getTransactions()).hasSize(1);
        assertThat(account.getTransactions().get(0).getBalance()).isEqualTo(1000);
    }

    @Test
    void deposit_ShouldThrowException_WhenAmountIsNegative() {
        assertThrows(InvalidAmountException.class, () -> account.deposit(-500));
        assertThat(account.getBalance()).isZero();
    }

    @Test
    void withdraw_ShouldDecreaseBalanceAndRecordTransaction() {
        account.deposit(2000);
        account.withdraw(500);
        assertThat(account.getBalance()).isEqualTo(1500);
        assertThat(account.getTransactions()).hasSize(2);
        assertThat(account.getTransactions().get(1).getBalance()).isEqualTo(1500);
        assertThat(account.getTransactions().get(1).getAmount()).isEqualTo(-500);
    }

    @Test
    void withdraw_ShouldThrowInsufficientBalanceException() {
        account.deposit(100);
        assertThrows(InsufficientBalanceException.class, () -> account.withdraw(500));
        assertThat(account.getBalance()).isEqualTo(100);
    }

    @Test
    void printStatement_ShouldPrintCorrectlyFormattedStatement() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        account.deposit(1000);
        account.deposit(2000);
        account.withdraw(500);
        account.printStatement();
        String expectedOutput = "Date || Amount || Balance" + System.lineSeparator() +
                        date + " || -500 || 2500" + System.lineSeparator() +
                        date + " || 2000 || 3000" + System.lineSeparator() +
                        date + " || 1000 || 1000" + System.lineSeparator();
        assertThat(outContent.toString().replaceAll("\\s+", "")).isEqualTo(expectedOutput.replaceAll("\\s+", ""));
        System.setOut(System.out);
    }
}
