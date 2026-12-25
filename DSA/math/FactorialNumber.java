package math;

public class FactorialNumber {
    public static int factorial(int n) {
        //constraint 0 <= n <= 10
        if(n<= 0 || n>10){
            return 0;
        }
        int product =1;
        int fact =1;
        while(n>0){
            product = n *fact;
            fact = n-1;
            n= n-1;
        }
        return product;

    }

    public static void main(String[] args) {
        System.out.println(factorial(5));
    }
}
/*
# 908. Factorial of a Given Number

**Topic:** Recursion
**Difficulty:** Easy

### 1. Problem Statement
Given an integer `n`, return its factorial (`n!`).

Factorial is the product of all positive integers less than or equal to `n`.

Examples:
- `5! = 5 × 4 × 3 × 2 × 1 = 120`
- `0! = 1`

### 2. Intuition
The key observation is that factorial can be broken down into smaller factorial calculations.

Instead of multiplying all numbers directly, express the problem recursively:

`n! = n × (n-1)!`

For example:

- `5! = 5 × 4!`
- `4! = 4 × 3!`
- `3! = 3 × 2!`
- `2! = 2 × 1!`
- `1! = 1 × 0!`

Eventually, we reach `0! = 1`, which becomes our base condition.

**Core idea:** Solve the current problem by calling the same function with a smaller input.

### 3. Approach – Recursion

```java
class Solution {
    public int factorial(int n) {

        // Base condition
        if (n == 0) {
            return 1;
        }

        // Recursive call
        return n * factorial(n - 1);
    }
}
```

**Code explanation:**
- Base condition: Stops recursion when `n == 0`.
- Recursive relationship: `n * factorial(n - 1)`.
- Each recursive call reduces the input by 1.
- Once the base condition is reached, pending calculations execute while returning through the call stack.

### 4. Dry Run

Input: `n = 4`

**Recursive calls – Going down:**

```text
factorial(4)
  -> 4 * factorial(3)
  -> 3 * factorial(2)
  -> 2 * factorial(1)
  -> 1 * factorial(0)
  -> 1 (Base condition)
```

**Returning values – Coming back up:**

```text
factorial(0) = 1
factorial(1) = 1 * 1  = 1
factorial(2) = 2 * 1  = 2
factorial(3) = 3 * 2  = 6
factorial(4) = 4 * 6  = 24
```

Output: `24`

### 5. Complexity Analysis

- **Time Complexity: O(n)** – The function makes n+1 calls, including the base case.
- **Auxiliary Space: O(n)** – Each recursive call occupies space in the call stack.

Note: Java `int` overflows beyond `12!`. Use `BigInteger` for larger factorial values.

### 6. Quick Runbook

Whenever approaching a basic recursion problem:

1. Identify whether the problem can be expressed using a smaller version of itself.
2. Establish the recursive relationship.
3. Identify the base condition (when to stop).
4. Ensure every recursive call moves towards the base condition.
5. Dry-run both the downward recursive calls and upward return calculations.

**Remember:** Recursion has two phases:
- Going down: Function keeps calling itself with smaller inputs.
- Coming back up: Each function completes its pending calculation using the returned value.

### 7. Common Mistakes

- Missing the base condition causes stack overflow.
- Returning `0` for `0!` makes every result zero.
- Calling `factorial(n)` instead of `factorial(n-1)` causes infinite recursion.
- Forgetting that calculations happen while returning from recursive calls.

### 8. Similar Problems to Practise

| Problem | Concept |
|---|---|
| Sum of first N natural numbers | Basic recursion |
| Fibonacci Number | Multiple recursive calls |
| Power of a Number | Recursive multiplication |
| Sum of Digits | Breaking down numbers |
| Reverse a Number | Recursion + digit processing |
| Palindrome using Recursion | Two-sided recursion |

### 9. Key Takeaway

A recursive solution requires three things:

1. A smaller version of the original problem.
2. A base condition.
3. A recursive call that moves towards the base condition.

**Pattern identified:** Basic recursion – Reduce input, solve smaller problem, return result.

Remember: Recursive calls go down the call stack. Calculations are completed while returning up the call stack.
 */