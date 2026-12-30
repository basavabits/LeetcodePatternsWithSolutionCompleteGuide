package basic.math;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class AllDivisors {
    public static  int[] divisors(int n) {
        //how to create a fixed array when i dont know the possible number of divisors, the int array should be dynamic created
        //or if i need to add only non zeroes, i dont know how to actually add and do i need to trim them . need to work on this

        List<Integer> divisorList = new ArrayList<>();
        for(int i =1;i<=n/i;i++){

            if(n%i==0){
                divisorList.add(i);
            }
            int pair =n/i;
            if(i!=pair){
                divisorList.add(pair);
            }
        }
        Collections.sort(divisorList);

        int[] result = new int[divisorList.size()];
        for(int i=0;i<divisorList.size();i++){
            result[i]=divisorList.get(i);
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(divisors(12)));
    }
}

/*


# 690. Divisors of a Number

## 1. Problem Understanding

Given an integer `n`, find all its divisors and return them in ascending order.

A divisor is a number that divides another number completely, leaving no remainder.

**Example:**

```text
Input: n = 12

Divisors:
1, 2, 3, 4, 6, 12

Output:
[1, 2, 3, 4, 6, 12]
```

## 2. Initial Intuition and Logic Building

My initial understanding:

1. Iterate through numbers and check whether they divide `n`.
2. If `n % i == 0`, then `i` is a divisor.
3. Divisors occur in pairs.
4. Instead of checking all numbers until `n`, check only until the square root of `n`.
5. For every divisor `i`, calculate its paired divisor using `n / i`.

### Important observation: Divisors occur in pairs

For example:

```text
n = 12

1 × 12
2 × 6
3 × 4
```

Therefore, the divisors are:

```text
1, 2, 3, 4, 6, 12
```

We only need to iterate until the square root of the number to discover all divisor pairs.

## 3. Approach 1 — Brute Force

Check every number from 1 to n.

```java
public static int[] divisors(int n) {

    List<Integer> divisorList = new ArrayList<>();

    for (int i = 1; i <= n; i++) {

        if (n % i == 0) {
            divisorList.add(i);
        }
    }

    int[] result = new int[divisorList.size()];

    for (int i = 0; i < divisorList.size(); i++) {
        result[i] = divisorList.get(i);
    }

    return result;
}
```

**Complexity:**

- Time: O(n)
- Auxiliary space: O(d), where d is the number of divisors.

## 4. Approach 2 — Optimised Divisor Pairs

Instead of iterating until n, iterate only until the square root of n.

Whenever `i` divides `n`, calculate its paired divisor:

```java
int pair = n / i;
```

Add both divisors to the collection.

### Java Solution

```java
public static int[] divisors(int n) {

    List<Integer> divisorList = new ArrayList<>();

    for (int i = 1; i <= n / i; i++) {

        if (n % i == 0) {

            divisorList.add(i);

            int pair = n / i;

            if (pair != i) {
                divisorList.add(pair);
            }
        }
    }

    Collections.sort(divisorList);

    int[] result = new int[divisorList.size()];

    for (int i = 0; i < divisorList.size(); i++) {
        result[i] = divisorList.get(i);
    }

    return result;
}
```

### Why do we use `pair != i`?

Consider:

```text
n = 36
i = 6

pair = 36 / 6 = 6
```

Both values represent the same divisor.

Without the condition, 6 would be inserted twice.

### Dry Run

Input:

```text
n = 12
```

| i | n % i | Pair | Divisors added |
|---|---|---|---|
| 1 | 0 | 12 | 1, 12 |
| 2 | 0 | 6 | 2, 6 |
| 3 | 0 | 4 | 3, 4 |

Before sorting:

```text
[1, 12, 2, 6, 3, 4]
```

After sorting:

```text
[1, 2, 3, 4, 6, 12]
```

## 5. Java Concepts Learned

### A. Array

An array has a fixed size.

```java
int[] numbers = new int[5];
```

Java initialises integer array elements to zero.

```text
[0, 0, 0, 0, 0]
```

The array cannot dynamically expand after creation.

### B. ArrayList

ArrayList is a resizable collection.

```java
List<Integer> numbers = new ArrayList<>();

numbers.add(10);
numbers.add(20);
numbers.add(30);
```

Output:

```text
[10, 20, 30]
```

Useful methods:

| Method | Purpose |
|---|---|
| add() | Add an element |
| get() | Access an element |
| size() | Get the number of elements |
| remove() | Remove an element |
| isEmpty() | Check whether the list is empty |

### C. Converting ArrayList to Array

When the problem expects an array, first collect the results in ArrayList.

Then create an array using the actual collection size.

```java
int[] result = new int[divisorList.size()];

for (int i = 0; i < divisorList.size(); i++) {
    result[i] = divisorList.get(i);
}
```

### D. Collections.sort()

Sorts the elements of a List in ascending order.

```java
Collections.sort(divisorList);
```

### E. Integer division

```java
int pair = n / i;
```

When both operands are integers, Java performs integer division.

Since `i` is a divisor of `n`, the result is an exact integer.

## 6. Alternative Optimisation — Avoid Sorting

The divisor pairs naturally arrive in two orders.

For `n = 36`:

```text
Small divisors: 1, 2, 3, 4, 6
Large divisors: 36, 18, 12, 9
```

Maintain two lists:

- First list: smaller divisors in ascending order.
- Second list: larger divisors in descending order.

Reverse the second list and combine them.

This avoids the need for a general sorting algorithm.

## 7. Edge Cases

| Input | Expected output |
|---|---|
| 1 | [1] |
| 2 | [1, 2] |
| 7 | [1, 7] |
| 12 | [1, 2, 3, 4, 6, 12] |
| 36 | [1, 2, 3, 4, 6, 9, 12, 18, 36] |
| 49 | [1, 7, 49] |

For this solution, assume `n` is a positive integer. Handle zero and negative inputs separately if the problem allows them.

## 8. Complexity Analysis

Let `d` be the number of divisors.

| Operation | Complexity |
|---|---|
| Finding divisor pairs | O(√n) |
| Sorting | O(d log d) |
| Array conversion | O(d) |
| Auxiliary space | O(d) |

Overall time complexity:

```text
O(√n + d log d)
```

## 9. Quick Revision / Interview Runbook

1. A divisor divides a number without a remainder.
2. Check divisibility using `%`.
3. Divisors occur in pairs.
4. Iterate only until square root of n.
5. Calculate the pair using `n / i`.
6. Avoid duplicates when `pair == i`.
7. Use ArrayList when the number of results is unknown.
8. Sort the collection before returning it.
9. Convert ArrayList to an array if the method signature requires `int[]`.

## 10. Similar Problems

1. Count the Divisors of a Number.
2. Find the Sum of All Divisors.
3. Find Prime Factors of a Number.
4. Check Whether a Number Is Prime.
5. Find GCD of Two Numbers.
6. Find Perfect Numbers.

## 11. Learning Reflection

**What I initially knew:**

- How to identify divisors using the modulus operator.
- Divisors occur in pairs.
- Square-root optimisation reduces the iteration range.

**What I initially struggled with:**

- Creating an array when the number of divisors is unknown.
- Understanding why the array contained zeros.
- Adding elements dynamically.
- Knowing how to return only the populated elements.

**What I learned:**

- Arrays have a fixed size.
- Unassigned integer array positions contain zero.
- ArrayList supports dynamically adding elements.
- The size of ArrayList tells us how large the final array needs to be.
- A collection can be converted into a primitive array.
- Divisor pairs can be collected and sorted to produce the required output.

**Key takeaway:**

Choosing the right data structure is part of solving the problem. The algorithm determines what values we find; the data structure determines how efficiently we collect and return them.


 */