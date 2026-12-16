<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3261 — Count Substrings That Satisfy K-Constraint II

### *Binary Search · Array, String, Binary Search, Sliding Window, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3261** | 🔴 Hard | Array, String, Binary Search, Sliding Window, Prefix Sum | [`Solution3261_CountSubstringsThatSatisfyKConstraintIi.java`](./Solution3261_CountSubstringsThatSatisfyKConstraintIi.java) | [Open Problem](https://leetcode.com/problems/count-substrings-that-satisfy-k-constraint-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **binary** string `s` and an integer `k`.

You are also given a 2D integer array `queries`, where `queries[i] = [l_i, r_i]`.

A **binary string** satisfies the **k-constraint** if **either** of the following conditions holds:

  * The number of `0`'s in the string is at most `k`.
  * The number of `1`'s in the string is at most `k`.



Return an integer array `answer`, where `answer[i]` is the number of substrings of `s[l_i..r_i]` that satisfy the **k-constraint**.

**Example 1:**

**Input:** s = "0001111", k = 2, queries = [[0,6]]

**Output:** [26]

**Explanation:**

For the query `[0, 6]`, all substrings of `s[0..6] = "0001111"` satisfy the k-constraint except for the substrings `s[0..5] = "000111"` and `s[0..6] = "0001111"`.

**Example 2:**

**Input:** s = "010101", k = 1, queries = [[0,5],[1,4],[2,3]]

**Output:** [15,9,3]

**Explanation:**

The substrings of `s` with a length greater than 3 do not satisfy the k-constraint.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`.
  * `1 <= k <= s.length`
  * `1 <= queries.length <= 10^5`
  * `queries[i] == [l_i, r_i]`
  * `0 <= l_i <= r_i < s.length`
  * All queries are distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3261_CountSubstringsThatSatisfyKConstraintIi.java`](./Solution3261_CountSubstringsThatSatisfyKConstraintIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

**Find <i>end<sub>i</sub></i>**

- Try to find feasible end for each start of the string, that is, for each `i`,
  find its corresponding <b><i>end<sub>i</sub></i></b>, making substring between <b>[<i>i</i>, <i>end<sub>i</sub></i>]</b> satisfying the requirement of `k`
- For example: `s = "010101"`, `k = 1`, we can find <b><i>end<sub>i</sub></i></b> = `{2, 3, 4, 5, 5, 5}`
- And we can plot the points on the graph, like this:

- Instead of the nested for-loop approach which is O(n<sup>2</sup>),
  we can use the <b>sliding-window</b> approace which is O(n)

**Query**

- We can easily count the points for a query `(start, end)` in the region surrounded by:
  - i <= <i>end<sub>i</sub></i>
  - i >= `start`
  - <i>end<sub>i</sub></i> <= `end`
- For example, for the query `(0, 4)`, we have:

- `3 + 3 + 3 + 2 + 1 = 12`

**Threashold**

- Actually, we can separate the points into 2 groups, like this:

- We can find a threshold `th` such that first <i>end<sub>i</sub></i> (from 0 to n-1) >= `end`
- There are different ways to find the `th`:
  - Checking every <i>end<sub>i</sub></i> for each `i` from 0 to n-1 one by one => O(n)
  - Binary-search approach => O(logn)
  - Pre-computed approach, use `thresholdEndWith` to keep values as:
    for each `i`, find minimum `j`, such that <i>end<sub>j</sub></i> >= `i`,
\t`thresholdEndWith` can be computed by <b>sliding-window</b> approach
\t=> O(1)
- Since <i>end<sub>i</sub></i> is non-decreasing, for each `i >= th`, <i>end<sub>i</sub></i> >= `end`,
  that is, <i>end<sub>i</sub></i> must be limited by `end` for each `i >= th`
- So the right (blue-background) part must be a triangle,
  we can easily count the points with the mathematical formula

**PreSum**

- To count the points in the left (pink-background) part,
  we can sum up every <i>end<sub>i</sub></i> where `start <= i < th` for each query
- But it is a O(n) approach for each query, that is to say it is a O(n<sup>2</sup>) approach for the solution
- A better way is the <b>PreSum</b>, the points in pink region can be done in O(1)

**Main solution**

-

**Complexity**

Time complexity: O(N + M)
Space complexity for computing: O(N)
Space complexity for answer: O(M)

where `N` is the length of `s`, and `M` is the length of `queries`

**Source Code**

_Explanation source: [original post](https://leetcode.com/problems/count-substrings-that-satisfy-k-constraint-ii/solutions/5655450/)_

```java
import java.util.*;

public class Solution3261_CountSubstringsThatSatisfyKConstraintIi {
    public long[] countKConstraintSubstrings(String s, int k, int[][] queries) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3261_CountSubstringsThatSatisfyKConstraintIiTest.java`](../../../../../../test/java/leetcode/binary_search/lc_3261_count_substrings_that_satisfy_k_constraint_ii/java/Solution3261_CountSubstringsThatSatisfyKConstraintIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
