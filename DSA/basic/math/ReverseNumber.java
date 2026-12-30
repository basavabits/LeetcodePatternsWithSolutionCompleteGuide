package basic.math;

public class ReverseNumber {
    public static int reverseNumber(int n) {

        int reverse =0;
        while(n > 0 ){
            int lastDigit = n%10;
            reverse =reverse*10 + lastDigit;
            n = n/10;
        }
        return reverse;
    }

    public static void main(String[] args) {


        System.out.println(  reverseNumber(1234));
    }
}

/*
# DSA: Reverse a Number

## 1. Problem Understanding

Given an integer `n`, return the number formed by reversing its digits.

Examples:

- `n = 25` → `52`
- `n = 123` → `321`
- `n = 4567` → `7654`
- `n = 1200` → `21`

Note: Since the output is an integer, leading zeroes disappear. Therefore, reversing `1200` gives `21`, not `0021`.

## 2. Intuition – How to Think

Ask yourself:

**I know how to extract the last digit. But how do I construct a new number using that extracted digit?**

We already know two operations:

1. `n % 10` → Extract the last digit.
2. `n / 10` → Remove the last digit.

Now we introduce a third operation:

3. `reverse * 10 + lastDigit` → Append the extracted digit to the reversed number.

The idea:

- Extract the last digit from the original number.
- Shift the existing reversed number one decimal place to the left by multiplying it by 10.
- Add the extracted digit at the end.
- Remove the last digit from the original number.
- Repeat until the original number becomes zero.

## 3. Understand the Most Important Operation

### How does reverse * 10 + lastDigit work?

Suppose:

```java
reverse = 3;
lastDigit = 2;
```

When we execute:

```java
reverse = reverse * 10 + lastDigit;
```

The calculation becomes:

```text
3 * 10 = 30
30 + 2 = 32
```

Now the reversed number becomes `32`.

Why?

Multiplying by 10 shifts every existing digit one decimal place to the left, creating an empty units position.

Adding the extracted digit fills that position.

This is how we construct the reversed number.

## 4. Dry Run – n = 4567

Initially:

```java
int reverse = 0;
```

| Iteration | Original n | Extracted digit (n % 10) | Reverse calculation | New reverse |
|---|---:|---:|---|---:|
| 1 | 4567 | 7 | 0 * 10 + 7 | 7 |
| 2 | 456 | 6 | 7 * 10 + 6 | 76 |
| 3 | 45 | 5 | 76 * 10 + 5 | 765 |
| 4 | 4 | 4 | 765 * 10 + 4 | 7654 |

Output: `7654`

## 5. Final Java Solution

```java
public int reverseNumber(int n) {

    int reverse = 0;

    while (n > 0) {

        // Extract the last digit
        int lastDigit = n % 10;

        // Append the extracted digit to the reversed number
        reverse = reverse * 10 + lastDigit;

        // Remove the last digit from the original number
        n = n / 10;
    }

    return reverse;
}
```

## 6. Number Manipulation – Three Fundamental Operations

These three operations are the foundation of this problem.

| Operation | Purpose | Example |
|---|---|---|
| `n % 10` | Extract last digit | `1234 % 10 = 4` |
| `n / 10` | Remove last digit | `1234 / 10 = 123` |
| `reverse * 10 + digit` | Append digit to new number | `12 * 10 + 3 = 123` |

Remember:

- `% 10` → Extract.
- `/ 10` → Remove.
- `* 10 + digit` → Append.

## 7. Important Edge Cases

| Input | Expected output | Reason |
|---|---:|---|
| 0 | 0 | No digits to process |
| 5 | 5 | Single-digit number |
| 12 | 21 | Normal reversal |
| 100 | 1 | Leading zeroes disappear |
| 1200 | 21 | Leading zeroes disappear |
| 1111 | 1111 | Same when reversed |
| 9876 | 6789 | Normal reversal |

### Negative numbers

If negative inputs are allowed, the sign should be preserved.

For example:

```text
Input: -123
Output: -321
```

One approach is to use `long` and `Math.abs((long) n)` before reversing, then restore the negative sign.

### Integer Overflow – Important Java Concept

Consider:

```text
Input: 2147483647
```

The reversed number would be `7463847412`, which cannot fit in an `int`.

If the problem guarantees a 32-bit integer result, check before appending each digit.

```java
if (reverse > Integer.MAX_VALUE / 10 ||
    (reverse == Integer.MAX_VALUE / 10 && lastDigit > 7)) {
    return 0;
}
```

For a problem that explicitly guarantees the reversed result fits in an `int`, this check is unnecessary.

## 8. Complexity Analysis

Let `d` represent the number of digits.

- Time Complexity: O(log₁₀ n) – we process each digit exactly once.
- Space Complexity: O(1) – we use a fixed number of variables.

## 9. Reusable DSA Pattern – Number Manipulation

Whenever you encounter a digit-based problem, identify which of these operations you need:

| Problem | Main operation |
|---|---|
| Count digits | Repeated division by 10 |
| Count odd digits | Extract using `% 10`, check parity |
| Count even digits | Extract using `% 10`, check parity |
| Sum of digits | Extract and add |
| Product of digits | Extract and multiply |
| Reverse a number | Extract and append |
| Palindrome number | Reverse and compare |
| Largest digit | Extract and maintain maximum |
| Smallest digit | Extract and maintain minimum |

## 10. Questions to Ask Yourself Before Solving Digit Problems

1. Do I need to extract individual digits? → `% 10`
2. Do I need to remove processed digits? → `/ 10`
3. Do I need to construct a new number? → `result * 10 + digit`
4. Do I need to maintain a sum, count, product, minimum or maximum?
5. What happens when the number contains zeroes?
6. Can the result exceed the integer range?
7. Are negative numbers allowed?

### Core Takeaway

The biggest learning from this problem is understanding how to construct a number mathematically.

`% 10` → Extract a digit.

`/ 10` → Remove a digit.

`result * 10 + digit` → Build a new number by appending a digit.

Once you understand these three operations, many basic number-manipulation DSA problems become variations of the same pattern.
 */
