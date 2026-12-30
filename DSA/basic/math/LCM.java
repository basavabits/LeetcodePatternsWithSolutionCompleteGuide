package basic.math;

public class LCM {
    /*
        The Lowest Common Multiple (LCM) of two integers is the lowest positive integer that is divisible by both the integers.

Example 1:
Input: n1 = 4, n2 = 6

Output: 12

Explanation: 4 * 3 = 12, 6 * 2 = 12.
         */
    public static int LCM(int n1, int n2) {


        //my intuition
        // LCM for prime numebrs will be the multiplcation of same numbers
        //LCM is the smallest positive number that contains enough prime factors to be divisible by both numbers.        //in coding persepective-> 4 -> 1*2*2 =4 1*2*3=6 ---> 1*2*2*3=12 is the LCM
        //so i do n1*n2/GCD gives me LCM,
        //so call retrun with tha formulae

        int lcm=0;
        lcm = (n1*n2)/getGCD(n1,n2);

        return lcm;
    }
    public static int getGCD(int n1, int n2){

        int limit =Math.min(n1,n2);
        int max =0;

        for(int i =1;i<=limit/i;i++){
            if(limit%i==0){
                if(n1%i==0 && n2%i==0){
                    max =Math.max(max,i);
                }
                int pair = limit/i;
                if(n1%pair==0 && n2%pair==0){
                    max =Math.max(max,pair);
                }
            }
        }
        return max;

    }

    public static void main(String[] args) {

        System.out.println(LCM(1,1));
    }
}


