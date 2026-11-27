# Simple Calculator

A simple Java calculator Maven project with a JUnit 5 unit test and a GitHub Actions CI workflow that triggers on every push.

## Project Structure

- `src/main/java/com/example/calculator/Calculator.java` — basic arithmetic operations (`add`, `subtract`, `multiply`, `divide`)
- `src/main/java/com/example/calculator/Main.java` — simple CLI runner
- `src/test/java/com/example/calculator/CalculatorTest.java` — JUnit 5 unit test
- `.github/workflows/ci.yml` — GitHub Actions workflow triggered on every `push`

## Build and Test

```bash
# Linux / macOS
./mvnw test

# Windows
.\mvnw.cmd test
```

## Run the Calculator

```bash
mvn compile
java -cp target/classes com.example.calculator.Main 10 + 5
```
