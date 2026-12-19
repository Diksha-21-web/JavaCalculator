# JavaCalculator

A simple Java calculator project with automated testing.

## Features

- `add(a, b)`: adds two numbers
- `subtract(a, b)`: subtracts two numbers
- `multiply(a, b)`: multiplies two numbers

All methods are in one class: `Calculator`.

## Project structure

```
JavaCalculator/
├── .github/workflows/java-ci.yml
├── src/main/java/com/example/Calculator.java
├── src/test/java/com/example/CalculatorTest.java
├── pom.xml
└── README.md
```

## Run tests

```
mvn test
```

## CI (GitHub Actions)

The workflow `java-ci.yml` runs on every push. It sets up Java 17 and runs `mvn -B test`. A green tick in the **Actions** tab means all tests passed.