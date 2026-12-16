<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2222 — Number of Ways to Select Buildings

### *Dynamic Programming · String, Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2222** | 🟡 Medium | String, Dynamic Programming, Prefix Sum | [`Solution2222_NumberOfWaysToSelectBuildings.java`](./Solution2222_NumberOfWaysToSelectBuildings.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-to-select-buildings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** binary string `s` which represents the types of buildings along a street where:

  * `s[i] = '0'` denotes that the `i^th` building is an office and
  * `s[i] = '1'` denotes that the `i^th` building is a restaurant.



As a city official, you would like to **select** 3 buildings for random inspection. However, to ensure variety, **no two consecutive** buildings out of the **selected** buildings can be of the same type.

  * For example, given `s = "0 _**0**_ 1 _**1**_ 0 _**1**_ "`, we cannot select the `1^st`, `3^rd`, and `5^th` buildings as that would form `"0** _11_** "` which is **not** allowed due to having two consecutive buildings of the same type.



Return _the**number of valid ways** to select 3 buildings._

**Example 1:**
    
    
    **Input:** s = "001101"
    **Output:** 6
    **Explanation:** 
    The following sets of indices selected are valid:
    - [0,2,4] from "_**0**_ 0** _1_** 1** _0_** 1" forms "010"
    - [0,3,4] from "_**0**_ 01 _**10**_ 1" forms "010"
    - [1,2,4] from "0 _**01**_ 1 _**0**_ 1" forms "010"
    - [1,3,4] from "0 _**0**_ 1 _**10**_ 1" forms "010"
    - [2,4,5] from "00 _**1**_ 1 _**01**_ " forms "101"
    - [3,4,5] from "001 _**101**_ " forms "101"
    No other selection is valid. Thus, there are 6 total ways.
    

**Example 2:**
    
    
    **Input:** s = "11100"
    **Output:** 0
    **Explanation:** It can be shown that there are no valid selections.
    

**Constraints:**

  * `3 <= s.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2222_NumberOfWaysToSelectBuildings.java`](./Solution2222_NumberOfWaysToSelectBuildings.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Traverse the input `s`:
1. If encontering `0`, count subsequences ending at current `0`: `0`, `10` and `010`\'s; The number of `10` depends on how many `1`s before current `0`, and the number of `010` depends on how many `01` before current `0`;

Similarly,

2. If encontering `1`, count subsequences ending at current `1`:  `1`, `01` and `101`\'s; The number of `01` depends on how many `0`s before current `1`, and the number of `101` depends on how many `10` before current `1`.

**Analysis:**

Time: `O(n)`, space: `O(1)`, where `n = s.length()`.

----

**Follow-up**
What if the city official would like to select `k`, instead of `3`, buildings?

Traverse the input `s`:
1. If encontering `0`, count subsequences ending at current `0`:  `0`, `10` and `010`, `1010`\'s, ...,; The number of `10` depends on how many `1`s before current `0`, the number of `010` depends on how many `01` before current `0`, and the number of `1010` depends on how many `101` before current `0`...;

Similarly,

2. If encontering `1`, count subsequences ending at current `1`:  `1`, `01`, `101`, and `0101`\'s; The number of `01` depends on how many `0`s before current `1`, the number of `101` depends on how many `10` before current `1`, and the number of `0101` depends on how many `010` before current `1`...
3. We can observe the above patterns and use a 2-D array `ways` to record the corresponding subsequences, e.g.,

\t ways[0][0] - number of `0`\'s;
\t ways[1][0] - number of `10`\'s;
\t ways[2][0] - number of `010`\'s;
\t ways[3][0] - number of `1010`\'s;
\t ...
\t ways[0][1] - number of `1`\'s;
\t ways[1][1] - number of `01`\'s;
\t ways[2][1] - number of `101`\'s;
\t ways[3][1] - number of `0101`\'s;
\t ...
\t

**Analysis:**

Time: `O(k * n)`, space: `O(k)`, where `n = s.length()`.

**Do let me know** if you have an algorithm better than `O(k * n)` time or `O(k)` space for the follow-up.

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-select-buildings/solutions/1907179/)_

```java
import java.util.*;

public class Solution2222_NumberOfWaysToSelectBuildings {
    public long numberOfWays(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2222_NumberOfWaysToSelectBuildingsTest.java`](../../../../../../test/java/leetcode/dp/lc_2222_number_of_ways_to_select_buildings/java/Solution2222_NumberOfWaysToSelectBuildingsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
