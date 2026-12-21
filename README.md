# Bank Account Simulator - Java

A simple console-based Bank Account Simulator built using Java OOP concepts.

## Features
- Account class with private fields (Encapsulation)
- SavingsAccount extends Account (Inheritance)
- Deposit / Withdraw with validation
- Money stored in paise (long) to avoid float errors
- Transaction history using ArrayList
- Interest calculation for Savings Account

## Files
- Account.java - Base class with deposit, withdraw, balance
- SavingsAccount.java - Extends Account, adds interest
- Main.java - Menu-driven console program

## Validation Rules
- Deposit amount must be > 0, otherwise rejected
- Withdraw amount must be > 0 and <= balance, otherwise rejected
- Negative or zero amounts are not allowed

## How to Run

```bash
javac Account.java SavingsAccount.java Main.java
java Main
Welcome Lakshmi Prasanna! Balance: Rs.1000.0

1. Deposit  2. Withdraw  3. Check Balance  4. Add Interest  5. History  6. Exit
Choose: 1
Deposit amount: 500
Deposited Rs.500.0 | Balance: Rs.1500.0

1. Deposit  2. Withdraw  3. Check Balance  4. Add Interest  5. History  6. Exit
Choose: 2
Withdraw amount: 200
Withdrew Rs.200.0 | Balance: Rs.1300.0

1. Deposit  2. Withdraw  3. Check Balance  4. Add Interest  5. History  6. Exit
Choose: 4
Interest added: Rs.52.0

1. Deposit  2. Withdraw  3. Check Balance  4. Add Interest  5. History  6. Exit
Choose: 5
--- Transaction History for 123456 ---
Account opened with Rs.1000.0
Deposited Rs.500.0 | Balance: Rs.1500.0
Withdrew Rs.200.0 | Balance: Rs.1300.0
Deposited Rs.52.0 | Balance: Rs.1352.0


**Ela pettali?**
GitHub lo **Add file -> Create new file** -> peru **README.md** ani petti, ee motham paste chesi **Commit** nokku!

Task 2 di README kuda kavala Laks?

