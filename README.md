# LeetCode Patterns with Java Solutions

A beginner-friendly collection of Java implementations for basic array and number
problems. Each source file includes its implementation, a runnable `main` method,
and explanations of the intuition and approach.

## Repository layout

```text
DSA/
└── basic/
    ├── array/   Array fundamentals
    └── math/    Number and digit problems
```

Java packages follow the directory structure: `basic.array` and `basic.math`.

## Prerequisites

Install a Java Development Kit (JDK) 8 or newer, then verify it is available:

```bash
java -version
javac -version
```

The repository has no Maven or Gradle configuration; compile the sources directly
with `javac`.

## Running examples

Run all commands from the repository root.

Compile every Java source into an `out` directory:

```bash
javac -d out $(find DSA -name "*.java")
```

Then run a class using its package-qualified name:

```bash
java -cp out basic.math.CountDigits
java -cp out basic.array.ReverseArray
```

To compile only one topic:

```bash
javac -d out DSA/basic/math/*.java
javac -d out DSA/basic/array/*.java
```

## Array examples

| Class | Covers |
| --- | --- |
| `basic.array.SumArrayElements` | Sum every element in an array |
| `basic.array.IsArraySorted` | Check for non-decreasing sorted order |
| `basic.array.ReverseArray` | Reverse an array in place |
| `basic.array.CountOddInArray` | Count odd elements |

## Math examples

| Class | Covers |
| --- | --- |
| `basic.math.CountDigits` | Count the digits in an integer |
| `basic.math.CountOddDigits` | Count the odd digits in an integer |
| `basic.math.FactorialNumber` | Calculate `n!` |
| `basic.math.LargestDigit` | Find the largest digit |
| `basic.math.ReverseNumber` | Reverse the digits of an integer |
| `basic.math.PalindromeNumber` | Check whether an integer is a palindrome |
| `basic.math.ArmstrongNumber` | Check whether an integer is an Armstrong number |
| `basic.math.PerfectNumber` | Check whether an integer is perfect |
| `basic.math.PrimeNumber` | Check whether an integer is prime |
| `basic.math.CountPrimeNumbers` | Count primes up to `n` |
| `basic.math.AllDivisors` | Find all divisors of an integer |
| `basic.math.GCD` | Find the greatest common divisor of two integers |
| `basic.math.LCM` | Find the least common multiple of two integers |

