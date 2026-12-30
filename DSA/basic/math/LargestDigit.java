package basic.math;

public class LargestDigit {
    public static int largestDigit(int n) {

        int largestDigit = Integer.MIN_VALUE;
        if (n ==0){
            return 0;
        }

        while(n>0){
          int lastDigit = n%10;
            largestDigit = Math.max(largestDigit,lastDigit);
            n= n/10;
        }
        return largestDigit;

    }

    public static void main(String[] args) {

        System.out.println(largestDigit(2422));
    }
}


/*
# DSA: Find the Largest Digit in a Number

## 1. Problem Understanding

Given an integer `n`, find and return the largest digit present in that number.

Examples:

- `n = 25` → `5`
- `n = 99` → `9`
- `n = 12345` → `5`
- `n = 2468` → `8`
- `n = 0` → `0`
- `n = -583` → `8` (if negative inputs are allowed)

## 2. Intuition – How to Think

Ask yourself:

**How can I identify the largest digit without converting the number into a String or an array?**

We already know how to extract individual digits using modulo.

The approach:

1. Extract the last digit using `n % 10`.
2. Maintain a variable called `max` to store the largest digit encountered so far.
3. Compare the extracted digit with the current maximum.
4. Update the maximum if the extracted digit is greater.
5. Remove the last digit using `n / 10`.
6. Repeat until the number becomes zero.

**Important observation:**

We don't need to store all the digits.

We only need to remember the largest digit encountered so far.

This is called maintaining a running maximum.

## 3. Understand the Core Operation

We introduce a new concept:

```java
max = Math.max(max, digit);
```

`Math.max(a, b)` returns the greater of the two values.

Example:

```java
Math.max(5, 8) = 8
Math.max(8, 3) = 8
Math.max(8, 9) = 9
```

We continuously compare the extracted digit against the maximum found so far.

### Dry Run – n = 58329

Initially:

```java
int max = 0;
```

| Iteration | n | Extracted digit | Current max | New max |
|---|---:|---:|---:|---:|
| 1 | 58329 | 9 | 0 | 9 |
| 2 | 5832 | 2 | 9 | 9 |
| 3 | 583 | 3 | 9 | 9 |
| 4 | 58 | 8 | 9 | 9 |
| 5 | 5 | 5 | 9 | 9 |

Output: `9`

## 4. Final Java Solution

```java
public static int largestDigit(int n) {

    long num = Math.abs((long) n);

    int max = 0;

    while (num > 0) {

        // Extract the last digit
        int digit = (int) (num % 10);

        // Maintain the largest digit
        max = Math.max(max, digit);

        // Remove the last digit
        num = num / 10;
    }

    return max;
}
```

### Why initialize max = 0?

Every decimal digit is between 0 and 9.

Therefore, zero is a valid starting maximum.

Even if the input itself is zero, the answer is zero.

We don't need `Integer.MIN_VALUE` here.

## 5. Number Manipulation – Operations Used

| Operation | Purpose |
|---|---|
| `n % 10` | Extract last digit |
| `n / 10` | Remove last digit |
| `Math.max(a, b)` | Find the greater value |
| `Math.min(a, b)` | Find the smaller value |
| `Math.abs(n)` | Get absolute value |
| `(long) n` | Convert int into long |

Important Java detail:

```java
long num = Math.abs((long) n);
```

Convert to `long` before applying `Math.abs()` to handle `Integer.MIN_VALUE`.

## 6. Edge Cases to Remember

| Input | Expected output | Reason |
|---|---:|---|
| 0 | 0 | Zero itself is the largest digit |
| 5 | 5 | Single digit |
| 99 | 9 | Repeated digits |
| 12345 | 5 | Largest digit is 5 |
| 9876 | 9 | Largest digit is 9 |
| 1111 | 1 | All digits are identical |
| 10001 | 1 | Zeroes must be considered |
| -583 | 8 | Ignore negative sign |
| -2147483648 | 8 | Integer minimum edge case |

## 7. Complexity Analysis

Let `d` represent the number of digits.

- Time Complexity: O(log₁₀ |n|) – we process every digit exactly once.
- Space Complexity: O(1) – we only maintain a few variables.

## 8. Reusable DSA Pattern – Maintaining a Running Maximum

This problem introduces a reusable concept beyond digit manipulation.

**Running Maximum:**

Maintain a variable that stores the largest value encountered so far.

```java
max = Math.max(max, currentValue);
```

This pattern is useful in:

| Problem | What you maintain |
|---|---|
| Largest digit | Maximum digit |
| Smallest digit | Minimum digit |
| Largest array element | Maximum element |
| Smallest array element | Minimum element |
| Maximum temperature | Maximum temperature encountered |
| Maximum profit | Maximum profit encountered |

### Related pattern – Running Minimum

Instead of:

```java
max = Math.max(max, digit);
```

Use:

```java
min = Math.min(min, digit);
```

This gives you the smallest digit in a number.

## 9. Questions to Ask Yourself Before Solving

1. Do I need to extract individual digits? → `% 10`
2. Do I need to remove processed digits? → `/ 10`
3. Do I need to maintain a maximum or minimum?
4. Can I initialize the maximum to zero?
5. Are negative numbers allowed?
6. Can `Math.abs()` cause integer overflow?
7. Do I need to store all digits, or can I maintain just one running result?

## 10. Core Takeaway

This problem introduces the concept of maintaining a running maximum.

You don't need to remember every digit you encounter.

You only need to remember the best result so far.

`% 10` → Extract.

`/ 10` → Remove.

`Math.max()` → Maintain the largest value.

This is a pattern you will encounter frequently in array problems, sliding-window problems and other DSA topics.
 */