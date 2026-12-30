package basic.array;

public class SumArrayElements {
    public static  int sum(int arr[], int n) {
        //first anyway the length of the array is sent in the method aparameter, i need to simply run a loop and update the sum with the incoming elemnets
      int sum =0;
       for(int value : arr){
           sum = value+sum;
       }
       return sum;
    }
    public static void main(String[] args) {
        System.out.println(sum(new int[]{1,2,1,1,5,1},6));
    }
}

/*
# 886. Sum of Array Elements

## 1. Problem Understanding

Given an integer array `arr` of size `n`, calculate and return the sum of all its elements.

**Example**

```text
Input:  n = 5, arr = [1, 2, 3, 4, 5]
Output: 15

Explanation:
1 + 2 + 3 + 4 + 5 = 15
```

## 2. Intuition and Logic Building

We need to visit every element and maintain a running total.

1. Initialise a variable `sum` to `0`.
2. Traverse the array.
3. Add the current element to `sum`.
4. After visiting every element, return `sum`.

The key idea is **accumulation**: each iteration updates the result using the previous result and the current element.

## 3. Java Concepts Learned

### Enhanced for loop

```java
for (int value : arr) {
    sum += value;
}
```

- `value` receives the current array element.
- The loop automatically visits every element.
- We don't need to manage an index.
- It is useful when we only need element values, not their positions.

### Accumulator variable

```java
int sum = 0;
sum += value;
```

An accumulator stores a progressively calculated result.

Other examples include:
- Counting occurrences.
- Finding products.
- Calculating averages.
- Finding totals.

## 4. Java Solution

```java
public static int sum(int[] arr, int n) {
    int sum = 0;

    for (int value : arr) {
        sum += value;
    }

    return sum;
}
```

**Alternative using an indexed loop:**

```java
public static int sum(int[] arr, int n) {
    int sum = 0;

    for (int i = 0; i < n; i++) {
        sum += arr[i];
    }

    return sum;
}
```

The indexed version explicitly uses `n`. Both approaches work when `n` matches the array size.

## 5. Dry Run

Input:

```text
arr = [1, 2, 3, 4, 5]
```

| Iteration | Current value | Previous sum | Updated sum |
|---|---:|---:|---:|
| 1 | 1 | 0 | 1 |
| 2 | 2 | 1 | 3 |
| 3 | 3 | 3 | 6 |
| 4 | 4 | 6 | 10 |
| 5 | 5 | 10 | 15 |

Final output: `15`

## 6. Edge Cases

| Input | Expected output |
|---|---:|
| `[1, 2, 3]` | 6 |
| `[-1, 2, 3]` | 4 |
| `[0, 0, 0]` | 0 |
| `[5]` | 5 |
| `[]` | 0 |

Note: If the sum can exceed the `int` range, use `long` for the accumulator and return type.

## 7. Complexity Analysis

Let `n` be the number of elements.

**Time Complexity: O(n)**

Every element is visited exactly once.

**Auxiliary Space Complexity: O(1)**

Only one additional variable (`sum`) is used, regardless of array size.

## 8. Quick Revision — Interview Runbook

1. Initialise the accumulator to zero.
2. Traverse the complete array.
3. Add each element to the accumulator.
4. Return the accumulated result.

**Pattern identified:** Array Traversal + Accumulation.

## 9. Key Takeaways

- Enhanced `for` loops are useful when the index is unnecessary.
- Accumulator variables help maintain a running result.
- Array summation is a fundamental linear traversal problem.
- Always consider integer overflow when adding numeric values.

## 10. Similar Problems to Practise

- Find the average of array elements.
- Find the maximum and minimum element.
- Count positive, negative and zero elements.
- Find the product of array elements.
- Count occurrences of a given element.

## 11. Learning Reflection

**What I already understood:**
- An array can be traversed using a loop.
- A running variable can accumulate values.

**What this problem reinforces:**
- Choosing an enhanced `for` loop when indexes are unnecessary.
- Recognising the accumulation pattern.
- Analysing a simple array traversal using time and space complexity.
 */