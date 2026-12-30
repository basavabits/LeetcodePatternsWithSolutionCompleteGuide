# LeetCode Patterns with Java Solutions

This repository contains beginner-friendly Java implementations and explanations for
number-manipulation data structures and algorithms problems. Solutions live under
`DSA/<pattern>/`; the current examples are in `DSA/basic.math/`.

## Prerequisites

Install a Java Development Kit (JDK) 8 or newer. Verify it is available:

```bash
java -version
javac -version
```

The repository does not use Maven, Gradle, or a dedicated build script. Compile it
with the JDK directly.

## Running an example

Run every command from the repository root.

```bash
javac -d out DSA/basic.math/*.java
java -cp out basic.math.CountDigits
```

The `basic.math` part is the package declaration in each source file, and `out` is the
directory where `javac` writes the compiled `.class` files. Replace
`CountDigits` with any class listed below.

## Math examples

| Class | Main example |
| --- | --- |
| `basic.math.CountDigits` | Counts digits in `92` |
| `basic.math.CountOddDigits` | Counts odd digits in `12345` |
| `basic.math.FactorialNumber` | Prints `factorial(5)` |
| `basic.math.LargestDigit` | Finds the largest digit in `2422` |
| `basic.math.PalindromeNumber` | Checks whether `11211` is a palindrome |
| `basic.math.ReverseNumber` | Reverses `1234` |

