<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2584 — Split the Array to Make Coprime Products

### *Bit Manipulation & Math · Array, Hash Table, Math, Number Theory, Prime Factorization*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2584** | 🔴 Hard | Array, Hash Table, Math, Number Theory, Prime Factorization | [`Solution2584_SplitTheArrayToMakeCoprimeProducts.java`](./Solution2584_SplitTheArrayToMakeCoprimeProducts.java) | [Open Problem](https://leetcode.com/problems/split-the-array-to-make-coprime-products/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of length `n`.

A **split** at an index `i` where `0 <= i <= n - 2` is called **valid** if the product of the first `i + 1` elements and the product of the remaining elements are coprime.

  * For example, if `nums = [2, 3, 3]`, then a split at the index `i = 0` is valid because `2` and `9` are coprime, while a split at the index `i = 1` is not valid because `6` and `3` are not coprime. A split at the index `i = 2` is not valid because `i == n - 1`.



Return _the smallest index_`i` _at which the array can be split validly or_`-1` _if there is no such split_.

Two values `val1` and `val2` are coprime if `gcd(val1, val2) == 1` where `gcd(val1, val2)` is the greatest common divisor of `val1` and `val2`.

**Example 1:**

![](./images/lc_2584_split_the_array_to_make_coprime_products_img1.png)
    
    
    **Input:** nums = [4,7,8,15,3,5]
    **Output:** 2
    **Explanation:** The table above shows the values of the product of the first i + 1 elements, the remaining elements, and their gcd at each index i.
    The only valid split is at index 2.
    

**Example 2:**

![](./images/lc_2584_split_the_array_to_make_coprime_products_img2.png)
    
    
    **Input:** nums = [4,7,15,8,3,5]
    **Output:** -1
    **Explanation:** The table above shows the values of the product of the first i + 1 elements, the remaining elements, and their gcd at each index i.
    There is no valid split.
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^4`
  * `1 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2584_SplitTheArrayToMakeCoprimeProducts.java`](./Solution2584_SplitTheArrayToMakeCoprimeProducts.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Products of prefix and suffix elements are co-prime if prefix elements do not share any prime factors with suffix elements.

**Prime Intervals**

If element `i` shares the same prime as element `j`, we cannot split the array in `[i, j)` interval.

In this solution, we identify all such intervals, and look for a split point that does not belong to any interval.

> I initially came up with a more complicated solution - Count Primes (moved to the section below).

We record the first index of each prime. We then use a number line to record start (increment) and end (decrement) of each prime interval.

Finally, we do a line sweep, computing the prefix sum. When the prefix sum is zero - we\'ve found our split point.

**Factorization**
We do not need to track all primes for a number, only unique ones.

We only check numbers up to 1,000 (square root of maximum value).

If, after trying removing factors `[2 ... 1000]`, the number is greater than one - then that number is a (large) prime.

To speed it up, we can first generate primes < 1000 (e.g. using Sieve of Eratosthenes).

**C++**

**Count Primes**

We first count primes for the entire array (`right` counter). Then, we go left-to-right, count primes for the prefix (`left`).

We increment the number of `common` primes when we see a prime for the first time.

When `left` counter equals `right`, we decrement `common` (the prime now is only in the `left` array).

When `common` becomes zero - we can do the split.

**C++**

**Java**

_Explanation source: [original post](https://leetcode.com/problems/split-the-array-to-make-coprime-products/solutions/3258070/)_

```java
import java.util.*;

public class Solution2584_SplitTheArrayToMakeCoprimeProducts {
    public int findValidSplit(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2584_SplitTheArrayToMakeCoprimeProductsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2584_split_the_array_to_make_coprime_products/java/Solution2584_SplitTheArrayToMakeCoprimeProductsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
