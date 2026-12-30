package basic.array;

public class CountOddInArray {
    public static int countOdd(int[] arr) {
        //just iterate and check if the reminder is 1 or 0 by divisor of 2 and then count when the loop encounters odd
        int n = arr.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 != 0) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countOdd(new int[]{1, 7, 2, 3, 5, 6}));
    }
}

/*
# 873. Count of Odd Numbers in Array

## 1. Problem Understanding

Given an integer array of size `n`, return the count of elements that are odd.

**Example**

```text
Input:  arr = [1, 2, 3, 4, 5]
Output: 3

Explanation:
Odd numbers are 1, 3 and 5.
Total count = 3
```

## 2. Intuition and Logic Building

We need to inspect every element and determine whether it is odd or even.

1. Initialise a counter to `0`.
2. Traverse the array.
3. Check whether the current element is odd.
4. If it is odd, increment the counter.
5. Return the counter after traversing the entire array.

### How do we identify an odd number?

An integer is odd when it is not completely divisible by `2`.

```java
value % 2 != 0
```

Examples:

| Number | Remainder (`% 2`) | Result |
|---:|---:|---|
| 1 | 1 | Odd |
| 2 | 0 | Even |
| 3 | 1 | Odd |
| 4 | 0 | Even |
| -3 | -1 | Odd |
| -4 | 0 | Even |

**Important Java observation:**

Use `!= 0`, not `== 1`.

In Java, the remainder of a negative odd number can be `-1`, not `1`. Therefore, `value % 2 != 0` correctly handles both positive and negative odd numbers.

## 3. Java Concepts Learned

### Counter variable

```java
int count = 0;
count++;
```

A counter tracks how many times a particular condition is satisfied.

Here, we increment it only when an odd number is encountered.

### Modulus / Remainder operator

```java
value % 2
```

Returns the remainder after division by 2.

- Remainder `0` means even.
- Non-zero remainder means odd.

### Array length

```java
arr.length
```

Java arrays expose their size through the `length` property.

We don't need to pass `n` separately when the entire array is being processed. Deriving it from `arr.length` avoids redundant information.

### Enhanced for loop

```java
for (int value : arr)
```

When we only need the elements and not their indexes, an enhanced for loop makes the code simpler.

## 4. Java Solution

### Recommended solution

```java
public static int countOdd(int[] arr) {
    int count = 0;

    for (int value : arr) {
        if (value % 2 != 0) {
            count++;
        }
    }

    return count;
}
```

### Alternative — Indexed loop

```java
public static int countOdd(int[] arr) {
    int count = 0;

    for (int i = 0; i < arr.length; i++) {
        if (arr[i] % 2 != 0) {
            count++;
        }
    }

    return count;
}
```

Both approaches have the same time and auxiliary space complexity.

## 5. Dry Run

Input:

```text
arr = [1, 2, 3, 4, 5]
```

| Iteration | Element | Element % 2 | Odd? | Count |
|---|---:|---:|---|---:|
| 1 | 1 | 1 | Yes | 1 |
| 2 | 2 | 0 | No | 1 |
| 3 | 3 | 1 | Yes | 2 |
| 4 | 4 | 0 | No | 2 |
| 5 | 5 | 1 | Yes | 3 |

Final output: `3`

## 6. Edge Cases

| Input | Expected output |
|---|---:|
| `[1, 2, 3]` | 2 |
| `[2, 4, 6]` | 0 |
| `[1, 3, 5]` | 3 |
| `[-1, -2, -3]` | 2 |
| `[0, 0, 2]` | 0 |
| `[7]` | 1 |
| `[]` | 0 |

## 7. Complexity Analysis

Let `n` be the number of elements.

**Time Complexity: O(n)**

Every element must be inspected to determine whether it is odd.

For an arbitrary array, we cannot safely skip an element because it could contain an odd number.

**Auxiliary Space Complexity: O(1)**

Only one counter variable is maintained. No additional data structure is required.

## 8. Can We Optimise Further?

The solution is already asymptotically optimal.

- We must inspect all `n` elements.
- Each element requires a constant-time remainder check.
- The counter uses constant extra space.

There is no general algorithm that can determine the exact count without examining every element of an arbitrary array.

## 9. Quick Revision — Interview Runbook

1. Initialise `count = 0`.
2. Traverse the array.
3. Check `value % 2 != 0`.
4. Increment the counter when the condition is true.
5. Return the count.

**Pattern identified:** Array Traversal + Conditional Counting.

## 10. Similar Problems to Practise

- Count even numbers in an array.
- Count positive and negative numbers.
- Count zeros in an array.
- Count numbers divisible by a given number.
- Count numbers satisfying multiple conditions.
- Find the sum of all odd numbers.

## 11. Learning Reflection

**What I already understood:**
- Array traversal.
- Using the modulus operator to identify odd and even numbers.
- Maintaining a counter when a condition is satisfied.

**What this problem reinforced:**
- Array length can be derived directly from `arr.length`.
- Enhanced for loops are useful when indexes are unnecessary.
- Every element needs to be checked when the answer depends on all elements.
- Java's remainder behaviour for negative numbers requires using `!= 0` instead of `== 1`.

**Key takeaway:**

This problem reinforces the combination of two fundamental patterns:

1. Traverse every element.
2. Apply a condition and count the elements satisfying it.
 */