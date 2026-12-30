package basic.math;

public class PalindromeNumber {

    public static  boolean isPalindrome(int n) {
        int reverse = 0;

        int originalNumber = n;
        while(n > 0){
            int lastDigit = n%10;
            reverse = reverse *10 + lastDigit;
            n = n/10;
        }
        return originalNumber == reverse;

    }

    public static void main(String[] args) {
        System.out.println(isPalindrome(11211));
    }
}


/*
# DSA: 211. Palindrome Number

## 1. Problem Understanding

Given an integer `n`, determine whether it reads the same from left to right and right to left.

Examples:

- `121` → true
- `123` → false
- `1221` → true
- `12321` → true
- `120` → false
- `0` → true
- `-121` → false

## 2. Intuition – How to Think

Ask yourself:

**How can I determine whether a number reads the same in both directions?**

A number is a palindrome if its original form and reversed form are identical.

For example:

```text
Original number:  12321
Reversed number:  12321

Both are equal → Palindrome
```

We already know how to reverse a number using digit manipulation.

Therefore, the simplest approach is:

1. Store the original number.
2. Reverse the number using digit extraction.
3. Compare the original number with the reversed number.
4. If both are equal, return true; otherwise, return false.

**Important observation:** We must preserve the original number because we modify `n` while extracting its digits.

## 3. Approach 1 – Reverse the Entire Number

### Java Code

```java
public static boolean isPalindrome(int n) {

    int originalNumber = n;
    int reverse = 0;

    while (n > 0) {

        // Extract last digit
        int lastDigit = n % 10;

        // Append digit to reversed number
        reverse = reverse * 10 + lastDigit;

        // Remove last digit
        n = n / 10;
    }

    return originalNumber == reverse;
}
```

For production-safe handling of the entire `int` range, use a `long` for `reverse` to prevent overflow.

### Dry Run – n = 12321

| Iteration | n | Extracted digit | reverse |
|---|---:|---:|---:|
| 1 | 12321 | 1 | 1 |
| 2 | 1232 | 2 | 12 |
| 3 | 123 | 3 | 123 |
| 4 | 12 | 2 | 1232 |
| 5 | 1 | 1 | 12321 |

Comparison:

```java
originalNumber == reverse

12321 == 12321

true
```

## 4. Approach 2 – Reverse Only Half the Number

### Intuition

Do we really need to reverse the entire number?

No.

A palindrome has matching digits on both sides.

For example:

```text
Original:  1221

Left half:  12
Right half: 21

Reverse right half: 12

Both halves match!
```

We can stop processing once we have extracted approximately half the digits.

### How to identify when to stop?

We maintain two variables:

- `n` – The remaining original number.
- `reversedHalf` – The reversed digits extracted so far.

Initially:

```java
int reversedHalf = 0;
```

Continue while:

```java
while (n > reversedHalf)
```

Once the reversed half becomes greater than or equal to the remaining original half, we have processed enough digits.

### Java Code

```java
public static boolean isPalindrome(int n) {

    if (n < 0 || (n % 10 == 0 && n != 0)) {
        return false;
    }

    int reversedHalf = 0;

    while (n > reversedHalf) {

        int lastDigit = n % 10;

        reversedHalf = reversedHalf * 10 + lastDigit;

        n = n / 10;
    }

    return n == reversedHalf || n == reversedHalf / 10;
}
```

### Why do we need two conditions?

```java
n == reversedHalf
```

This handles numbers with an even number of digits.

Example: `1221`

```text
n = 12
reversedHalf = 12

12 == 12 → true
```

The second condition:

```java
n == reversedHalf / 10
```

Handles numbers with an odd number of digits.

Example: `12321`

```text
n = 12
reversedHalf = 123

123 / 10 = 12

12 == 12 → true
```

Why divide by 10?

Because the middle digit doesn't affect whether a number is a palindrome.

## 5. Important Edge Cases

| Input | Expected | Reason |
|---|---|---|
| 0 | true | Zero is a palindrome |
| 1 | true | Single digit |
| 11 | true | Same in both directions |
| 121 | true | Palindrome |
| 123 | false | Reversed number differs |
| 100 | false | Ends in zero |
| 1221 | true | Even number of digits |
| 12321 | true | Odd number of digits |
| -121 | false | Negative numbers are not palindromes |

### Important observation: Numbers ending in zero

Any non-zero number ending in zero cannot be a palindrome.

Example:

```text
120 → 021
```

The leading zero disappears when represented as an integer, so it cannot equal the original number.

That's why we can reject such numbers immediately:

```java
if (n % 10 == 0 && n != 0) {
    return false;
}
```

## 6. Complexity Analysis

Let `d` represent the number of digits.

| Approach | Time Complexity | Space Complexity |
|---|---|---|
| Reverse entire number | O(log₁₀ n) | O(1) |
| Reverse half the number | O(log₁₀ n) | O(1) |

Both have the same asymptotic complexity, but half-reversal performs fewer iterations.

## 7. Number Manipulation – Concepts Used

| Operation | Purpose |
|---|---|
| `n % 10` | Extract last digit |
| `n / 10` | Remove last digit |
| `reverse * 10 + digit` | Append digit |
| `original == reverse` | Compare original and reversed numbers |
| `n < 0` | Check negative number |
| `n % 10 == 0` | Check whether number ends in zero |

## 8. Reusable DSA Pattern – Digit Manipulation

The following problems share the same underlying operations:

| Problem | Main logic |
|---|---|
| Count digits | Repeated division by 10 |
| Count odd digits | Extract and check parity |
| Count even digits | Extract and check parity |
| Sum of digits | Extract and add |
| Reverse a number | Extract and append |
| Palindrome number | Reverse and compare |
| Largest digit | Extract and maintain maximum |
| Smallest digit | Extract and maintain minimum |

## 9. Questions to Ask Yourself Before Solving

1. Do I need to preserve the original number?
2. Can I extract digits using `% 10`?
3. Can I remove digits using `/ 10`?
4. Do I need to construct another number?
5. Can I avoid processing all digits?
6. What happens with negative numbers?
7. What happens when the number ends in zero?
8. Can integer overflow occur?

## 10. Core Takeaway

The important learning from this problem is that **sometimes we don't need to process the entire input to solve a problem.**

Your first approach reverses the entire number.

Your optimized approach recognizes that a palindrome only requires matching halves.

This introduces an important DSA habit:

Before implementing a solution, ask yourself:

**Can I solve this problem by processing only the necessary portion of the input?**

That question will become increasingly useful as you move towards more advanced DSA problems.
 */