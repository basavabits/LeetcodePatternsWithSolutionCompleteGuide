package basic.math;

import java.util.Arrays;

public class CountPrimeNumbers {

    public static int primeUptoN(int n) {
        //the number should be iterated to scan all the prime numbers
        //it can skip all the even numbers except 2
        //it can count when i is equal to 1 since it is not a prime number
        // it needs to check th eprime number condition for the remaining numbers and satisfied once should increment the count
        if (n <= 1) {
            return 0;
        }

        // 2 is the only even prime number
        int count = 1;
        for (int i = 3; i <= n; i += 2) {
            if(isPrime(i)){
                count++;
            }
        }
        return count;

    }

    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }

        if (n == 2) {
            return true;
        }

        if (n % 2 == 0) {
            return false;
        }

        for (int i = 3; i <= n / i; i += 2) {

            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }


    //Sieve of Eratosthenes

    /*
     -Identify a prime.
     - Eliminate all its multiples.
     - Continue with the remaining candidates.

     */

    public static int primeUptoNOptimised(int n) {
        if(n<=1){
            return 0;
        }

        boolean[] isPrime= new boolean[n+1];

        Arrays.fill(isPrime,true);

        isPrime[0]=false;
        isPrime[1]=false;
        int count =0;
        for(int i =2;i<=n/i;i++){
            if(isPrime[i]){
                for(int j =i*i;j<=n;j=i+j){
                    isPrime[j]=false;
                }
            }
        }

        for(int i =0;i<isPrime.length;i++){
            if(isPrime[i]){
                count++;
            }
        }
        return count;

    }


    public static void main(String[] args) {
        System.out.println(primeUptoNOptimised(10));
    }
}