/*


# 792. LCM of Two Numbers

## 1. Problem Understanding

Given two integers `n1` and `n2`, find their Lowest Common Multiple (LCM).

LCM is the smallest positive integer that is divisible by both numbers.

**Example:**

```text
Input: n1 = 4, n2 = 6

Multiples of 4: 4, 8, 12, 16, 20, 24...
Multiples of 6: 6, 12, 18, 24...

Common multiples: 12, 24, 36...

Output: 12
```

## 2. Initial Intuition and Logic Building

My initial understanding was based on prime factorisation.

For example:

```text
4 = 1 × 2 × 2
6 = 1 × 2 × 3
```

To construct the smallest number divisible by both inputs, we need to include all necessary prime factors.

Therefore:

```text
LCM = 2 × 2 × 3 = 12
```

I then remembered the mathematical relationship between GCD and LCM:

```text
LCM = (n1 × n2) / GCD(n1, n2)
```

This allowed me to reuse my previous GCD implementation.

## 3. Mathematical Concept: Relationship Between GCD and LCM

The important identity is:

```text
GCD(a, b) × LCM(a, b) = a × b
```

Therefore:

```text
LCM(a, b) = (a × b) / GCD(a, b)
```

### Why does this work?

Consider:

```text
12 = 2 × 2 × 3
18 = 2 × 3 × 3
```

GCD contains the common prime factors with their minimum powers:

```text
GCD = 2 × 3 = 6
```

LCM contains the prime factors with their maximum powers:

```text
LCM = 2 × 2 × 3 × 3 = 36
```

Multiplying the original inputs:

```text
12 × 18 = 216
```

Dividing by GCD:

```text
216 / 6 = 36
```

The common prime factors were counted twice in the original product. Dividing by GCD removes the duplicate contribution.

## 4. Approach 1 — Brute Force Using Multiples

We can also find LCM by checking multiples.

```java
public static int lcm(int n1, int n2) {

    int limit = Math.max(n1, n2);

    while (true) {
        if (limit % n1 == 0 && limit % n2 == 0) {
            return limit;
        }

        limit++;
    }
}
```

This approach checks numbers until it finds one divisible by both inputs.

**Complexity:**

- Time: Depends on the inputs; can require many iterations.
- Space: O(1).

This is useful for understanding the concept, but the GCD formula is generally preferable.

## 5. Approach 2 — LCM Using GCD (My Approach)

Since we already know how to calculate GCD, we can reuse that logic.

### Java Solution

```java
public static long LCM(int n1, int n2) {

    if (n1 == 0 || n2 == 0) return 0;

    int gcd = getGCD(n1, n2);

    return ((long) n1 / gcd) * n2;
}
```

### GCD Helper — Square Root Divisor Pair Approach

```java
public static int getGCD(int n1, int n2) {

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

### Why divide before multiplying?

Instead of:

```java
(n1 * n2) / gcd
```

Use:

```java
((long) n1 / gcd) * n2
```

Java performs integer multiplication before division in the first expression. This can cause integer overflow.

Dividing first reduces the intermediate value, while casting to `long` allows a larger result.

### Dry Run

Input:

```text
n1 = 12
n2 = 18
```

Step 1: Find GCD.

```text
GCD(12, 18) = 6
```

Step 2: Apply the LCM formula.

```text
LCM = (12 × 18) / 6
    = 216 / 6
    = 36
```

Output:

```text
36
```

## 6. Java Concepts Learned

### Math.min()

Returns the smaller of two values.

```java
int limit = Math.min(12, 18);
```

### Math.max()

Returns the larger of two values.

```java
max = Math.max(max, pair);
```

### Method Reusability

A method can call another method to reuse its functionality.

```java
int gcd = getGCD(n1, n2);
```

Instead of implementing GCD again, we reuse the existing solution.

### Integer Overflow

An `int` stores values only within its supported range.

Even if the final result fits in `int`, an intermediate multiplication may overflow.

Use `long` when a calculation can exceed the `int` range.

## 7. Edge Cases

| Input | Expected LCM |
|---|---:|
| 4, 6 | 12 |
| 5, 7 | 35 |
| 5, 5 | 5 |
| 12, 18 | 36 |
| 8, 24 | 24 |
| 1, 15 | 15 |
| 0, 12 | 0 |

For positive inputs, the implementation above works as intended. If negative inputs are allowed, normalise their signs using `long` before calculating GCD and LCM.

## 8. Complexity Analysis

Let `m = min(n1, n2)`.

| Operation | Time |
|---|---|
| GCD using divisor pairs | O(√m) |
| LCM formula | O(1) |
| Overall | O(√m) |

Auxiliary space: O(1).

The LCM formula itself is constant time once GCD is known.

## 9. Quick Revision / Interview Runbook

1. LCM is the smallest positive number divisible by both inputs.
2. Prime factorisation uses the maximum power of each prime.
3. GCD uses the minimum power of each common prime.
4. Remember the relationship:

   `GCD(a,b) × LCM(a,b) = a × b`

5. Therefore:

   `LCM(a,b) = (a × b) / GCD(a,b)`

6. Reuse the GCD method.
7. Divide before multiplying to reduce overflow risk.
8. Use `long` if the LCM can exceed the `int` range.

## 10. Similar Problems to Practise

1. GCD of Two Numbers.
2. Find GCD and LCM of Two Numbers.
3. GCD of an Array.
4. LCM of an Array.
5. Check Whether Two Numbers Are Coprime.

## 11. Learning Reflection

**What I initially knew:**

- LCM from school mathematics.
- Prime factorisation.
- The relationship between GCD and LCM.

**What I independently derived:**

- LCM can be calculated using the product of the two inputs divided by GCD.
- Existing GCD logic can be reused to solve LCM.

**What I initially missed:**

- A paired divisor must update the maximum using the paired value, not the original divisor.
- Java integer multiplication can overflow before division.
- Dividing first and multiplying afterwards can reduce the risk of overflow.

**What I learned:**

- Mathematical relationships can eliminate unnecessary searching.
- GCD and LCM are closely connected through prime factorisation.
- Reusing a previously implemented method makes code modular.
- Correct mathematical logic still needs careful consideration of Java data types.

**Key takeaway:**

Don't solve every problem independently. Look for mathematical relationships between problems and reuse what you have already learned.


 */