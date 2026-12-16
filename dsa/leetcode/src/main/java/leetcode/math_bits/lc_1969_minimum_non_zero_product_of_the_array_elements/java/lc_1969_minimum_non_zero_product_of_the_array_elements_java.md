<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1969 — Minimum Non-Zero Product of the Array Elements

### *Bit Manipulation & Math · Math, Greedy, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1969** | 🟡 Medium | Math, Greedy, Recursion | [`Solution1969_MinimumNonZeroProductOfTheArrayElements.java`](./Solution1969_MinimumNonZeroProductOfTheArrayElements.java) | [Open Problem](https://leetcode.com/problems/minimum-non-zero-product-of-the-array-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer `p`. Consider an array `nums` (**1-indexed**) that consists of the integers in the **inclusive** range `[1, 2^p - 1]` in their binary representations. You are allowed to do the following operation **any** number of times:

  * Choose two elements `x` and `y` from `nums`.
  * Choose a bit in `x` and swap it with its corresponding bit in `y`. Corresponding bit refers to the bit that is in the **same position** in the other integer.



For example, if `x = 11 _0_ 1` and `y = 00 _1_ 1`, after swapping the `2^nd` bit from the right, we have `x = 11 _1_ 1` and `y = 00 _0_ 1`.

Find the **minimum non-zero** product of `nums` after performing the above operation **any** number of times. Return _this product_ _**modulo** _`10^9 + 7`.

**Note:** The answer should be the minimum product **before** the modulo operation is done.

**Example 1:**
    
    
    **Input:** p = 1
    **Output:** 1
    **Explanation:** nums = [1].
    There is only one element, so the product equals that element.
    

**Example 2:**
    
    
    **Input:** p = 2
    **Output:** 6
    **Explanation:** nums = [01, 10, 11].
    Any swap would either make the product 0 or stay the same.
    Thus, the array product of 1 * 2 * 3 = 6 is already minimized.
    

**Example 3:**
    
    
    **Input:** p = 3
    **Output:** 1512
    **Explanation:** nums = [001, 010, 011, 100, 101, 110, 111]
    - In the first operation we can swap the leftmost bit of the second and fifth elements.
        - The resulting array is [001, _1_ 10, 011, 100, _0_ 01, 110, 111].
    - In the second operation we can swap the middle bit of the third and fourth elements.
        - The resulting array is [001, 110, 0 _0_ 1, 1 _1_ 0, 001, 110, 111].
    The array product is 1 * 6 * 1 * 6 * 1 * 6 * 7 = 1512, which is the minimum possible product.
    

**Constraints:**

  * `1 <= p <= 60`

---

## ☕ Java Solutions

### 💡 Approach 1: The Bro-Approved $O(\log N)$ Modular Power Solution for Min Non-Zero Product 💯 — [`Solution1969_MinimumNonZeroProductOfTheArrayElements.java`](./Solution1969_MinimumNonZeroProductOfTheArrayElements.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-non-zero-product-of-the-array-elements/solutions/7281781/)_

```java
import java.util.*;

public class Solution1969_MinimumNonZeroProductOfTheArrayElements {
    
    private static final long N=1000_000_007;
    public int minNonZeroProduct(int p) {
        long max=(1L<<p)-1;
        long power=(max-1)/2;
        long ways=pow(max-1,power);

        return (int)((max%N*ways)%N);
    }
    private long pow(long p,long a){
    long result=1;
    p%=N;
    while(a>0){
        if(a%2==1){
            result=(result*p)%N;
        }
        p=(p*p)%N;
        a/=2;
    }
    return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1969_MinimumNonZeroProductOfTheArrayElementsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1969_minimum_non_zero_product_of_the_array_elements/java/Solution1969_MinimumNonZeroProductOfTheArrayElementsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
