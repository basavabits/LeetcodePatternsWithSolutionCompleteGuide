package basic.math;

public class CountOddDigits {

    public static int countOddDigit(int n) {

        int count = 0;

        while (n > 0) {

            if ((n % 10) % 2 != 0) {
                count++;
            }

            n = n / 10;
        }

        return count;
    }


        public static void main(String[] args) {
            System.out.println(countOddDigit(12345));
    }
}


/*
# DSA: Count the Number of Odd Digits in a Number

## 1. Problem Understanding

Given an integer `n`, count how many digits in that number are odd.

Examples:

- `n = 5` → `1`
- `n = 25` → `1`
- `n = 12345` → `3`
- `n = 2468` → `0`
- `n = 0` → `0`

## 2. Intuition – How to Think

Ask yourself:

**How can I access individual digits of a number?**

Instead of converting the number into a String or using an array, we can manipulate the number mathematically.

Two operations are particularly important:

1. `n % 10` → Extracts the last digit.
2. `n / 10` → Removes the last digit.

Using these two operations, we can process every digit individually.

### Example: n = 2578

```java
2578 % 10 = 8   // Extract last digit
2578 / 10 = 257 // Remove last digit

257 % 10 = 7
257 / 10 = 25

25 % 10 = 5
25 / 10 = 2

2 % 10 = 2
2 / 10 = 0
```

Now, whenever we extract a digit, we check whether it is odd.

If the digit is odd, increment the counter.

Repeat until the number becomes zero.

## 3. Number Manipulation – Important Operations to Remember

This is one of the most reusable concepts in basic DSA.

### A. Modulo (%) – Extracting the Last Digit

`n % 10` gives the remainder after dividing by 10.

For example:

```java
1234 % 10 = 4
567  % 10 = 7
89   % 10 = 9
```

**Remember: `% 10` extracts the last digit.**

### B. Division (/) – Removing the Last Digit

When two integers are divided in Java, the decimal portion is discarded.

For example:

```java
1234 / 10 = 123
567  / 10 = 56
89   / 10 = 8
```

**Remember: `/ 10` removes the last digit.**

### C. Other Useful Number Manipulation Operations

| Operation | What it does | Example |
|---|---|---|
| `n % 10` | Extracts last digit | `1234 % 10 = 4` |
| `n / 10` | Removes last digit | `1234 / 10 = 123` |
| `n % 2` | Checks parity of entire number | `123 % 2 = 1` |
| `n % 2 == 0` | Checks if entire number is even | `124 % 2 == 0` |
| `n % 2 != 0` | Checks if entire number is odd | `123 % 2 != 0` |
| `(n % 10) % 2` | Checks parity of last digit | `(1234 % 10) % 2 = 0` |
| `n * 10` | Shifts digits left by one decimal place | `123 * 10 = 1230` |
| `n + 1` | Increments the number | `123 + 1 = 124` |
| `n - 1` | Decrements the number | `123 - 1 = 122` |

**Important distinction:**

- `n % 2` checks whether the entire number is odd or even.
- `n % 10` extracts the last digit.
- `(n % 10) % 2` checks whether the extracted digit is odd or even.

For this problem, we need to check individual digits, not the entire number.

## 4. Final Java Solution

```java
public int countOddDigit(int n) {

    int count = 0;

    while (n > 0) {

        // Extract the last digit and check if it is odd
        if ((n % 10) % 2 != 0) {
            count++;
        }

        // Remove the last digit
        n = n / 10;
    }

    return count;
}
```

### 5. Dry Run

Input: `n = 2578`

| Iteration | n | Extracted digit (n % 10) | Odd/Even | count |
|---|---:|---:|---|---:|
| 1 | 2578 | 8 | Even | 0 |
| 2 | 257 | 7 | Odd | 1 |
| 3 | 25 | 5 | Odd | 2 |
| 4 | 2 | 2 | Even | 2 |

Output: `2`

## 6. Edge Cases to Remember

| Input | Expected output | Reason |
|---|---:|---|
| 0 | 0 | Zero is not odd |
| 1 | 1 | Single odd digit |
| 2 | 0 | Single even digit |
| 10 | 1 | Only digit 1 is odd |
| 2222 | 0 | All digits are even |
| 1357 | 4 | All digits are odd |
| 123456 | 3 | Three odd digits |
| 10001 | 2 | Two odd digits |

**Negative numbers:** If negative inputs are allowed, convert to `long` and use `Math.abs((long) n)` before processing. The negative sign is not a digit.

## 7. Complexity Analysis

Let `d` represent the number of digits in the input.

- Time Complexity: O(log₁₀ n), because each iteration removes one digit.
- Space Complexity: O(1), because we only use a counter and a variable.

## 8. Reusable DSA Pattern – Digit Manipulation

Whenever you encounter a problem involving individual digits, ask yourself:

1. Can I extract the last digit using `% 10`?
2. Can I remove the last digit using `/ 10`?
3. Do I need to check the extracted digit for a condition?
4. Do I need to maintain a counter, sum, product, or another variable?
5. What happens when the number becomes zero?
6. Are negative numbers and integer overflow relevant?

### 9. Variations of This Same Pattern

Once you understand this problem, you can solve several related problems using the same fundamental operations.

| Problem | What changes? |
|---|---|
| Count total digits | Increment count for every digit |
| Count odd digits | Increment count if digit % 2 != 0 |
| Count even digits | Increment count if digit % 2 == 0 |
| Sum of digits | Add extracted digit to sum |
| Product of digits | Multiply extracted digit with product |
| Reverse a number | Multiply result by 10 and add extracted digit |
| Check palindrome number | Reverse number and compare with original |
| Find largest digit | Maintain maximum extracted digit |
| Find smallest digit | Maintain minimum extracted digit |

**Core takeaway:**

`% 10` → Extract.

`/ 10` → Remove.

Condition → Decide what to do with the extracted digit.

Variable → Store the result (count, sum, product, maximum, etc.).

This is the foundation of number-based DSA problems.
 */