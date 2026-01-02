# Bank Account Refactoring

Lab 8 - Complex Code Refactoring.

## Project Structure

```
src/
├── main/java/
│   ├── Account.java
│   ├── Customer.java
│   ├── PersonCustomer.java
│   ├── CompanyCustomer.java
│   └── Money.java
└── test/java/
    ├── AccountTest.java
    └── CustomerTest.java
```

## Refactoring Steps Applied

1. **Extract Class** - extracted `Money` class for handling amount and currency
2. **Extract Superclass** - created abstract `Customer` class with common logic
3. **Replace Type Code with Subclasses** - created `PersonCustomer` and `CompanyCustomer` subclasses
4. **Template Method** - `withdraw()` method implemented differently in subclasses
5. **Encapsulate Field** - private fields with getters/setters in all classes
6. **Extract Method** - extracted `overdraftCharge()`, `validateCurrency()`, `isOverdraft()`, `withdrawWithoutFee()`
7. **Pull Up Method** - common methods moved to `Customer` base class

## Requirements

- Java 11+
- Maven

## Run Tests

```bash
mvn test
```

## Test run

![run tests](./screenshots/test-run.png)
