<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1137 — N-th Tribonacci Number

### *Dynamic Programming · Math, Dynamic Programming, Memoization*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1137** | 🟢 Easy | Math, Dynamic Programming, Memoization | [`Solution1137_NThTribonacciNumber.java`](./Solution1137_NThTribonacciNumber.java) | [Open Problem](https://leetcode.com/problems/n-th-tribonacci-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The Tribonacci sequence T_n is defined as follows: 

T_0 = 0, T_1 = 1, T_2 = 1, and T_n+3 = T_n + T_n+1 + T_n+2 for n >= 0.

Given `n`, return the value of T_n.

**Example 1:**
    
    
    **Input:** n = 4
    **Output:** 4
    **Explanation:**
    T_3 = 0 + 1 + 1 = 2
    T_4 = 1 + 1 + 2 = 4
    

**Example 2:**
    
    
    **Input:** n = 25
    **Output:** 1389537
    

**Constraints:**

  * `0 <= n <= 37`
  * The answer is guaranteed to fit within a 32-bit integer, ie. `answer <= 2^31 - 1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1137_NThTribonacciNumber.java`](./Solution1137_NThTribonacciNumber.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83D\uDE80 Hi, I\'m [Mohammed Raziullah Ansari](https://leetcode.com/Mohammed_Raziullah_Ansari/), and I\'m excited to share 4 ways to solve this question with detailed explanation of each approach**

**\uD83C\uDFAFProblem Explaination**

The problem involves computing the N-th Tribonacci number, where the Tribonacci sequence is defined as follows:
- T(0) = 0
- T(1) = 1
- T(2) = 1
- T(n) = T(n-1) + T(n-2) + T(n-3) for n >= 3

In other words, each Tribonacci number (starting from the fourth term onwards) is the sum of the previous three Tribonacci numbers.

**\uD83D\uDCE5Input**

The input to the problem is a single integer `n` representing the index of the Tribonacci number to be computed. The value of `n` is non-negative (i.e., `n >= 0`).

**\uD83D\uDCE4Output**

The output should be a single integer representing the N-th Tribonacci number.

This problem can be solved using various methods such as recursive approaches, dynamic programming (with or without memoization), and iterative methods. The goal is to efficiently compute the N-th Tribonacci number given the sequence\'s defined rules.

**\uD83D\uDD0D Methods To Solve This Problem**

I\'ll be covering four different methods to solve this problem:
1. Recursive Approach
2. Dynamic Programming (Memoization)
3. Iterative Approach (Dynamic Programming)
4. Space-Optimized Iterative Approach

**1\uFE0F\u20E3Recursive Approach\uD83E\uDD13**

The recursive approach directly follows the definition of the Tribonacci sequence. We define a recursive function `tribonacci(n)` that computes `T(n)` based on the recurrence relation:
- `T(0) = 0`
- `T(1) = 1`
- `T(2) = 1`
- `T(n) = T(n-1) + T(n-2) + T(n-3)` for `n >= 3`

**Detailed Steps:**
1. Base Cases:
   - If `n == 0`, return `0`.
   - If `n == 1` or `n == 2`, return `1`.
2. Recursive Case:
   - For `n >= 3`, recursively compute `T(n)` as `T(n-1) + T(n-2) + T(n-3)`.

**Time Complexity:** The time complexity of this recursive solution is exponential (`O(3^n)`), as each call branches into three recursive calls.

<!-- # Complexity
* \u23F1\uFE0F Time Complexity: `O(nlogn)` for summing up the array.

* \uD83D\uDE80 Space Complexity: `O(1)`  -->

**Code\uD83D\uDC68\uD83C\uDFFB\u200D\uD83D\uDCBB(TLE\u274C)**

**2\uFE0F\u20E3Dynamic Programming (Memoization)\uD83D\uDE0E**

This approach uses dynamic programming with memoization to optimize the recursive solution. We define a helper function that recursively computes `T(n)` and stores already computed values in a dictionary (`memo`) to avoid redundant calculations.

**Detailed Steps:**
1. Use a `memo` dictionary to store already computed Tribonacci numbers.
2. Define a recursive `helper` function that computes `T(n)`:
   - If `n` is in `memo`, return its value.
   - Base Cases:
     - If `n == 0`, return `0`.
     - If `n == 1` or `n == 2`, return `1`.
   - Recursive Case:
     - Compute `T(n)` recursively as `T(n-1) + T(n-2) + T(n-3)`.
     - Store the computed value in `memo`.
     - Return the computed value.

<!-- # Complexity
* \u23F1\uFE0F Time Complexity: `O(n)` - for summing up the array.

* \uD83D\uDE80 Space Complexity: `O(1)` -->

**Code\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB**

**3\uFE0F\u20E3Iterative Approach (Dynamic Programming)\uD83D\uDE0E**

This approach uses an iterative dynamic programming technique to compute the Tribonacci numbers from `T(0)` up to `T(n)`.

**Detailed Steps:**
1. Initialize a list `dp` to store the Tribonacci numbers.
2. Base Cases:
   - If `n == 0`, return `0`.
   - If `n == 1` or `n == 2`, return `1`.
3. Fill in the `dp` list iteratively from `dp[3]` up to `dp[n]` using the recurrence relation:
   - `dp[i] = dp[i-1] + dp[i-2] + dp[i-3]` for `i >= 3`.
4. Return `dp[n]`, which is the N-th Tribonacci number.

<!-- **Time Complexity:** The time complexity of this solution is `O(n)` since we iterate `n` times to fill in the `dp` array. -->

<!-- # Complexity
* \u23F1\uFE0F Time Complexity: `O(n)` - for XORing all the numbers

* \uD83D\uDE80 Space Complexity: `O(1)` -->

**Code\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB**

**4\uFE0F\u20E3Space-Optimized Iterative Approach\uD83D\uDE0E**

This approach optimizes the space usage by keeping only the necessary previous Tribonacci numbers in variables (`a`, `b`, `c`) instead of storing all previous values in a list.

**Detailed Steps:**
1. Use three variables `a`, `b`, and `c` to keep track of the last three Tribonacci numbers (`T(n-3)`, `T(n-2)`, `T(n-1)`).
2. Base Cases:
   - If `n == 0`, return `0`.
   - If `n == 1` or `n == 2`, return `1`.
3. Update the variables iteratively from `3` up to `n` using the recurrence relation:
   - `next_trib = a + b + c`
   - Update `a`, `b`, `c` accordingly for the next iteration.
4. After the loop, `c` will contain `T(n)`, which is the N-th Tribonacci number.

<!-- # Complexity
* \u23F1\uFE0F Time Complexity: `O(n)` for iterating over the array and the sequence.

* \uD83D\uDE80 Space Complexity: `O(n)` for the hash table. -->

**Code\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB**

**\uD83D\uDCA1 I invite you to check out [my profile](https://leetcode.com/Mohammed_Raziullah_Ansari/) for detailed explanations and code for each method. Happy coding and learning! \uD83D\uDCDA**

_Explanation source: [original post](https://leetcode.com/problems/n-th-tribonacci-number/solutions/5064679/)_

```java
import java.util.*;

public class Solution1137_NThTribonacciNumber {
    public int tribonacci(int n) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1137_NThTribonacciNumberTest.java`](../../../../../../test/java/leetcode/dp/lc_1137_n_th_tribonacci_number/java/Solution1137_NThTribonacciNumberTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
