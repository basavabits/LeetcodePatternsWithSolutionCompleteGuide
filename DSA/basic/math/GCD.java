package basic.math;

public class GCD {
    //The Greatest Common Divisor (GCD) of two integers is the largest positive integer that divides both of the integers.
   /*
   Divisors of n1 = 1, 2, 4, Divisors of n2 = 1, 2, 3, 6
   Greatest Common divisor = 2.
    */

    public static int gcdOfTwoNumbers(int n1, int n2) {
        //find out the divisors of each numbers with the optmised version of finding the divisors
        // once you get the set of both, get the common divisor and compare the highest common divior in the set of common numbers u get
        // more optimised version and thinking is only get the numbers which are divisors for both th enumbers and update the max every time to get the GCD
        int limit = Math.max(n1, n2);
        int max = 0;

        for (int i = 1; i <= limit / i; i++) {

            if (limit % i == 0) {

                if (n1 % i == 0 && n2 % i == 0) {
                    max = Math.max(max, i);
                }
                int pair = limit / i;

                if (n1 % pair == 0 && n2 % pair == 0) {
                    max = Math.max(max, pair);
                }
            }
        }
        return max;

    }

    public static void main(String[] args) {

        System.out.println(gcdOfTwoNumbers(4, 6));

    }
}

/*


# 693. GCD of Two Numbers

## 1. Problem Understanding

Given two integers `n1` and `n2`, find their Greatest Common Divisor (GCD).

GCD is the largest positive integer that divides both numbers without leaving a remainder.

**Example:**

```text
Input: n1 = 12, n2 = 18
Output: 6

Divisors of 12: 1, 2, 3, 4, 6, 12
Divisors of 18: 1, 2, 3, 6, 9, 18

Common divisors: 1, 2, 3, 6
GCD = 6
```

## 2. Initial Intuition and Logic Building

My initial thought was:

1. Find the divisors of both numbers.
2. Identify the common divisors.
3. Return the largest common divisor.

I also considered optimising the divisor search using the square-root approach.

### Important observations

**Observation 1: GCD cannot be greater than the smaller input.**

If a number divides both inputs, it cannot be greater than either input.

Therefore:

```java
int limit = Math.min(n1, n2);
```

**Observation 2: Divisors occur in pairs.**

For a number `n`, if `i` divides `n`, then `n / i` is also a divisor.

Example:

```text
12:

1 × 12
2 × 6
3 × 4
```

Checking divisors only up to the square root can discover all divisor pairs, but we must check both members of each pair.

## 3. Approach 1 — Brute Force

Check every possible divisor from 1 to the smaller input.

```java
public static int gcdOfTwoNumbers(int n1, int n2) {
    int limit = Math.min(n1, n2);
    int max = 0;

    for (int i = 1; i <= limit; i++) {
        if (n1 % i == 0 && n2 % i == 0) {
            max = Math.max(max, i);
        }
    }

    return max;
}
```

**Logic:**

- Iterate through all possible divisors.
- Check whether the divisor divides both numbers.
- If it does, update the maximum.
- Return the largest common divisor.

**Complexity:**

- Time: O(min(n1, n2))
- Space: O(1)

## 4. Approach 2 — Optimised Divisor Pairs

Instead of checking every divisor, iterate only up to the square root of the smaller input.

For every divisor `i`, check its paired divisor `limit / i` as well.

```java
public static int gcdOfTwoNumbers(int n1, int n2) {
    int limit = Math.min(n1, n2);
    int max = 0;

    for (int i = 1; i <= limit / i; i++) {
        if (limit % i == 0) {

            if (n1 % i == 0 && n2 % i == 0) {
                max = Math.max(max, i);
            }

            int pair = limit / i;

            if (n1 % pair == 0 && n2 % pair == 0) {
                max = Math.max(max, pair);
            }
        }
    }

    return max;
}
```

**Why check both divisors?**

For 12 and 18:

- `i = 2` is a common divisor.
- Its paired divisor in 12 is `12 / 2 = 6`.
- 6 also divides 18.
- Therefore, 6 must be considered.

We cannot assume that every paired divisor of the smaller number divides the other number. We must verify it.

**Complexity:**

- Time: O(√min(n1, n2))
- Space: O(1)

## 5. Approach 3 — Euclidean Algorithm (Preferred)

The Euclidean algorithm uses this mathematical property:

```text
GCD(a, b) = GCD(b, a % b)
```

The GCD remains unchanged when we replace the larger number with the remainder obtained by dividing it by the smaller number.

### Why does this work?

Suppose a number `d` divides both `a` and `b`.

Then:

```text
a = q × b + r
```

Since `d` divides `a` and `b`, it must also divide:

```text
r = a - q × b
```

Therefore, the common divisors of `a` and `b` are the same as the common divisors of `b` and `r`.

This allows us to reduce the problem repeatedly.

### Java Solution

```java
public static int gcdOfTwoNumbers(int n1, int n2) {
    while (n2 != 0) {
        int remainder = n1 % n2;
        n1 = n2;
        n2 = remainder;
    }

    return n1;
}
```

### Dry Run

Input:

```text
n1 = 18
n2 = 12
```

| Iteration | n1 | n2 | Remainder |
|---|---:|---:|---:|
| 1 | 18 | 12 | 6 |
| 2 | 12 | 6 | 0 |

When `n2` becomes zero, stop.

Return `n1 = 6`.

Output:

```text
6
```

### Another Dry Run

Input:

```text
n1 = 48
n2 = 18
```

| Iteration | n1 | n2 | Remainder |
|---|---:|---:|---:|
| 1 | 48 | 18 | 12 |
| 2 | 18 | 12 | 6 |
| 3 | 12 | 6 | 0 |

Output:

```text
6
```

### Complexity

- Time: O(log(min(n1, n2)))
- Space: O(1)

The Euclidean algorithm is significantly more efficient than enumerating divisors for large numbers.

## 6. Important Java Concepts

### Math.min()

Returns the smaller of two numbers.

```java
int limit = Math.min(12, 18); // 12
```

### Modulus operator (%)

Returns the remainder after division.

```java
18 % 12 = 6
12 % 6 = 0
```

A remainder of zero means the divisor divides the number exactly.

### Integer division (/)

Returns the integer quotient when both operands are integers.

```java
12 / 2 = 6
```

### Math.max()

Returns the larger of two values.

```java
max = Math.max(max, i);
```

Useful when comparing and updating the largest common divisor.

## 7. Edge Cases

| Input | Expected GCD |
|---|---:|
| 12, 18 | 6 |
| 7, 13 | 1 |
| 10, 10 | 10 |
| 24, 8 | 8 |
| 1, 15 | 1 |
| 0, 12 | 12 |

For a conventional mathematical implementation, GCD uses absolute values so the result is non-negative. Usually, GCD(0, 0) is defined as 0 by programming conventions.

The above Java implementation assumes non-negative inputs. If negative inputs are allowed, handle signs and the `Integer.MIN_VALUE` overflow case using `long`.

## 8. Quick Revision / Interview Runbook

When asked to find GCD:

1. Understand that GCD is the largest common divisor.
2. Remember that GCD cannot exceed the smaller input.
3. Brute force: check all divisors up to the smaller input.
4. Divisor-pair optimisation: check up to square root and verify both pair members.
5. Best approach: Euclidean algorithm.
6. Remember the formula:

   `GCD(a, b) = GCD(b, a % b)`

7. Stop when the second number becomes zero.
8. Return the first number.

## 9. What I Learned

- The smaller input determines the maximum possible GCD.
- Divisors occur in pairs.
- Square-root optimisation requires checking both members of a divisor pair.
- A paired divisor of one number is not automatically a common divisor.
- Euclidean algorithm avoids enumerating divisors entirely.
- Repeated remainder operations preserve the GCD.
- A zero remainder indicates that the previous divisor is the GCD.

## 10. Similar Problems to Practise

1. LCM of Two Numbers.
2. GCD of an Array.
3. Find the LCM and GCD of Two Numbers.
4. Check whether Two Numbers Are Coprime.
5. Find GCD of Multiple Numbers.

## 11. Learning Reflection

**What I initially knew:**

- GCD means finding the largest common divisor.
- Divisor pairs can reduce the search range.
- I could check whether a number divides both inputs using `%`.

**What I initially struggled with:**

- Determining the correct search boundary.
- Understanding why checking only up to square root could miss the larger divisor.
- Understanding how to account for the paired divisor.

**What I learned:**

- Use the smaller input as the boundary.
- Check both members of each divisor pair when using square-root optimisation.
- The Euclidean algorithm uses a mathematical property to reduce the problem without enumerating divisors.

**Key takeaway:**

Instead of always searching through all possible answers, look for a mathematical relationship that allows the problem to become smaller at every step.


 */