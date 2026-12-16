<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2358 — Maximum Number of Groups Entering a Competition

### *Binary Search · Array, Math, Binary Search, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2358** | 🟡 Medium | Array, Math, Binary Search, Greedy | [`Solution2358_MaximumNumberOfGroupsEnteringACompetition.java`](./Solution2358_MaximumNumberOfGroupsEnteringACompetition.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-groups-entering-a-competition/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer array `grades` which represents the grades of students in a university. You would like to enter **all** these students into a competition in **ordered** non-empty groups, such that the ordering meets the following conditions:

  * The sum of the grades of students in the `i^th` group is **less than** the sum of the grades of students in the `(i + 1)^th` group, for all groups (except the last).
  * The total number of students in the `i^th` group is **less than** the total number of students in the `(i + 1)^th` group, for all groups (except the last).



Return _the**maximum** number of groups that can be formed_.

**Example 1:**
    
    
    **Input:** grades = [10,6,12,7,3,5]
    **Output:** 3
    **Explanation:** The following is a possible way to form 3 groups of students:
    - 1^st group has the students with grades = [12]. Sum of grades: 12. Student count: 1
    - 2^nd group has the students with grades = [6,7]. Sum of grades: 6 + 7 = 13. Student count: 2
    - 3^rd group has the students with grades = [10,3,5]. Sum of grades: 10 + 3 + 5 = 18. Student count: 3
    It can be shown that it is not possible to form more than 3 groups.
    

**Example 2:**
    
    
    **Input:** grades = [8,8]
    **Output:** 1
    **Explanation:** We can only form 1 group, since forming 2 groups would lead to an equal number of students in both groups.
    

**Constraints:**

  * `1 <= grades.length <= 10^5`
  * `1 <= grades[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2358_MaximumNumberOfGroupsEnteringACompetition.java`](./Solution2358_MaximumNumberOfGroupsEnteringACompetition.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

Sort all grades,
assign 1 student to the first group,
assign 2 student to the second group...
This can satify `i`th group < `i+1`th group for both size and sum.

So we need to find out the maximum result `k` that
`1 + 2 + ... + k <= n`

Prove:
Sort groups by size,
so the first group has size at least 1
so the second group has size at least 2
`k`th group has size at least k...

So we proved the upper bound of `k` and I gave a solution to achieve it.

**Complexity**

Time `O(sqrt(n))`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

<br>

**Solution 2: Binary Search**

`1 + 2 + ... + k <= n`
`k(k + 1) / 2 <= n`
We can binary search the biggest `k` that `k(k + 1) / 2 <= n`

Time `O(log1000)`
Space `O(1)`
**Java**

<br>

**Solution 3: Math**

`1 + 2 + ... + k <= n`
`k(k + 1) / 2 <= n`
`(k + 0.5)(k + 0.5) <= n * 2 + 0.25`
`k + 0.5 <= sqrt(n * 2 + 0.25)`
`k <= sqrt(n * 2 + 0.25) - 0.5`

Time `O(1)`
Space `O(1)`
**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-groups-entering-a-competition/solutions/2357789/)_

```java
import java.util.*;

public class Solution2358_MaximumNumberOfGroupsEnteringACompetition {
    public int maximumGroups(int[] grades) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2358_MaximumNumberOfGroupsEnteringACompetitionTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2358_maximum_number_of_groups_entering_a_competition/java/Solution2358_MaximumNumberOfGroupsEnteringACompetitionTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
