<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2829 — Determine the Minimum Sum of a k-avoiding Array

### *Bit Manipulation & Math · Math, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2829** | 🟡 Medium | Math, Greedy | [`Solution2829_DetermineTheMinimumSumOfAKAvoidingArray.java`](./Solution2829_DetermineTheMinimumSumOfAKAvoidingArray.java) | [Open Problem](https://leetcode.com/problems/determine-the-minimum-sum-of-a-k-avoiding-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers, `n` and `k`.

An array of **distinct** positive integers is called a **k-avoiding** array if there does not exist any pair of distinct elements that sum to `k`.

Return _the**minimum** possible sum of a k-avoiding array of length _`n`.

**Example 1:**
    
    
    **Input:** n = 5, k = 4
    **Output:** 18
    **Explanation:** Consider the k-avoiding array [1,2,4,5,6], which has a sum of 18.
    It can be proven that there is no k-avoiding array with a sum less than 18.
    

**Example 2:**
    
    
    **Input:** n = 2, k = 6
    **Output:** 3
    **Explanation:** We can construct the array [1,2], which has a sum of 3.
    It can be proven that there is no k-avoiding array with a sum less than 3.
    

**Constraints:**

  * `1 <= n, k <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2829_DetermineTheMinimumSumOfAKAvoidingArray.java`](./Solution2829_DetermineTheMinimumSumOfAKAvoidingArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The task requires finding a sequence of numbers with a given quantity of numbers while ensuring two criteria:

1. There are no pairs of numbers with a sum equal to $k$
2. The sum of the sequence is minimized.

To begin with, let\'s identify pairs of numbers whose sum equals $k$:

- These pairs consist of numbers smaller than $k$
- They follow this pattern: $(k-1, 1)$, $(k-2, 2)$, $(k-3, 3)$, and so on, up to $((k/2)-1, (k/2)+1)$.

Now, let\'s define $middle = k/2$. It becomes evident that pairs of numbers with a sum equal to $k$ will include one number smaller than $middle$ and another larger than $middle$.

The task necessitates finding a sequence with the lowest possible sum while ensuring that pairs of numbers with a sum equal to $k$ are not present. To achieve this:

> *We will select all numbers smaller than $middle$ and exclude any greater than $middle$ (ensuring they are less than $k$).*

If we consider the range of numbers from $1$ to $k$, we can address different scenarios where $n$ can fall:

1. If $n \u2264 middle$, we include all numbers from $1$ to $n$.
2. If $middle < n < k$, we calculate the count of numbers greater than $middle$ but less than $k$. We then incorporate the corresponding quantity of numbers larger than $k$.

For instance, when $k = 7$ and $n = 5$:

- In this case, $middle = 3$, and pairs of numbers with a sum equal to $7$ include $(1, 6)$, $(2, 5)$, $(3, 4)$.
- We include all numbers less than or equal to $middle$, which is from $1$ to $3$. At this point, we already have $3$ numbers in the sequence, but $n = 5$. Therefore, we still require $2$ more numbers.
- In this scenario, we select $2$ numbers greater than or equal to $k$ to ensure the minimum sum. These numbers would be $7$ and $8$. This choice is made because selecting $2$ numbers from the range $(middle, k-1)$ (in this case is $(4, 6)$) would create a pair with a sum equal to $k(7)$, which does not satisfy the problem\'s requirements.

**Complexity**

- Time complexity: $$O(1)$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/determine-the-minimum-sum-of-a-k-avoiding-array/solutions/3934616/)_

```java
import java.util.*;

public class Solution2829_DetermineTheMinimumSumOfAKAvoidingArray {
    public int minimumSum(int n, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2829_DetermineTheMinimumSumOfAKAvoidingArrayTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2829_determine_the_minimum_sum_of_a_k_avoiding_array/java/Solution2829_DetermineTheMinimumSumOfAKAvoidingArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
