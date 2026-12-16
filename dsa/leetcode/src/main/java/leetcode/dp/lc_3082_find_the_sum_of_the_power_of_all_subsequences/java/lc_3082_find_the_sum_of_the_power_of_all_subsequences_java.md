<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3082 — Find the Sum of the Power of All Subsequences

### *Dynamic Programming · Array, Dynamic Programming, Knapsack Problem, 0-1 Knapsack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3082** | 🔴 Hard | Array, Dynamic Programming, Knapsack Problem, 0-1 Knapsack | [`Solution3082_FindTheSumOfThePowerOfAllSubsequences.java`](./Solution3082_FindTheSumOfThePowerOfAllSubsequences.java) | [Open Problem](https://leetcode.com/problems/find-the-sum-of-the-power-of-all-subsequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of length `n` and a **positive** integer `k`.

The **power** of an array of integers is defined as the number of subsequences with their sum **equal** to `k`.

Return _the**sum** of **power** of all subsequences of_ `nums` _._

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** nums = [1,2,3], k = 3 

**Output:** 6 

**Explanation:**

There are `5` subsequences of nums with non-zero power:

  * The subsequence `[_**1**_ ,_**2**_ ,_**3**_]` has `2` subsequences with `sum == 3`: `[1,2,_3_]` and `[_1_ ,_2_ ,3]`.
  * The subsequence `[_**1**_ ,2,_**3**_]` has `1` subsequence with `sum == 3`: `[1,2,_3_]`.
  * The subsequence `[1,_**2**_ ,_**3**_]` has `1` subsequence with `sum == 3`: `[1,2,_3_]`.
  * The subsequence `[_**1**_ ,_**2**_ ,3]` has `1` subsequence with `sum == 3`: `[_1_ ,_2_ ,3]`.
  * The subsequence `[1,2,_**3**_]` has `1` subsequence with `sum == 3`: `[1,2,_3_]`.



Hence the answer is `2 + 1 + 1 + 1 + 1 = 6`.

**Example 2:**

**Input:** nums = [2,3,3], k = 5 

**Output:** 4 

**Explanation:**

There are `3` subsequences of nums with non-zero power:

  * The subsequence `[_**2**_ ,_**3**_ ,_**3**_]` has 2 subsequences with `sum == 5`: `[_2_ ,3,_3_]` and `[_2_ ,_3_ ,3]`.
  * The subsequence `[_**2**_ ,3,_**3**_]` has 1 subsequence with `sum == 5`: `[_2_ ,3,_3_]`.
  * The subsequence `[_**2**_ ,_**3**_ ,3]` has 1 subsequence with `sum == 5`: `[_2_ ,_3_ ,3]`.



Hence the answer is `2 + 1 + 1 = 4`.

**Example 3:**

**Input:** nums = [1,2,3], k = 7 

**Output:** 0 

**Explanation:** There exists no subsequence with sum `7`. Hence all subsequences of nums have `power = 0`.

**Constraints:**

  * `1 <= n <= 100`
  * `1 <= nums[i] <= 10^4`
  * `1 <= k <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3082_FindTheSumOfThePowerOfAllSubsequences.java`](./Solution3082_FindTheSumOfThePowerOfAllSubsequences.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

`dp[i][v]` means the number of subsequence of `i` elements with sum of `v`.
For each value `a` and each current sum `v`,
we will have `dp[i][v] += dp[i - 1][v - a])`.

Finally for `dp[i][k]`,
for each `n - i`  other elements,
we can have it in or not in the subsequence,
so result is `SUM(dp[i][k] * 2 ^(n - i))`
<br>

**Complexity**

Time `O(nnk)`
Space `O(nk)`
<br>

**Java**

**C++**

**Python**

<br>

**Solution II**

In the first solution,
we count the number of element in sum,
then caculate pow of 2 for other in the end.
This idea mixed up some math and dp.

Inspired from @stanislav-iablokov \'s dfs [solution](https://leetcode.com/problems/find-the-sum-of-the-power-of-all-subsequences/discuss/4884094/PythonRust-Knapsack).
apply the Chinese QinJiuShao algoritme(\u79E6\u4E5D\u97F6\u7B97\u6CD5), also known as Horner\'s method.

Actually we can calculate the pow of 2 during the dp addition.
so the we don\'t need to count the number and can save the first dimension.
For each element `a`,
we can choose take it or not.
`dp[v] = dp[v] + d[v] + dp[v - a]`

`dp[v]` for the sequence not taking it,
`dp[v] + dp[v - a]` for the sequence taking it.

**Complexity**

Time `O(nk)`
Space `O(nk)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/find-the-sum-of-the-power-of-all-subsequences/solutions/4884226/)_

```java
import java.util.*;

public class Solution3082_FindTheSumOfThePowerOfAllSubsequences {
    public int sumOfPower(int[] nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3082_FindTheSumOfThePowerOfAllSubsequencesTest.java`](../../../../../../test/java/leetcode/dp/lc_3082_find_the_sum_of_the_power_of_all_subsequences/java/Solution3082_FindTheSumOfThePowerOfAllSubsequencesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
