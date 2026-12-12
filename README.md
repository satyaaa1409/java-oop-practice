# Java OOP Practice

Practice programs I write while learning Java OOP, with the goal of becoming a Java backend / full-stack developer (Spring Boot).

## Topics Covered

| Topic | Program | What it shows |
|---|---|---|
| Encapsulation | `AtmMachine.java`, `BankAccount.java` | Private fields, constructor validation, deposit/withdraw rules, getter |

## Encapsulation: BankAccount

A simple ATM-style bank account that protects its balance with `private` access.

**Features**
- Opening balance is validated (cannot be negative)
- `deposit()` accepts only positive amounts
- `withdraw()` rejects invalid amounts and insufficient funds
- Balance can be read only through `getBalance()`

## How to Run

Make sure Java (JDK 17 or later) is installed, then:

```bash
javac AtmMachine.java BankAccount.java
java AtmMachine
```

## Sample Output

```
Available balance is 1600.0
***
