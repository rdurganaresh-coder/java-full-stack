<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2830 — Maximize the Profit as the Salesman

### *Dynamic Programming · Array, Hash Table, Binary Search, Dynamic Programming, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2830** | 🟡 Medium | Array, Hash Table, Binary Search, Dynamic Programming, Sorting | [`Solution2830_MaximizeTheProfitAsTheSalesman.java`](./Solution2830_MaximizeTheProfitAsTheSalesman.java) | [Open Problem](https://leetcode.com/problems/maximize-the-profit-as-the-salesman/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` representing the number of houses on a number line, numbered from `0` to `n - 1`.

Additionally, you are given a 2D integer array `offers` where `offers[i] = [start_i, end_i, gold_i]`, indicating that `i^th` buyer wants to buy all the houses from `start_i` to `end_i` for `gold_i` amount of gold.

As a salesman, your goal is to **maximize** your earnings by strategically selecting and selling houses to buyers.

Return _the maximum amount of gold you can earn_.

**Note** that different buyers can't buy the same house, and some houses may remain unsold.

**Example 1:**
    
    
    **Input:** n = 5, offers = [[0,0,1],[0,2,2],[1,3,2]]
    **Output:** 3
    **Explanation:** There are 5 houses numbered from 0 to 4 and there are 3 purchase offers.
    We sell houses in the range [0,0] to 1^st buyer for 1 gold and houses in the range [1,3] to 3^rd buyer for 2 golds.
    It can be proven that 3 is the maximum amount of gold we can achieve.
    

**Example 2:**
    
    
    **Input:** n = 5, offers = [[0,0,1],[0,2,10],[1,3,2]]
    **Output:** 10
    **Explanation:** There are 5 houses numbered from 0 to 4 and there are 3 purchase offers.
    We sell houses in the range [0,2] to 2^nd buyer for 10 golds.
    It can be proven that 10 is the maximum amount of gold we can achieve.
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `1 <= offers.length <= 10^5`
  * `offers[i].length == 3`
  * `0 <= start_i <= end_i <= n - 1`
  * `1 <= gold_i <= 10^3`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2830_MaximizeTheProfitAsTheSalesman.java`](./Solution2830_MaximizeTheProfitAsTheSalesman.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Easier version of [1235. Maximum Profit in Job Scheduling](https://leetcode.com/problems/maximum-profit-in-job-scheduling/discuss/409009/JavaC%2B%2BPython-DP-Solution),
we use dp to solve this problem.

`dp[i]` means the maximum golds for `i` first house,
Initially `dp[0] = 0`,
no house sold no money.

Since the `O(mlogm)` solution is detailed given in the link above,
not the scope for this post,
we will discuss `O(n + m)` solution here.
<br>

**Explanation**

Firstlywe itearate `offers`,
and arange `offers` in a list `m`,
where `m[end]` is the list of offers ending at `end`.

Secondly we go through `end` from `1` to `n`,
For each `end`,
we initialize `dp[end] = dp[end - 1]`,
since we can remain the `end`th house.
Then we check each offer ending at `end`,
we update `dp[end] = max(dp[end], dp[start] + gold)`

Finally we return `dp[n]` as result.
<br>

**Complexity**

Time `O(n + offers)`
Space `O(offers)`
<br>

**Java**

**C++**

**Python**

<br>

**More DP problems**

Here is small DP problem list.
Good luck and have fun.
- 2830. [Maximize the Profit as the Salesman](https://leetcode.com/problems/maximize-the-profit-as-the-salesman/discuss/3934188/JavaC%2B%2BPython-DP)
- 2008. [Maximum Earnings From Taxi](https://leetcode.com/problems/maximum-earnings-from-taxi/discuss/1470941/JavaC%2B%2BPython-DP-solution)
- 1751. [Maximum Number of Events That Can Be Attended II](https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended-ii/discuss/1052581/Python-DP)
- 1235. [Maximum Profit in Job Scheduling](https://leetcode.com/problems/maximum-profit-in-job-scheduling/discuss/409009/Python-DP-Solution)
<br>

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-profit-as-the-salesman/solutions/3934188/)_

```java
import java.util.*;

public class Solution2830_MaximizeTheProfitAsTheSalesman {
    public int maximizeTheProfit(int n, List<List<Integer>> offers) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2830_MaximizeTheProfitAsTheSalesmanTest.java`](../../../../../../test/java/leetcode/dp/lc_2830_maximize_the_profit_as_the_salesman/java/Solution2830_MaximizeTheProfitAsTheSalesmanTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
