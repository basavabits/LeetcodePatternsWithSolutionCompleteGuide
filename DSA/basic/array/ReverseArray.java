package basic.array;

import java.util.Arrays;

public class ReverseArray {

    public static void reverse(int[] arr) {
        int end = arr.length-1;

        for(int start=0;start<end;start++){
            int temp = arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            end--;
        }


        // using while loop
        int start =0;
        /*
        while(start<end){
            int temp = arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
         */
    }

    public static void main(String[] args) {

        int[] arr= {10,20,30,40,50,60};
        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }
}


/*
# 741. Reverse an Array

## 1. Problem Understanding

Given an array, reverse its elements in place.

The original array must be modified without creating another array.

**Constraint:** O(1) extra space.

### Example

```text
Input:  [10, 20, 30, 40, 50]
Output: [50, 40, 30, 20, 10]
```

## 2. Intuition and Logic Building

Observe how the positions change:

- First element moves to the last position.
- Last element moves to the first position.
- Second element moves to the second-last position.
- Second-last element moves to the second position.

Instead of creating another array, we can exchange the values directly inside the original array.

### Two-pointer approach

Maintain two indexes:

- `start`: points to the first element.
- `end`: points to the last element.

Swap their values and move both pointers towards the centre.

Continue until the pointers meet or cross.

## 3. Java Concepts Learned

### 1. Swapping two array elements

To exchange two values, use a temporary variable.

```java
int temp = arr[start];
arr[start] = arr[end];
arr[end] = temp;
```

Why do we need `temp`?

Suppose:

```text
arr[start] = 10
arr[end]   = 50
```

If we directly write:

```java
arr[start] = arr[end];
arr[end] = arr[start];
```

After the first statement, both positions contain 50. The original 10 is lost.

The temporary variable preserves the original value.

### 2. Two-pointer technique

```java
int start = 0;
int end = arr.length - 1;
```

Both pointers move towards each other.

```java
start++;
end--;
```

Each iteration completes one swap.

### 3. Understanding the stopping condition

```java
start < end
```

Why?

- If `start < end`, two different positions remain to be swapped.
- If `start == end`, both pointers are at the middle element. No swap is necessary.
- If `start > end`, the pointers have crossed. All necessary swaps are complete.

This handles both even- and odd-sized arrays.

### 4. In-place modification

The array is modified directly.

We don't create a second array or copy elements into another collection.

This is important when a problem explicitly requires O(1) extra space.

## 4. Java Solution

### Recommended solution

```java
public static void reverse(int[] arr) {

    int start = 0;
    int end = arr.length - 1;

    while (start < end) {

        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

        start++;
        end--;
    }
}
```

### Alternative — Using a for loop

```java
public static void reverse(int[] arr) {

    int end = arr.length - 1;

    for (int start = 0; start < end; start++) {

        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

        end--;
    }
}
```

Both implementations are correct.

Note: The method modifies the original array. Printing the result is optional and can be done by the caller.

## 5. Dry Run

Input:

```text
arr = [10, 20, 30, 40, 50]
```

Initial state:

```text
start = 0
end   = 4
```

| Iteration | start | end | Swap | Array after swap |
|---|---:|---:|---|---|
| 1 | 0 | 4 | 10 ↔ 50 | [50, 20, 30, 40, 10] |
| 2 | 1 | 3 | 20 ↔ 40 | [50, 40, 30, 20, 10] |

After iteration 2:

```text
start = 2
end   = 2
```

Condition:

```java
start < end
2 < 2 // false
```

The loop terminates.

Final output:

```text
[50, 40, 30, 20, 10]
```

## 6. Understanding Loop Behaviour

A for loop executes in this order:

1. Initialisation.
2. Condition check.
3. Loop body.
4. Update expression.
5. Condition check again.

Example:

```java
for (int start = 0; start < end; start++) {
    // swap
    end--;
}
```

Here, `start++` is executed after the body, while `end--` happens inside the body.

Both variables change once per successful iteration.

### Why start < end / 2 is incorrect

The end pointer is already moving towards the start pointer.

Dividing the changing end value again does not correctly represent the number of remaining swaps.

The actual stopping condition is simply:

```java
start < end
```

This directly expresses whether two different positions remain to be exchanged.

## 7. Edge Cases

| Input | Expected output |
|---|---|
| `[1, 2, 3, 4, 5]` | `[5, 4, 3, 2, 1]` |
| `[1, 2, 3, 4]` | `[4, 3, 2, 1]` |
| `[7]` | `[7]` |
| `[]` | `[]` |
| `[10, 20]` | `[20, 10]` |
| `[5, 5, 5]` | `[5, 5, 5]` |

The algorithm also handles negative numbers and duplicate elements without any special conditions.

## 8. Complexity Analysis

Let `n` be the number of elements.

**Time Complexity: O(n)**

We perform approximately half as many swaps as there are elements.

Number of swaps:

```text
floor(n / 2)
```

Each swap takes constant time.

Therefore, the overall time complexity is O(n).

**Auxiliary Space Complexity: O(1)**

We only use:
- Two pointer variables.
- One temporary variable.

No additional array or collection is created.

## 9. Quick Revision — Interview Runbook

1. Initialise `start = 0`.
2. Initialise `end = arr.length - 1`.
3. Continue while `start < end`.
4. Swap `arr[start]` and `arr[end]` using a temporary variable.
5. Increment `start`.
6. Decrement `end`.
7. Stop when the pointers meet or cross.

**Pattern identified:** Two Pointers + In-place Swapping.

## 10. Similar Problems to Practise

- Check whether an array is a palindrome.
- Reverse a string.
- Reverse an array within a given range.
- Move all zeros to the end.
- Move negative numbers to one side.
- Sort an array containing only 0s and 1s.
- Remove duplicates from a sorted array.

## 11. Learning Reflection

**What I already understood:**
- Arrays can be modified directly.
- Values can be swapped using a temporary variable.
- Two pointers can access opposite ends of an array.

**What I initially struggled with:**
- Understanding how multiple variables change during loop execution.
- Determining the correct stopping condition.
- Incorrectly attempting to divide the changing end pointer by two.

**What I learned:**
- A for loop has separate initialisation, condition, body and update stages.
- Multiple loop variables can move independently.
- Both pointers must move towards each other after every swap.
- The correct stopping condition should describe when the operation is complete.
- In-place algorithms can solve problems without creating additional arrays.

**Key takeaway:**

Don't just understand what a loop does. Understand how every variable inside that loop changes after each iteration.

This is an essential foundation for two-pointer and other array algorithms.
 */

/*
Pattern 1: Traverse the entire array
for (int i = 0; i < arr.length; i++) {
    System.out.println(arr[i]);
}


Use when you need to visit every element.

Index movement:

0 → 1 → 2 → 3 → 4

Pattern 2: Traverse and compare the next element
for (int i = 0; i < arr.length - 1; i++) {
    if (arr[i] > arr[i + 1]) {
        return false;
    }
}


Use when comparing adjacent elements.

Index movement:
0 → 1 → 2 → 3
The last index is excluded because i + 1 must be valid.

Pattern 3: Traverse from both ends
int start = 0;
int end = arr.length - 1;

while (start < end) {
    // Work with arr[start] and arr[end]

    start++;
    end--;
}


Use when working with opposite ends of an array.

 */

