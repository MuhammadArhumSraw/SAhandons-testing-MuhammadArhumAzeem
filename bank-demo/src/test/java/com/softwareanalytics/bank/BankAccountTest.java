package com.softwareanalytics.bank;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test suite for BankAccount (~70% coverage).
 * Intentionally leaves some paths uncovered for Software Analytics course exercise.
 */
@DisplayName("BankAccount Tests")
class BankAccountTest {

    private BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount("Alice", 100.0);
    }

    @Nested
    @DisplayName("Constructor")
    class ConstructorTests {

        @Test
        @DisplayName("valid arguments: asserts owner, balance, and isFrozen")
        void constructorWithValidArguments() {
            BankAccount acc = new BankAccount("Bob", 250.50);

            assertEquals("Bob", acc.getOwner());
            assertEquals(250.50, acc.getBalance());
            assertFalse(acc.isFrozen());
        }
    }
    @Nested
    @DisplayName("deposit")
    class DepositTests {

        @Test
        @DisplayName("happy path: exact balance after deposit")
        void depositHappyPath() {
            account.deposit(50.0);

            assertEquals(150.0, account.getBalance());
        }

        @Test
        @DisplayName("multiple times: exact cumulative balance")
        void depositMultipleTimes() {
            account.deposit(25.0);
            account.deposit(75.0);
            account.deposit(10.0);

            assertEquals(210.0, account.getBalance());
        }
    }
    @Nested

    @DisplayName("Transfer")
    class TransferTests {

        @Test
        void transferHappyPath() {
            BankAccount target = new BankAccount("Bob", 50);

            account.transfer(target, 40);

            assertEquals(60, account.getBalance());
            assertEquals(90, target.getBalance());
        }

        @Test
        void transferToNullThrows() {
            assertThrows(IllegalArgumentException.class,
                    () -> account.transfer(null, 10));
        }

        @Test
        void transferToSelfThrows() {
            assertThrows(IllegalArgumentException.class,
                    () -> account.transfer(account, 10));
        }
    }
    @Nested
    @DisplayName("Freeze")
    class FreezeTests {

        @Test
        void freezeAndUnfreeze() {
            account.freeze();
            assertTrue(account.isFrozen());

            account.unfreeze();
            assertFalse(account.isFrozen());
        }
    }
    @Nested
    @DisplayName("Interest")
    class InterestTests {

        @Test
        void applyInterestPositiveBalance() {
            account.applyMonthlyInterest(12); // 12% yearly

            assertTrue(account.getBalance() > 100);
        }

        @Test
        void applyInterestZeroBalance() {
            BankAccount acc = new BankAccount("Bob", 0);

            acc.applyMonthlyInterest(12);

            assertEquals(0, acc.getBalance());
        }

        @Test
        void negativeRateThrows() {
            assertThrows(IllegalArgumentException.class,
                    () -> account.applyMonthlyInterest(-1));
        }
    }
    @Nested
    @DisplayName("withdraw")
    class WithdrawTests {

        @Test
        @DisplayName("happy path: exact balance after withdrawal")
        void withdrawHappyPath() {
            account.withdraw(30.0);

            assertEquals(70.0, account.getBalance());
        }
        @Test
        void withdrawZeroThrows() {
            assertThrows(IllegalArgumentException.class,
                    () -> account.withdraw(0));
        }

        @Test
        void withdrawWhenFrozenThrows() {
            account.freeze();
            assertThrows(IllegalStateException.class,
                    () -> account.withdraw(10));
        }

        @Test
        @DisplayName("exact balance to zero")
        void withdrawExactBalanceToZero() {
            account.withdraw(100.0);

            assertEquals(0.0, account.getBalance());
        }

        @Test
        @DisplayName("insufficient funds: throws IllegalArgumentException")
        void withdrawInsufficientFunds() {
            IllegalArgumentException ex = assertThrows(
                    IllegalArgumentException.class,
                    () -> account.withdraw(150.0)
            );
            assertEquals("insufficient funds", ex.getMessage());
        }

        @Test
        @DisplayName("negative amount: throws IllegalArgumentException")
        void withdrawNegativeAmount() {
            IllegalArgumentException ex = assertThrows(
                    IllegalArgumentException.class,
                    () -> account.withdraw(-10.0)
            );
            assertEquals("amount must be positive", ex.getMessage());
        }
    }
}
