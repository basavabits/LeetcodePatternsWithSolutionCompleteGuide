package basic.array;

public class IsArraySorted {
    public static boolean arraySortedOrNot(int[] arr) {

        //i and i+1 logic is correct, n=butafraid i would encounter the array out of bound iwhen i+1 reaches the max

        int n = arr.length;
//n-1 peevenets the arrau out of bound because last elemnet of the arary doesnt need to check with the next number which doesnt exist, so we can go till n-1, i.e. as soon as it reaches the last index, it should not run th eloop

        for(int i=0;i<n-1;i++) {


                if (arr[i] > arr[i + 1]) {
                    return false;
                }


        }
        return true;

    }
    public static void main(String[] args) {

        System.out.println(arraySortedOrNot(new int[]{1,2,2,3,3,4,5}));
    }
}

/*
# 743. Check if the Array is Sorted I

## 1. Problem Understanding

Given an integer array, determine whether it is sorted in non-decreasing order.

An array is sorted in non-decreasing order when every element is smaller than or equal to its next element.

**Important:** Equal neighbouring elements are allowed.

### Example 1

```text
Input:  [1, 2, 3, 4, 5]
Output: true
```

### Example 2

```text
Input:  [1, 2, 2, 3, 4]
Output: true
```

### Example 3

```text
Input:  [1, 3, 2, 4, 5]
Output: false
```

## 2. Intuition and Logic Building

To determine whether an array is sorted, we don't need to compare every element with every other element.

We only need to compare adjacent elements.

For every index `i`, check:

```java
arr[i] <= arr[i + 1]
```

If this condition fails even once, the array is not sorted.

### Steps

1. Start from index `0`.
2. Compare the current element with the next element.
3. If the current element is greater, return `false`.
4. Continue until the last valid adjacent pair.
5. If no violation is found, return `true`.

## 3. Understanding the Array Boundary

This was the main challenge encountered while solving the problem.

Consider:

```text
arr = [1, 2, 3, 4, 5]
n = 5
```

Valid indexes are:

```text
0, 1, 2, 3, 4
```

When accessing `arr[i + 1]`, the next index must also be valid.

Therefore:

```java
i + 1 < n
```

Rearranging:

```java
i < n - 1
```

This gives us the correct loop condition:

```java
for (int i = 0; i < n - 1; i++)
```

### Why `n - 1`?

The final element has no next element to compare with.

For an array of five elements, we only need four comparisons:

| Current index | Comparison |
|---:|---|
| 0 | arr[0] and arr[1] |
| 1 | arr[1] and arr[2] |
| 2 | arr[2] and arr[3] |
| 3 | arr[3] and arr[4] |

Index `4` does not need to be visited because there is no element after it.

**Key concept:** Design the loop boundary around the array indexes you actually need to access.

## 4. Java Concepts Learned

### Array indexing

Java arrays use zero-based indexing.

For an array of length `n`, valid indexes range from:

```java
0 to n - 1
```

Accessing an index outside this range causes `ArrayIndexOutOfBoundsException`.

### Adjacent element comparison

```java
arr[i] > arr[i + 1]
```

This detects whether the current element violates the required ascending order.

### Early termination

```java
if (arr[i] > arr[i + 1]) {
    return false;
}
```

As soon as we discover one violation, there is no reason to continue checking.

### Non-decreasing vs strictly increasing

| Condition | Meaning |
|---|---|
| `arr[i] <= arr[i + 1]` | Non-decreasing |
| `arr[i] < arr[i + 1]` | Strictly increasing |

The problem requires non-decreasing order, so duplicates are allowed.

## 5. Java Solution

### Recommended solution

```java
public static boolean arraySortedOrNot(int[] arr) {

    for (int i = 0; i < arr.length - 1; i++) {
        if (arr[i] > arr[i + 1]) {
            return false;
        }
    }

    return true;
}
```

### Alternative — Your original approach

```java
public static boolean arraySortedOrNot(int[] arr) {

    int n = arr.length;

    for (int i = 0; i < n; i++) {
        if (i + 1 < n) {
            if (!(arr[i] <= arr[i + 1])) {
                return false;
            }
        }
    }

    return true;
}
```

Both implementations are correct.

However, the recommended solution avoids an unnecessary final iteration and removes the extra boundary condition inside the loop.

## 6. Dry Run

Input:

```text
arr = [1, 2, 2, 3, 4]
```

| Iteration | Current | Next | Current > Next? | Action |
|---|---:|---:|---|---|
| 1 | 1 | 2 | No | Continue |
| 2 | 2 | 2 | No | Continue |
| 3 | 2 | 3 | No | Continue |
| 4 | 3 | 4 | No | Continue |

No violation found.

Final output:

```text
true
```

Now consider:

```text
arr = [1, 3, 2, 4, 5]
```

| Iteration | Current | Next | Current > Next? | Action |
|---|---:|---:|---|---|
| 1 | 1 | 3 | No | Continue |
| 2 | 3 | 2 | Yes | Return false |

The algorithm terminates immediately.

## 7. Edge Cases

| Input | Expected output | Reason |
|---|---|---|
| `[1, 2, 3, 4]` | true | Sorted |
| `[1, 2, 2, 3]` | true | Duplicates allowed |
| `[5, 4, 3, 2]` | false | Descending order |
| `[1, 3, 2, 4]` | false | One violation |
| `[7]` | true | Only one element |
| `[]` | true | No adjacent pair violates the condition |
| `[0, 0, 0]` | true | All elements equal |

## 8. Complexity Analysis

Let `n` be the number of elements.

**Time Complexity: O(n)**

In the worst case, every adjacent pair must be checked.

There are `n - 1` comparisons.

In the best case, the first comparison reveals a violation, giving O(1) time.

**Auxiliary Space Complexity: O(1)**

Only the loop variable and array reference are used. No additional data structure is required.

## 9. Can We Optimise Further?

The solution is already optimal in the general case.

We cannot guarantee fewer than `n - 1` comparisons in the worst case.

Why?

Because a violation could exist at the very last adjacent pair. If we skip checking that pair, we might incorrectly report that the array is sorted.

The practical optimisation is early termination: return immediately when a violation is discovered.

## 10. Quick Revision — Interview Runbook

1. An array is sorted if every adjacent pair satisfies `arr[i] <= arr[i + 1]`.
2. Start from index `0`.
3. Stop at `i < arr.length - 1`.
4. If `arr[i] > arr[i + 1]`, return `false`.
5. If the loop completes, return `true`.

**Pattern identified:** Array Traversal + Adjacent Element Comparison + Early Termination.

## 11. Similar Problems to Practise

- Check if an array is sorted in non-increasing order.
- Find the first index where sorted order breaks.
- Check whether an array is strictly increasing.
- Find the number of adjacent inversions.
- Check whether an array can become sorted after one modification.
- Find the minimum number of swaps needed to sort an array.

## 12. Learning Reflection

**What I already understood:**
- Adjacent element comparison is sufficient to verify sorted order.
- The `i` and `i + 1` approach is correct.
- A condition can be used to terminate a loop early.

**What I initially struggled with:**
- Determining the correct loop boundary when accessing `arr[i + 1]`.
- Avoiding an array index out-of-bounds exception.

**What I learned:**
- The last array index is `n - 1`.
- When accessing `i + 1`, the loop must stop at `i < n - 1`.
- Loop boundaries should be designed around the elements being accessed.
- Returning immediately when a violation is found avoids unnecessary comparisons.

**Key takeaway:**

Understanding array boundaries is just as important as understanding array traversal. The right loop condition can eliminate unnecessary checks and make the code simpler.
 */