package basic.math;

public class PrimeNumber {

    public static boolean isPrime(int n) {

        if(n<=1){
            return false;
        }
        if (n == 2) {
            return true;
        }
        if(n%2==0){
            return false;
        }

        for(int i =3 ; i<= n/i; i+=2){
            if(n%i==0){
                return false;
            }
        }
        return true;

    }
    public static void main(String[] args) {

        System.out.println(isPrime(7));

    }
}

/*
# 779. Check for Prime Number

**Topic:** Basic Mathematics / Number Manipulation
**Difficulty:** Easy
**Core Patterns:** Divisibility, Factor Pairs, Square Root Optimisation

---

## 1. Problem Understanding

Given an integer `n`, determine whether it is a prime number.

A prime number is a number greater than 1 that has exactly two positive divisors: 1 and itself.

### Examples

| Input | Output | Explanation |
|---|---|---|
| `2` | `true` | Divisible only by 1 and 2 |
| `7` | `true` | Divisible only by 1 and 7 |
| `9` | `false` | Divisible by 1, 3 and 9 |
| `15` | `false` | Divisible by 1, 3, 5 and 15 |
| `1` | `false` | Has only one positive divisor |
| `0` | `false` | Not a prime number |
| `-7` | `false` | Negative numbers are not prime |

---

## 2. Intuition – How to Think

The first thing to understand is the definition:

**A prime number has exactly two positive divisors: 1 and itself.**

To identify a prime number:

1. Check whether the number is greater than 1.
2. Identify whether any number other than 1 and itself divides it.
3. If another divisor exists, it is not prime.
4. If no other divisor exists, it is prime.

### Step 1: Understand divisibility

Use modulo (`%`) to identify whether a number divides another number completely.

```java
n % i == 0
```

Example:

```text
15 % 2 = 1
15 % 3 = 0
15 % 4 = 3
```

Since 3 divides 15, it is not prime.

### Step 2: Understand divisor pairs

Divisors always come in pairs.

For example:

```text
36 = 1 × 36
36 = 2 × 18
36 = 3 × 12
36 = 4 × 9
36 = 6 × 6
```

If `i` divides `n`, its corresponding divisor is `n / i`.

### Step 3: Apply square-root optimisation

Since divisors come in pairs, we only need to check potential divisors up to the square root of the number.

Why?

For every divisor pair, at least one divisor must be less than or equal to the square root.

Once we cross the square root, we are only discovering the other side of pairs that could already have been identified.

Therefore, checking beyond the square root is unnecessary.

### Step 4: Eliminate even numbers

2 is the only even prime number.

Every other even number is divisible by 2 and therefore cannot be prime.

After handling 2, we can skip all even numbers and check only odd candidates.

---

## 3. Logic Building – Questions to Ask Before Coding

1. Is the input greater than 1?
   - Numbers less than or equal to 1 are not prime.

2. Is the input equal to 2?
   - Return true because 2 is the only even prime.

3. Is the input divisible by 2?
   - If yes, return false.

4. Do I need to check every number up to n?
   - No. Divisor pairs allow us to stop at the square root.

5. How do I check whether another divisor exists?
   - Use `n % i == 0`.

6. What should I return if no divisor is found?
   - Return true because the number is prime.

---

## 4. Important Edge Cases

| Input | Expected Output | Reason |
|---|---|---|
| `-7` | `false` | Negative number |
| `0` | `false` | Not prime |
| `1` | `false` | Not prime |
| `2` | `true` | Only even prime |
| `3` | `true` | Prime |
| `4` | `false` | Divisible by 2 |
| `9` | `false` | Divisible by 3 |
| `25` | `false` | Divisible by 5 |
| `29` | `true` | Prime |
| `49` | `false` | Divisible by 7 |

---

## 5. Java Concepts to Remember

### A. Modulo Operator (%)

Checks whether a number divides another number without a remainder.

```java
15 % 3 = 0
15 % 4 = 3
```

### B. Divisor Pairs

If `i` divides `n`, then `n / i` is also a divisor.

```java
35 = 5 × 7
```

### C. Square Root Optimisation

Instead of checking every number up to `n`, check only up to its square root.

Mathematical relationship:

`i <= √n`

Equivalent integer-safe loop condition for positive `n`:

```java
i <= n / i
```

This avoids potential multiplication overflow from `i * i <= n`.

### D. Skipping Even Numbers

After checking whether the number is 2 or divisible by 2, only odd divisors need to be checked.

```java
i += 2;
```

---

## 6. Final Java Solution

```java
public static boolean isPrime(int n) {

    if (n <= 1) {
        return false;
    }

    if (n == 2) {
        return true;
    }

    if (n % 2 == 0) {
        return false;
    }

    for (int i = 3; i <= n / i; i += 2) {

        if (n % i == 0) {
            return false;
        }
    }

    return true;
}
```

---

## 7. Dry Run

Input: `n = 37`

### Step 1: Handle special conditions

- 37 is greater than 1.
- 37 is not equal to 2.
- 37 is not divisible by 2.

### Step 2: Find the square-root boundary

`√37 ≈ 6.08`

We only need to check odd divisors up to this boundary.

### Step 3: Check divisibility

| Iteration | i | 37 % i | Result |
|---|---:|---:|---|
| 1 | 3 | 1 | Not divisible |
| 2 | 5 | 2 | Not divisible |

Next candidate is 7.

Since `7 > 37 / 7`, the loop stops.

No divisor was found.

Output: `true`

### Another Example: n = 35

`√35 ≈ 5.91`

| Iteration | i | 35 % i | Result |
|---|---:|---:|---|
| 1 | 3 | 2 | Not divisible |
| 2 | 5 | 0 | Divisible |

A divisor other than 1 and 35 was found.

Output: `false`

---

## 8. Complexity Analysis

| Approach | Time Complexity | Auxiliary Space |
|---|---|---|
| Check divisors up to n | O(n) | O(1) |
| Check divisors up to √n | O(√n) | O(1) |
| Check only odd divisors up to √n | O(√n) | O(1) |

The optimised approach significantly reduces the number of iterations by using divisor pairs.

---

## 9. Quick Runbook – Interview Revision

When solving a prime number problem:

1. Handle numbers less than or equal to 1.
2. Handle 2 separately.
3. Eliminate all other even numbers.
4. Iterate through odd candidates starting from 3.
5. Stop when `i > n / i`.
6. If any divisor is found, return false.
7. If the loop completes without finding a divisor, return true.

**Remember:**

- `%` checks divisibility.
- Divisors come in pairs.
- Checking up to the square root is sufficient.
- 2 is the only even prime.
- No additional divisor means the number is prime.

---

## 10. What We Learn From This Problem

| Pattern | Application |
|---|---|
| Divisibility | Identify whether a number divides another |
| Factor Pairs | Understand relationships between divisors |
| Square Root Optimisation | Reduce unnecessary iterations |
| Early Return | Stop immediately when a divisor is found |
| Edge Case Handling | Handle 0, 1, 2 and negative numbers |

### Key Takeaway

The most important learning is understanding why we only need to check potential divisors up to the square root.

Every divisor has a corresponding pair. Once we cross the square root, we are only checking the other side of pairs that could already have been identified.

**Pattern Identified:** Divisibility + Factor Pairs + Square Root Optimisation.

---

## 11. Similar Problems to Practise

| Problem | Concept to Practise |
|---|---|
| Check for Perfect Number | Divisibility and divisor accumulation |
| Count All Divisors | Divisor pairing |
| Sum of All Divisors | Divisor accumulation |
| Check Perfect Square | Square root and mathematical properties |
| Find GCD of Two Numbers | Euclidean algorithm |
| Check for Abundant Number | Proper divisor sum |
| Check for Deficient Number | Proper divisor sum |

---

## 12. Learning Reflection

**What I initially understood:**

- A prime number should be divisible only by 1 and itself.
- Divisor pairs can help eliminate unnecessary checks.
- 2 is the only even prime number.

**What I needed to understand better:**

- Why checking up to the square root is sufficient.
- How divisor pairs are related to the square-root boundary.
- Why checking beyond the square root is unnecessary.

**What I learned:**

- Every divisor has a corresponding divisor pair.
- At least one divisor in every pair must be less than or equal to the square root.
- We can reduce O(n) to O(√n).
- We can skip even candidates after checking divisibility by 2.

**Problem-solving takeaway:**

Don't just memorise the square-root condition. Understand how factor pairs behave around the square-root boundary.
 */