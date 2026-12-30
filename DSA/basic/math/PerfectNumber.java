package basic.math;

public class PerfectNumber {

    public static boolean isPerfect(int n) {
        //list the divisor of the incoming number
        //except the original number, the divisor should add up to make the original number
        int sum =0;

        if (n <= 1) {
            return false;
        }
        for(int i =1; i<= n/2; i++){
            if(n % i == 0){
                sum = sum + i;
            }
        }
        return sum == n;

        }

    public static boolean isPerfectOptimised(int n) {

        if (n <= 1) {
            return false;
        }

        long sum = 1;

        for (int i = 2; i <= n / i; i++) {

            if (n % i == 0) {

                sum = sum + i;

                int pair = n / i;

                if (pair != i) {
                    sum = sum + pair;
                }
            }
        }

        return sum == n;
    }

    public static void main(String[] args) {

        System.out.println(isPerfectOptimised(28));
    }
}

/*
# 745. Check for Perfect Number

**Topic:** Basic Mathematics / Number Manipulation
**Difficulty:** Easy
**Core Patterns:** Divisibility, Accumulation, Divisor Pairs, Square Root Optimisation

---

## 1. Problem Understanding

Given an integer `n`, determine whether it is a perfect number.

A perfect number is a number whose proper divisors (all positive divisors excluding the number itself) add up to the original number.

### Examples

**Example 1:**

Input: `28`

Proper divisors: `1, 2, 4, 7, 14`

Sum:

`1 + 2 + 4 + 7 + 14 = 28`

Output: `true`

**Example 2:**

Input: `12`

Proper divisors: `1, 2, 3, 4, 6`

Sum:

`1 + 2 + 3 + 4 + 6 = 16`

Output: `false`

**Example 3:**

Input: `6`

Proper divisors: `1, 2, 3`

Sum:

`1 + 2 + 3 = 6`

Output: `true`

---

## 2. Intuition – How to Think

The first thing to understand is the definition:

**A perfect number is a number whose proper divisors add up to the number itself.**

Before writing code, identify the operations required.

### Step 1: Identify the divisors

A divisor is a number that divides another number without leaving a remainder.

We can identify divisors using the modulo operator.

```java
n % i == 0
```

For example, divisors of 28:

```text
28 % 1 = 0
28 % 2 = 0
28 % 3 = 1
28 % 4 = 0
28 % 5 = 3
28 % 6 = 4
28 % 7 = 0
```

### Step 2: Exclude the original number

The problem specifically asks for proper divisors.

For any positive integer greater than 1, no proper divisor can be greater than `n / 2`.

Therefore, we only need to iterate from 1 to `n / 2`.

### Step 3: Accumulate the divisors

Whenever a divisor is found, add it to a running sum.

```java
sum = sum + i;
```

### Step 4: Compare the sum with the original number

If the sum of proper divisors equals the original number, return `true`.

Otherwise, return `false`.

**Core intuition:**

Find all proper divisors, accumulate their values and compare the sum with the original number.

---

## 3. Logic Building – Questions to Ask Before Coding

1. How do I identify whether a number is a divisor?
   - Use `n % i == 0`.

2. Where should I start checking?
   - Start from 1 because 1 is a proper divisor of every positive integer greater than 1.

3. Where should I stop checking?
   - The straightforward approach checks until `n / 2`.

4. How do I accumulate the divisors?
   - Maintain a running sum.

5. How do I determine the final result?
   - Compare the accumulated sum with the original number.

6. Can I reduce the number of iterations?
   - Yes. Divisors come in pairs, so checking up to the square root is sufficient.

---

## 4. Important Edge Cases

| Input | Expected Output | Reason |
|---|---|---|
| `1` | `false` | No proper positive divisors |
| `2` | `false` | Proper divisor sum is 1 |
| `0` | `false` | Zero is not a perfect number |
| `6` | `true` | 1 + 2 + 3 = 6 |
| `12` | `false` | Divisor sum is 16 |
| `28` | `true` | 1 + 2 + 4 + 7 + 14 = 28 |
| `36` | `false` | Divisor sum is 55 |
| `496` | `true` | Proper divisor sum is 496 |
| Negative number | `false` | Not considered a perfect number |

---

## 5. Java Concepts to Remember

### A. Modulo Operator (%)

Checks whether a number divides another number without a remainder.

```java
28 % 4 = 0
28 % 5 = 3
```

If the remainder is zero, the number is a divisor.

### B. Integer Division (/)

Divides two integers and removes the decimal portion.

```java
28 / 2 = 14
```

### C. Accumulator Pattern

Maintain a variable to accumulate values that satisfy a condition.

```java
sum = sum + i;
```

### D. Divisor Pairing

An important mathematical observation:

If `i` divides `n`, then `n / i` is also a divisor.

Example:

```text
28 = 1 × 28
28 = 2 × 14
28 = 4 × 7
```

Divisors appear in pairs.

### E. Square Root Optimisation

Since divisors appear in pairs, we only need to check up to the square root of the number.

For example:

```text
√28 ≈ 5.29
```

Checking divisors up to 5 is sufficient to discover all divisor pairs.

For perfect squares, both divisors in a pair can be equal.

Example:

```text
36 = 6 × 6
```

In this case, add the divisor only once.

---

## 6. Approach 1 – Basic Solution

```java
public static boolean isPerfect(int n) {

    if (n <= 1) {
        return false;
    }

    int sum = 0;

    for (int i = 1; i <= n / 2; i++) {

        if (n % i == 0) {
            sum = sum + i;
        }
    }

    return sum == n;
}
```

### Complexity Analysis

- **Time Complexity: O(n)** – Checks potential divisors up to n/2.
- **Auxiliary Space Complexity: O(1)** – Only a fixed number of variables are used.

---

## 7. Approach 2 – Optimised Solution (Divisor Pairs)

```java
public static boolean isPerfect(int n) {

    if (n <= 1) {
        return false;
    }

    long sum = 1;

    for (int i = 2; i <= n / i; i++) {

        if (n % i == 0) {

            sum = sum + i;

            int pair = n / i;

            if (pair != i) {
                sum = sum + pair;
            }
        }
    }

    return sum == n;
}
```

### Why is this optimised?

Instead of checking every number up to `n / 2`, we identify divisor pairs.

Whenever a divisor is found, its corresponding divisor can be calculated using:

```java
int pair = n / i;
```

The condition:

```java
if (pair != i)
```

prevents adding the same divisor twice when the input is a perfect square.

The loop condition:

```java
i <= n / i
```

avoids multiplication overflow that could occur with `i * i <= n`.

### Complexity Analysis

- **Time Complexity: O(√n)** – Checks potential divisors only up to the square root.
- **Auxiliary Space Complexity: O(1)** – Uses a fixed number of variables.

---

## 8. Dry Run

Input: `n = 28`

### Approach 1: Basic Solution

| Iteration | Current i | 28 % i | Action | Running Sum |
|---|---:|---:|---|---:|
| 1 | 1 | 0 | Add 1 | 1 |
| 2 | 2 | 0 | Add 2 | 3 |
| 3 | 3 | 1 | Skip | 3 |
| 4 | 4 | 0 | Add 4 | 7 |
| 5 | 5 | 3 | Skip | 7 |
| 6 | 6 | 4 | Skip | 7 |
| 7 | 7 | 0 | Add 7 | 14 |
| 8 | 8 | 4 | Skip | 14 |
| 9 | 9 | 1 | Skip | 14 |
| 10 | 10 | 8 | Skip | 14 |
| 11 | 11 | 6 | Skip | 14 |
| 12 | 12 | 4 | Skip | 14 |
| 13 | 13 | 2 | Skip | 14 |
| 14 | 14 | 0 | Add 14 | 28 |

Final comparison:

```text
sum = 28
n   = 28

28 == 28
```

Output: `true`

### Approach 2: Optimised Solution

Initial values:

```text
n = 28
sum = 1
```

| Iteration | i | 28 % i | Pair (28 / i) | Running Sum |
|---|---:|---:|---:|---:|
| 1 | 2 | 0 | 14 | 17 |
| 2 | 3 | 1 | - | 17 |
| 3 | 4 | 0 | 7 | 28 |
| 4 | 5 | 3 | - | 28 |

The next iteration would be `i = 6`.

Since `6 > 28 / 6`, the loop stops.

Final sum = 28.

Output: `true`

---

## 9. Complexity Comparison

| Approach | Time Complexity | Space Complexity |
|---|---|---|
| Basic approach | O(n) | O(1) |
| Divisor pair optimisation | O(√n) | O(1) |

---

## 10. Quick Runbook – Interview Revision

When solving a perfect number problem:

1. Handle invalid inputs (`n <= 1`).
2. Initialise a variable to accumulate proper divisors.
3. Iterate through potential divisors.
4. Check divisibility using `%`.
5. Add valid divisors to the running sum.
6. Compare the sum with the original number.

For optimisation:

1. Recognise that divisors appear in pairs.
2. Iterate only up to the square root.
3. Calculate the paired divisor using `n / i`.
4. Avoid double-counting when both divisors are equal.
5. Compare the final sum with the original number.

**Remember:**

- `%` checks divisibility.
- `/` calculates the corresponding divisor.
- An accumulator maintains the divisor sum.
- Divisor pairs allow us to reduce O(n) to O(√n).

---

## 11. What We Learn From This Problem

This problem introduces an important mathematical optimisation.

| Pattern | Application |
|---|---|
| Divisibility | Identify proper divisors |
| Accumulator | Maintain the sum of divisors |
| Divisor Pairing | Identify two divisors together |
| Square Root Optimisation | Reduce unnecessary iterations |
| Edge Case Handling | Handle 0, 1 and negative numbers |

### Key Takeaway

The straightforward approach is to check every possible divisor.

However, understanding the mathematical relationship between divisor pairs allows us to reduce the search space significantly.

**Pattern Identified:** Divisibility + Accumulation + Divisor Pair Optimisation.

---

## 12. Similar Problems to Practise

| Problem | Concept to Practise |
|---|---|
| Check Prime Number | Divisibility and square root optimisation |
| Count All Divisors | Divisor pairing |
| Sum of All Divisors | Divisor accumulation |
| Perfect Square | Square root and mathematical properties |
| Armstrong Number | Digit extraction and accumulation |
| Strong Number | Digit extraction and factorial |
| Find GCD of Two Numbers | Divisibility and Euclidean algorithm |
| Check for Abundant Number | Sum of proper divisors |
| Check for Deficient Number | Sum of proper divisors |

---

## 13. Learning Reflection

**What I initially identified as unknown:**

- How to identify all divisors of an incoming number.
- How to exclude the original number.
- How to accumulate divisors and compare their sum.

**What I learned:**

- Used modulo to identify divisors.
- Used an accumulator to calculate the divisor sum.
- Understood why checking up to `n / 2` is sufficient.
- Learned that divisors appear in pairs.
- Understood how square-root optimisation reduces iterations.

**Problem-solving takeaway:**

Start with the simplest correct approach. Once the logic works, look for mathematical properties that can reduce unnecessary iterations.


 */