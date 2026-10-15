# Password Strength Analyzer

A Java console application that evaluates passwords based on five requirements and assigns a strength score from 0 to 80.

I built this project to practice Java fundamentals, including loops, conditional statements, methods, classes, strings, and character validation.

## Features

- Checks whether a password contains at least 8 characters
- Requires at least one uppercase and one lowercase letter
- Requires at least one number
- Requires at least one special character
- Calculates a score based on password length, numbers, symbols, and letter case
- Displays error messages for missing requirements
- Assigns a strength rating from Very Weak to Very Strong

If any requirement is missing, the password receives a score of 0 and is marked Invalid.

## Password Strength Ratings

| Score | Rating |
|---|---|
| 0 | Invalid |
| 1–30 | Very Weak (1/5) |
| 31–40 | Weak (2/5) |
| 41–50 | Moderate (3/5) |
| 51–65 | Strong (4/5) |
| 66–80 | Very Strong (5/5) |

The minimum score for a valid password is currently 30.

## Example Output

**Example 1: Valid Password**

```text
Enter a password: Hello123!
Your password score: 40
Weak 🟠 (2/5)
```

**Example 2: Invalid Password**

```text
Enter a password: hello123!
Password must contain an UPPERCASE letter ❌
Your password score: 0
Invalid ❌
```

## Project Structure

```text
src/
├── App.java
├── CapitalLetters.java
├── NumberChecker.java
├── PasswordLength.java
└── SymbolChecker.java
```

Each class handles a specific part of the password evaluation.

- **App.java:** Collects input, combines scores, and displays the strength rating.
- **CapitalLetters.java:** Checks for uppercase and lowercase letters.
- **NumberChecker.java:** Counts numeric characters and awards points.
- **PasswordLength.java:** Evaluates password length.
- **SymbolChecker.java:** Counts special characters and awards points.

## How to Run

1. Install a Java Development Kit (JDK).
2. Clone or download this repository.
3. Open the project in VS Code or another Java-compatible editor.
4. Run `App.java`.
5. Enter a test password to receive its score and rating.

## Technologies Used

- Java
- Visual Studio Code
- Git and GitHub

## Future Improvements

- Detect common or predictable passwords
- Add automated unit tests
- Improve the scoring algorithm
- Develop a graphical user interface

## Disclaimer

This is an educational password analyzer. Its score is based on a custom set of rules and does not guarantee that a password is secure. Password length, randomness, and predictability also affect real-world password security.