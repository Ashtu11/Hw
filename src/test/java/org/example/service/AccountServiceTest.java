package org.example.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import org.example.dao.jpa.AccountJpaRepository;
import org.example.model.Account;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    private AccountJpaRepository accountRepository;

    private AccountService accountService;

    @BeforeEach
    void setUp() {
        accountService = new AccountService(accountRepository);
    }

    @Test
    void depositReturnsNullForInvalidAmount() {
        Account result = accountService.deposit("a1", 0.0);
        assertNull(result);
        verify(accountRepository, never()).save(any());
    }

    @Test
    void depositReturnsNullWhenAccountMissing() {
        when(accountRepository.findByNumber("a1")).thenReturn(Optional.empty());

        Account result = accountService.deposit("a1", 10.0);

        assertNull(result);
    }

    @Test
    void depositUpdatesBalanceWhenAccountExists() {
        Account account = new Account();
        account.setBalance(30.0);
        when(accountRepository.findByNumber("a1")).thenReturn(Optional.of(account));
        when(accountRepository.save(account)).thenReturn(account);

        Account result = accountService.deposit("a1", 20.0);

        assertEquals(50.0, result.getBalance());
        verify(accountRepository).save(account);
    }

    @Test
    void withdrawReturnsNullForInvalidAmount() {
        Account result = accountService.withdraw("a1", -1.0);
        assertNull(result);
    }

    @Test
    void withdrawReturnsNullWhenInsufficientFunds() {
        Account account = new Account();
        account.setBalance(10.0);
        when(accountRepository.findByNumber("a1")).thenReturn(Optional.of(account));

        Account result = accountService.withdraw("a1", 50.0);

        assertNull(result);
    }

    @Test
    void withdrawUpdatesBalanceWhenEnoughFunds() {
        Account account = new Account();
        account.setBalance(100.0);
        when(accountRepository.findByNumber("a1")).thenReturn(Optional.of(account));
        when(accountRepository.save(account)).thenReturn(account);

        Account result = accountService.withdraw("a1", 40.0);

        assertEquals(60.0, result.getBalance());
    }

    @Test
    void transferReturnsFalseForInvalidAmount() {
        assertFalse(accountService.transfer("a1", "a2", 0.0));
    }

    @Test
    void transferReturnsFalseWhenAnyAccountMissing() {
        when(accountRepository.findByNumber("a1")).thenReturn(Optional.empty());
        when(accountRepository.findByNumber("a2")).thenReturn(Optional.of(new Account()));

        assertFalse(accountService.transfer("a1", "a2", 10.0));
    }

    @Test
    void transferReturnsFalseWhenInsufficientFunds() {
        Account from = new Account();
        from.setBalance(5.0);
        Account to = new Account();
        to.setBalance(1.0);
        when(accountRepository.findByNumber("a1")).thenReturn(Optional.of(from));
        when(accountRepository.findByNumber("a2")).thenReturn(Optional.of(to));

        assertFalse(accountService.transfer("a1", "a2", 10.0));
    }

    @Test
    void transferUpdatesBothBalancesWhenPossible() {
        Account from = new Account();
        from.setBalance(100.0);
        Account to = new Account();
        to.setBalance(10.0);
        when(accountRepository.findByNumber("a1")).thenReturn(Optional.of(from));
        when(accountRepository.findByNumber("a2")).thenReturn(Optional.of(to));

        boolean result = accountService.transfer("a1", "a2", 25.0);

        assertTrue(result);
        assertEquals(75.0, from.getBalance());
        assertEquals(35.0, to.getBalance());
        verify(accountRepository).save(from);
        verify(accountRepository).save(to);
    }
}
