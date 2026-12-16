<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #509 — Fibonacci Number

### *Dynamic Programming · Math, Dynamic Programming, Recursion, Memoization*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#509** | 🟢 Easy | Math, Dynamic Programming, Recursion, Memoization | [`Solution0509_FibonacciNumber.java`](./Solution0509_FibonacciNumber.java) | [Open Problem](https://leetcode.com/problems/fibonacci-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **Fibonacci numbers** , commonly denoted `F(n)` form a sequence, called the **Fibonacci sequence** , such that each number is the sum of the two preceding ones, starting from `0` and `1`. That is,
    
    
    F(0) = 0, F(1) = 1
    F(n) = F(n - 1) + F(n - 2), for n > 1.
    

Given `n`, calculate `F(n)`.

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** 1
    **Explanation:** F(2) = F(1) + F(0) = 1 + 0 = 1.
    

**Example 2:**
    
    
    **Input:** n = 3
    **Output:** 2
    **Explanation:** F(3) = F(2) + F(1) = 1 + 1 = 2.
    

**Example 3:**
    
    
    **Input:** n = 4
    **Output:** 3
    **Explanation:** F(4) = F(3) + F(2) = 2 + 1 = 3.
    

**Constraints:**

  * `0 <= n <= 30`

---

## ☕ Java Solutions

### 💡 Approach 1: 5 Different Approach 🚀 || Full explained💯 ➡️ [Java/C++/C/Python3/Rust/JavaScript] — [`Solution0509_FibonacciNumber.java`](./Solution0509_FibonacciNumber.java)

#### 📝 Explanation

**Intuition**

1. Basic OOPS concept and the knowledge of signed and Unsigned Integer.
<!-- Describe your first thoughts on how to solve this problem. -->

**1. Fastest Approach**

**Works for only 32 bit signed Integer, as Fibonacci sequence grows exponentially.**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(1)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**2. Recursive Approach**

1. We know that in Fibonacci series, nth number is sum of previous two number i.e (n-1)+(n-2).
2. We are calling the function again and again by (n-1) and (n-2).
3. Base case will be `n==0` means 0th number which is `0` and `n==1` will be 1.

**Recursive Tree**

**Complexity**

- Time complexity: $$O(2^n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

**3. Dynamic Programming Tabulation**

We can avoid the repeated work done in Recursion solution by storing the Fibonacci numbers calculated so far.

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

**4. Dynamic Programming Memoization(Top-Down)**

We can avoid the repeated work done in Approach 2 Recursion by storing the Fibonacci numbers calculated so far. We just need to store all the values in an array.

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

**5. Best Approach Using Math Formula**

1. Concept of Differential Equation has been used in this formula.
2. It's better to cram this formula, you can use this in competetive programming, but nor recommended to use in interview.

---

---

_Explanation source: [original post](https://leetcode.com/problems/fibonacci-number/solutions/4586217/)_

```java
import java.util.*;

public class Solution0509_FibonacciNumber {
    int[] fib_nums = {
            0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181,
            6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040,
            1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986,
            102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903
    };

    public int fib(int n) {
        return fib_nums[n];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0509_FibonacciNumberTest.java`](../../../../../../test/java/leetcode/dp/lc_0509_fibonacci_number/java/Solution0509_FibonacciNumberTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
