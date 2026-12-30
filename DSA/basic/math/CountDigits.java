package basic.math;

public class CountDigits {
//assuming the incoming digit has atleast one integer value
    //my solution
    public static int countDigits(int n) {
        long num = Math.abs((long) n);

        int count = 1;

        while (num / 10 > 0) {
            num = num / 10;
            count++;
        }

        return count;
    }

    //accpetd solution

        public int countDigitsSTD(int n) {
            if (n == 0) {
                return 1;
            }

            int count = 0;

            while (n > 0) {
                count++;
                n = n / 10;
            }

            return count;
        }


    public static void main(String[] args) {

        int i =92;
        System.out.println(countDigits(i));
    }
}


//
//# DSA: Count the Number of Digits in an Integer
//
//### 1. Problem Understanding
//Given an integer `n`, return the total number of digits.
//
//        Examples:
//        - `n = 4` → `1`
//        - `n = 14` → `2`
//        - `n = 1456` → `4`
//        - `n = 0` → `1`
//        - `n = -123` → `3` (if negative numbers are allowed)
//
//        ### 2. Intuition – How to Think
//
//**Ask yourself: What happens when I divide an integer by 10?**
//
//Integer division by 10 removes the last digit.
//
//For example:
//
//        ```java
//1456 / 10 = 145
//        145  / 10 = 14
//        14   / 10 = 1
//        1    / 10 = 0
//        ```
//
//Every time I divide by 10, I eliminate one digit.
//
//Therefore:
//        - Keep dividing by 10.
//        - Count how many times I can divide before reaching zero.
//        - That count gives the number of digits.
//
//**Important observation:** Every non-zero integer has at least one digit. So I can initialize `count = 1` and count the additional digits through division.
//
//### 3. Important Edge Cases to Identify
//
//| Input | Expected | Why? |
//        |---|---:|---|
//        | 0 | 1 | Zero itself is one digit |
//        | 5 | 1 | Single-digit number |
//        | 10 | 2 | Boundary between 1 and 2 digits |
//        | 99 | 2 | Two-digit number |
//        | 100 | 3 | Boundary between 2 and 3 digits |
//        | -123 | 3 | Sign is not a digit |
//        | -2147483648 | 10 | Java int minimum value |
//
//        ### 4. Java Concepts to Remember
//
//**A. Integer Division**
//
//When two integers are divided, Java removes the decimal portion.
//
//```java
//1456 / 10 = 145
//        ```
//
//        **B. Math.abs()**
//
//Returns the absolute (non-negative) value.
//
//        ```java
//Math.abs(-123) = 123
//        ```
//
//        **C. Integer Overflow**
//
//Java `int` range:
//
//        ```text
//-2147483648 to 2147483647
//        ```
//
//There is no corresponding positive `int` for `-2147483648`.
//
//Therefore, convert to `long` BEFORE applying `Math.abs()`.
//
//        ```java
//long num = Math.abs((long) n);
//```
//
//        ### 5. Final Java Solution
//
//```java
//public static int countDigit(int n) {
//
//    // Convert to long first to avoid Integer.MIN_VALUE overflow
//    long num = Math.abs((long) n);
//
//    // Every number, including zero, has at least one digit
//    int count = 1;
//
//    // Remove one digit at a time
//    while (num / 10 > 0) {
//        num = num / 10;
//        count++;
//    }
//
//    return count;
//}
//```
//
//        ### 6. Complexity Analysis
//
//- Time Complexity: O(log₁₀ n) — one iteration per additional digit.
//- Space Complexity: O(1) — only two variables are used.
//
//### 7. Patterns to Remember for Future Problems
//
//Whenever you encounter a number-manipulation problem, ask:
//
//        1. Can I extract the last digit using `n % 10`?
//        2. Can I remove the last digit using `n / 10`?
//        3. Do I need to handle negative numbers?
//        4. Can integer overflow occur?
//        5. What happens when the input is zero?
//        6. What are the boundary cases?
//
//        **Core DSA intuition:**
//
//Before jumping into loops or complex logic, understand what a basic mathematical operation does to your input.
//
//Here, division by 10 reduces the number's digits one at a time. That observation gives us the entire solution.