/*
# 790. Count of Prime Numbers Till N

**Topic:** Basic Mathematics / Prime Numbers
**Difficulty:** Easy
**Core Patterns:** Prime Checking, Divisibility, Accumulation, Sieve of Eratosthenes

---

## 1. Problem Understanding

Given an integer `n`, count the number of prime numbers in the inclusive range `[1, n]`.

A prime number is a number greater than 1 that has exactly two positive divisors: 1 and itself.

### Examples

**Example 1:**

Input: `n = 6`

Prime numbers: `2, 3, 5`

Output: `3`

**Example 2:**

Input: `n = 10`

Prime numbers: `2, 3, 5, 7`

Output: `4`

**Example 3:**

Input: `n = 1`

There are no prime numbers.

Output: `0`

---

## 2. Intuition – How to Think

The first thing to understand is that this problem is an extension of checking whether a single number is prime.

In the previous problem, we checked one number using `isPrime()`.

Now we need to check every number in the range `[1, n]` and count the numbers that satisfy the prime condition.

### Step 1: Iterate through the range

Start checking numbers from 2 because 1 is not prime.

### Step 2: Reuse the existing prime-checking logic

For every number, call the previously implemented `isPrime()` method.

If it returns true, the number is prime.

### Step 3: Maintain a counter

Whenever a prime number is identified, increment the counter.

```java
count++;
```

### Step 4: Return the count

After checking all numbers up to n, return the accumulated count.

### Additional optimisation: Skip even numbers

2 is the only even prime number.

Therefore:
- Account for 2 separately.
- Start checking from 3.
- Increment by 2 to skip all even candidates.

---

## 3. Logic Building – Questions to Ask Before Coding

1. Should I start checking from 1 or 2?
   - Start from 2 because 1 is not prime.

2. Can I reuse my previous `isPrime()` implementation?
   - Yes. It avoids duplicating prime-checking logic.

3. Can I skip even numbers?
   - Yes. Every even number except 2 is non-prime.

4. How do I maintain the number of primes found?
   - Use a counter.

5. What happens when n is less than 2?
   - Return 0 because there are no prime numbers in the range.

6. Can I optimise further?
   - Yes. Use the Sieve of Eratosthenes to eliminate multiples instead of repeatedly checking individual numbers.

---

## 4. Important Edge Cases

| Input | Expected Output | Reason |
|---|---|---|
| `-5` | `0` | No primes in the range |
| `0` | `0` | No primes |
| `1` | `0` | 1 is not prime |
| `2` | `1` | Only prime is 2 |
| `3` | `2` | Primes are 2 and 3 |
| `4` | `2` | Primes are 2 and 3 |
| `5` | `3` | Primes are 2, 3 and 5 |
| `10` | `4` | Primes are 2, 3, 5 and 7 |
| `30` | `10` | Ten prime numbers exist up to 30 |

---

## 5. Java Concepts to Remember

### A. Method Reusability

A previously implemented method can be reused inside another method.

```java
if (isPrime(i)) {
    count++;
}
```

### B. Counter Pattern

Maintain a variable to count how many times a condition is satisfied.

```java
count++;
```

### C. Skipping Even Numbers

Since 2 is the only even prime, we can skip the remaining even candidates.

```java
for (int i = 3; i <= n; i += 2)
```

### D. Boolean Array

The Sieve of Eratosthenes uses a boolean array to track whether each number is prime.

```java
boolean[] isPrime = new boolean[n + 1];
```

Each index represents a number.

- `true` means the number is currently considered prime.
- `false` means the number is not prime.

### E. Arrays.fill()

Java provides `Arrays.fill()` to initialise all elements of an array with the same value.

```java
Arrays.fill(isPrime, true);
```

---

## 6. Approach 1 – Reuse the Prime Checking Method

```java
public static int primeUptoN(int n) {

    if (n <= 1) {
        return 0;
    }

    int count = 1; // Account for prime number 2

    for (int i = 3; i <= n; i += 2) {

        if (isPrime(i)) {
            count++;
        }
    }

    return count;
}

public static boolean isPrime(int n) {

    if (n <= 1) {
        return false;
    }

    if (n == 2) {
        return true;
    }

    if (n % 2 == 0) {
        return false;
    }

    for (int i = 3; i <= n / i; i += 2) {

        if (n % i == 0) {
            return false;
        }
    }

    return true;
}
```

### Complexity Analysis

- **Time Complexity: O(n√n)** – We check approximately n/2 odd candidates, and each prime check takes up to O(√n).
- **Auxiliary Space Complexity: O(1)** – Only a fixed number of variables are used.

---

## 7. Approach 2 – Sieve of Eratosthenes

### Intuition

Instead of checking whether every number is prime individually, eliminate numbers that are definitely not prime.

The idea:

1. Initially assume every number is prime.
2. Mark 0 and 1 as non-prime.
3. Start from 2.
4. If a number is still marked prime, mark all its multiples as non-prime.
5. Continue until the square-root boundary.
6. Count all remaining prime numbers.

### Why does it work?

Every composite number has at least one prime factor smaller than or equal to its square root.

Therefore, when we process all prime candidates up to √n, every composite number will have been eliminated.

### Why start marking from i * i?

When processing a prime `i`, all smaller multiples of `i` have already been eliminated by smaller prime factors.

For example, when processing 5:

- 10 was eliminated by 2.
- 15 was eliminated by 3.
- 20 was eliminated by 2.
- We can start from 25.

### Java Solution

```java
import java.util.Arrays;

public static int primeUptoN(int n) {

    if (n < 2) {
        return 0;
    }

    boolean[] isPrime = new boolean[n + 1];

    Arrays.fill(isPrime, true);

    isPrime[0] = false;
    isPrime[1] = false;

    for (int i = 2; i <= n / i; i++) {

        if (isPrime[i]) {

            for (int j = i * i; j <= n; j += i) {
                isPrime[j] = false;
            }
        }
    }

    int count = 0;

    for (int i = 2; i <= n; i++) {

        if (isPrime[i]) {
            count++;
        }
    }

    return count;
}
```

### Complexity Analysis

- **Time Complexity: O(n log log n)** – Eliminating multiples of prime numbers using the sieve.
- **Auxiliary Space Complexity: O(n)** – A boolean array of size n + 1 is maintained.

---

## 8. Dry Run

Input: `n = 10`

### Approach 1: Individual Prime Checking

Initial values:

```text
count = 1
```

We already account for 2.

| Iteration | i | isPrime(i) | Count |
|---|---:|---|---:|
| 1 | 3 | true | 2 |
| 2 | 5 | true | 3 |
| 3 | 7 | true | 4 |
| 4 | 9 | false | 4 |

Output: `4`

### Approach 2: Sieve of Eratosthenes

Initially:

```text
1  2  3  4  5  6  7  8  9  10
```

Mark 0 and 1 as non-prime.

**Process 2:**

Eliminate multiples of 2 starting from 4.

```text
1  2  3  X  5  X  7  X  9  X
```

**Process 3:**

Eliminate multiples of 3 starting from 9.

```text
1  2  3  X  5  X  7  X  X  X
```

We stop because the next candidate exceeds √10.

Remaining prime numbers:

```text
2, 3, 5, 7
```

Output: `4`

---

## 9. Complexity Comparison

| Approach | Time Complexity | Auxiliary Space |
|---|---|---|
| Individual prime checking | O(n√n) | O(1) |
| Sieve of Eratosthenes | O(n log log n) | O(n) |

The sieve is generally more efficient when we need to count or identify primes across a larger range.

---

## 10. Quick Runbook – Interview Revision

### Individual Prime Checking

1. Handle n less than 2.
2. Account for 2 separately.
3. Iterate through odd numbers.
4. Reuse the `isPrime()` method.
5. Increment the counter whenever a prime is found.
6. Return the counter.

### Sieve of Eratosthenes

1. Create a boolean array of size n + 1.
2. Initially mark all values as true.
3. Mark 0 and 1 as false.
4. Start processing from 2.
5. If the current number is prime, eliminate its multiples.
6. Start eliminating from `i * i`.
7. Stop processing after the square-root boundary.
8. Count all remaining prime numbers.

---

## 11. What We Learn From This Problem

| Pattern | Application |
|---|---|
| Method Reusability | Reuse existing prime-checking logic |
| Counter Pattern | Count identified prime numbers |
| Divisibility | Identify composite numbers |
| Square Root Optimisation | Reduce individual prime checks |
| Sieve Algorithm | Eliminate multiples systematically |
| Boolean Array | Track prime/non-prime status |

### Key Takeaway

There are two different ways to approach a range-based prime problem.

**Individual checking:** Verify whether each number is prime.

**Sieve:** Identify primes and eliminate their multiples.

The second approach avoids repeatedly performing the same divisibility checks.

**Pattern Identified:** Prime Checking + Counting + Sieve of Eratosthenes.

---

## 12. Similar Problems to Practise

| Problem | Concept to Practise |
|---|---|
| Check for Prime Number | Divisibility and square-root optimisation |
| Count All Divisors | Divisor pairing |
| Sum of All Divisors | Divisor accumulation |
| Check for Perfect Number | Proper divisors |
| Find All Prime Factors | Prime factorisation |
| Count Prime Factors | Prime factorisation and counting |
| Segmented Sieve | Finding primes in a large range |
| Count Primes in a Range | Sieve and prefix counting |

---

## 13. Learning Reflection

**What I initially identified:**

- Iterate through the range.
- Skip even numbers except 2.
- Check the remaining numbers for primality.
- Increment a counter whenever a prime is found.

**What I learned:**

- Reused the previous prime-checking implementation.
- Understood how to account for 2 separately.
- Learned to avoid unnecessary even-number checks.
- Understood how repeated prime checking can be inefficient.
- Learned the Sieve of Eratosthenes.
- Understood how eliminating multiples reduces repeated calculations.

**Problem-solving takeaway:**

Reusing existing logic is a good first approach. However, when solving problems over a range, look for opportunities to preprocess information instead of repeatedly calculating the same thing.
 */