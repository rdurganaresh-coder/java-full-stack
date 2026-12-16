<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2834 — Find the Minimum Possible Sum of a Beautiful Array

### *Bit Manipulation & Math · Math, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2834** | 🟡 Medium | Math, Greedy | [`Solution2834_FindTheMinimumPossibleSumOfABeautifulArray.java`](./Solution2834_FindTheMinimumPossibleSumOfABeautifulArray.java) | [Open Problem](https://leetcode.com/problems/find-the-minimum-possible-sum-of-a-beautiful-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given positive integers `n` and `target`.

An array `nums` is **beautiful** if it meets the following conditions:

  * `nums.length == n`.
  * `nums` consists of pairwise **distinct** **positive** integers.
  * There doesn't exist two **distinct** indices, `i` and `j`, in the range `[0, n - 1]`, such that `nums[i] + nums[j] == target`.



Return _the**minimum** possible sum that a beautiful array could have modulo _`10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 2, target = 3
    **Output:** 4
    **Explanation:** We can see that nums = [1,3] is beautiful.
    - The array nums has length n = 2.
    - The array nums consists of pairwise distinct positive integers.
    - There doesn't exist two distinct indices, i and j, with nums[i] + nums[j] == 3.
    It can be proven that 4 is the minimum possible sum that a beautiful array could have.
    

**Example 2:**
    
    
    **Input:** n = 3, target = 3
    **Output:** 8
    **Explanation:** We can see that nums = [1,3,4] is beautiful.
    - The array nums has length n = 3.
    - The array nums consists of pairwise distinct positive integers.
    - There doesn't exist two distinct indices, i and j, with nums[i] + nums[j] == 3.
    It can be proven that 8 is the minimum possible sum that a beautiful array could have.
    

**Example 3:**
    
    
    **Input:** n = 1, target = 1
    **Output:** 1
    **Explanation:** We can see, that nums = [1] is beautiful.
    

**Constraints:**

  * `1 <= n <= 10^9`
  * `1 <= target <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2834_FindTheMinimumPossibleSumOfABeautifulArray.java`](./Solution2834_FindTheMinimumPossibleSumOfABeautifulArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Solution 1: Brute Force**

Use a hashset `seen` to save all selected for beautiful array.

**Python**

Time `O(n + target)`
Space `O(n)`
<br>

**Solution 2: a bit Math**

`k = target / 2` is the middle of taregt.
If `n <= k`,
we pick `[1,2,3,...,n]` as the beautiful array.
`n + (n - 1) < k + k <= target`,
so no problem,
the sum is `n * (n + 1) / 2`.

If `n > k`,
we pick `[1,2,3,...,k] + [taregt, target + 1, .... , taregt + n - k - 1]`
The sum of first part is `k * (k + 1) / 2`,
The sum of second part is `(target + target + n - k - 1) * (n - k) / 2`,

Time `O(1)`, Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-possible-sum-of-a-beautiful-array/solutions/3965206/)_

```java
import java.util.*;

public class Solution2834_FindTheMinimumPossibleSumOfABeautifulArray {
    public int minimumPossibleSum(int n, int target) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2834_FindTheMinimumPossibleSumOfABeautifulArrayTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2834_find_the_minimum_possible_sum_of_a_beautiful_array/java/Solution2834_FindTheMinimumPossibleSumOfABeautifulArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
