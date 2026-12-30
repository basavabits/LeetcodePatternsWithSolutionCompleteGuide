package basic.math;

public class ArmstrongNumber {

    public static boolean isArmstrong(int n) {

        //how to find a length of a given number
        //How to square the number with the custom number
        int count =0;
        int originalValue= n;
        int finalValue= n;
        int squaredSum=0;
        if(n==0){
//zero is armstrong value
           return true;
        }
        while(n>0){
            n = n/10;
            count++;
        }
        // now each sqauared number should be added with the next number
        while(originalValue>0){
            int lastDigit = originalValue%10;
           int squared = (int) Math.pow(lastDigit, count);
           squaredSum = squared +squaredSum;
           originalValue =originalValue/10;
        }
        if(squaredSum == finalValue){
            return true;
        }else {
            return false;
        }
    }

    public static void main(String[] args) {

        System.out.println(isArmstrong(153));
    }
}


/*
# 937. Check if the Number is Armstrong

**Topic:** Basic Mathematics / Number Manipulation
**Difficulty:** Easy
**Core Patterns:** Digit Extraction, Digit Counting, Accumulation, Exponentiation

---

## 1. Problem Understanding

Given an integer `n`, check whether it is an Armstrong number.

An Armstrong number is a number equal to the sum of its individual digits, where each digit is raised to the power of the total number of digits.

### Examples

**Example 1:**

Input: `153`

Number of digits = 3

`1³ + 5³ + 3³ = 1 + 125 + 27 = 153`

Output: `true`

**Example 2:**

Input: `123`

Number of digits = 3

`1³ + 2³ + 3³ = 1 + 8 + 27 = 36`

Output: `false`

**Example 3:**

Input: `0`

Number of digits = 1

`0¹ = 0`

Output: `true`

---

## 2. Intuition – How to Think

The first thing to understand is the definition:

**A number is Armstrong if the sum of each digit raised to the power of the total number of digits equals the original number.**

Before writing code, identify the individual operations required.

### Step 1: Find the number of digits

We already know that integer division by 10 removes the last digit.

Example:

```java
153 / 10 = 15
15 / 10  = 1
1 / 10   = 0
```

Therefore, repeatedly divide by 10 and count the iterations.

For 153, the digit count is 3.

### Step 2: Extract individual digits

Use modulo (`% 10`) to extract the last digit.

```java
153 % 10 = 3
15 % 10  = 5
1 % 10   = 1
```

### Step 3: Raise each digit to the power of the digit count

Since 153 has 3 digits:

```text
3³ = 27
5³ = 125
1³ = 1
```

Java provides `Math.pow(base, exponent)` to calculate powers.

Alternatively, use a loop to perform repeated multiplication.

### Step 4: Accumulate the results

Add every powered digit to a running sum.

```text
27 + 125 + 1 = 153
```

### Step 5: Compare with the original number

If the calculated sum equals the original number, it is an Armstrong number.

Otherwise, it is not.

**Core intuition:**

Break the number into individual digits, raise each digit to the power of the total digit count, accumulate the results and compare with the original number.

---

## 3. Logic Building – Questions to Ask Before Coding

1. How do I calculate the total number of digits?
   - Repeatedly divide by 10 and maintain a counter.

2. How do I extract an individual digit?
   - Use modulo (`n % 10`).

3. How do I raise a digit to a custom power?
   - Use `Math.pow()` or repeated multiplication.

4. How do I accumulate the results?
   - Maintain a running sum.

5. How do I preserve the original number?
   - Store it in a separate variable before modifying the input.

6. How do I determine the final result?
   - Compare the accumulated sum against the original number.

---

## 4. Important Edge Cases

| Input | Expected Output | Reason |
|---|---|---|
| `0` | `true` | Zero is an Armstrong number |
| `1` | `true` | Every single-digit number is Armstrong |
| `153` | `true` | 1³ + 5³ + 3³ = 153 |
| `370` | `true` | 3³ + 7³ + 0³ = 370 |
| `371` | `true` | 3³ + 7³ + 1³ = 371 |
| `407` | `true` | 4³ + 0³ + 7³ = 407 |
| `123` | `false` | Sum does not equal original |
| `10` | `false` | 1² + 0² = 1 |
| Negative number | `false` | Not considered an Armstrong number under the non-negative definition |

---

## 5. Java Concepts to Remember

### A. Modulo Operator (%)

Extracts the last digit.

```java
153 % 10 = 3
```

### B. Integer Division (/)

Removes the last digit.

```java
153 / 10 = 15
```

### C. Math.pow()

Java's built-in method to calculate powers.

```java
Math.pow(5, 3) = 125.0
```

Important:
- Returns a `double`.
- Casting to `int` can cause overflow or lose precision.
- For exact integer calculations, repeated multiplication with `long` is an alternative.

### D. Accumulator Pattern

Maintain a variable to accumulate the result of repeated operations.

```java
sum = sum + digitPower;
```

### E. Data Types and Integer Overflow

Java `int` range:

```text
-2147483648 to 2147483647
```

A digit raised to the power of 10 can exceed the `int` range.

Therefore, use `long` for intermediate powers and the accumulated sum.

---

## 6. Final Java Solution

```java
public static boolean isArmstrong(int n) {

    if (n < 0) {
        return false;
    }

    int originalNumber = n;
    int temp = n;
    int count = 0;
    long armstrongSum = 0;

    // Step 1: Count the digits
    do {
        temp = temp / 10;
        count++;
    } while (temp > 0);

    // Step 2: Extract digits and calculate their powers
    while (n > 0) {

        int lastDigit = n % 10;

        long digitPower = 1;

        // Calculate digit raised to the power of count
        for (int i = 0; i < count; i++) {
            digitPower *= lastDigit;
        }

        armstrongSum += digitPower;

        n = n / 10;
    }

    // Step 3: Compare with original number
    return armstrongSum == originalNumber;
}
```

---

## 7. Dry Run

Input: `153`

### Phase 1: Count the digits

| Iteration | Current Number | After Division | Count |
|---|---:|---:|---:|
| 1 | 153 | 15 | 1 |
| 2 | 15 | 1 | 2 |
| 3 | 1 | 0 | 3 |

Total digits = 3.

### Phase 2: Extract digits and calculate powers

| Iteration | Last Digit | Power | Calculated Value | Running Sum |
|---|---:|---:|---:|---:|
| 1 | 3 | 3 | 27 | 27 |
| 2 | 5 | 3 | 125 | 152 |
| 3 | 1 | 3 | 1 | 153 |

### Phase 3: Final comparison

```text
armstrongSum = 153
originalNumber = 153

153 == 153
```

Output: `true`

---

## 8. Complexity Analysis

Let `d` represent the number of digits.

- **Time Complexity: O(d²)**
  - Counting digits takes O(d).
  - Extracting digits takes O(d).
  - Calculating each digit's power takes O(d).
  - Since power calculation happens for every digit, total complexity is O(d²).

- **Auxiliary Space Complexity: O(1)**
  - Only a fixed number of variables are used.
  - No additional data structures are required.

---

## 9. Quick Runbook – Interview Revision

When solving an Armstrong number problem:

1. Preserve the original number.
2. Count the total number of digits.
3. Extract the last digit using `% 10`.
4. Raise the digit to the power of the digit count.
5. Add the result to a running sum.
6. Remove the last digit using `/ 10`.
7. Repeat until all digits are processed.
8. Compare the accumulated sum with the original number.

**Remember:**

- `% 10` extracts the last digit.
- `/ 10` removes the last digit.
- A counter tracks the number of digits.
- An accumulator maintains the powered digit sum.
- The original number must be preserved for comparison.

---

## 10. What We Learn From This Problem

This problem combines multiple fundamental DSA patterns:

| Pattern | Application |
|---|---|
| Digit Counting | Finding the number of digits |
| Digit Extraction | Extracting individual digits |
| Repeated Multiplication | Calculating custom powers |
| Accumulator | Maintaining the powered sum |
| Original Value Preservation | Comparing the final result |
| Edge Case Handling | Handling zero and negative inputs |

### Key Takeaway

A problem doesn't always require a completely new algorithm.

Sometimes the solution comes from identifying smaller operations, understanding them individually and combining them in the correct sequence.

**Pattern Identified:** Number Manipulation + Digit Extraction + Accumulation.

---

## 11. Similar Problems to Practise

| Problem | Concept to Practise |
|---|---|
| Count Number of Digits | Digit counting |
| Sum of Digits | Digit extraction and accumulation |
| Product of Digits | Digit extraction and multiplication |
| Largest Digit in a Number | Digit extraction and comparison |
| Reverse a Number | Digit extraction and reconstruction |
| Palindrome Number | Reverse and compare |
| Count Even and Odd Digits | Digit extraction and conditions |
| Strong Number | Digit extraction and factorial |
| Perfect Number | Divisors and accumulation |

---

## 12. Learning Reflection

**What I initially identified as unknown:**

- How to find the length of a number.
- How to calculate a digit raised to a custom power.
- How to accumulate each powered digit.

**What I learned:**

- Reused digit-counting logic from previous problems.
- Used `% 10` and `/ 10` to extract and remove digits.
- Discovered Java's `Math.pow()` method.
- Understood the importance of preserving the original number.
- Learned to consider numeric overflow when calculating powers.

**Problem-solving takeaway:**

Identifying what I don't know before coding helps break a problem into manageable pieces. Looking up a language feature to fill a specific knowledge gap is part of independent problem-solving.
 */