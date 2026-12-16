<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2928 — Distribute Candies Among Children I

### *Bit Manipulation & Math · Math, Combinatorics, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2928** | 🟢 Easy | Math, Combinatorics, Enumeration | [`Solution2928_DistributeCandiesAmongChildrenI.java`](./Solution2928_DistributeCandiesAmongChildrenI.java) | [Open Problem](https://leetcode.com/problems/distribute-candies-among-children-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two positive integers `n` and `limit`.

Return _the**total number** of ways to distribute _`n` _candies among_`3` _children such that no child gets more than_`limit` _candies._

**Example 1:**
    
    
    **Input:** n = 5, limit = 2
    **Output:** 3
    **Explanation:** There are 3 ways to distribute 5 candies such that no child gets more than 2 candies: (1, 2, 2), (2, 1, 2) and (2, 2, 1).
    

**Example 2:**
    
    
    **Input:** n = 3, limit = 3
    **Output:** 10
    **Explanation:** There are 10 ways to distribute 3 candies such that no child gets more than 3 candies: (0, 0, 3), (0, 1, 2), (0, 2, 1), (0, 3, 0), (1, 0, 2), (1, 1, 1), (1, 2, 0), (2, 0, 1), (2, 1, 0) and (3, 0, 0).
    

**Constraints:**

  * `1 <= n <= 50`
  * `1 <= limit <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: [Maths Solution 🔥] | Beginner Friendly Explanation🚀 | Java, Python, C++, JavaScript — [`Solution2928_DistributeCandiesAmongChildrenI.java`](./Solution2928_DistributeCandiesAmongChildrenI.java)

#### 📝 Explanation

**💡 Intuition**

To distribute `n` candies among 3 children such that no one gets more than `limit`, we can **fix candies for the first child** and then count how many valid values the **second child** can get such that the **third child** also stays within limit.

---

**🧠 Approach**

* Loop over possible values for the **first child** from `max(0, n - 2 * limit)` to `min(n, limit)`.
* For each such fixed value, compute remaining candies `N = n - i`.
* Then find valid range of candies for the **second child** so that **third child** automatically remains in \[0, limit].
* Count all valid combinations of second and third children.

---

**⏱️ Complexity**

* **Time complexity:** $O(limit)$
* **Space complexity:** $O(1)$

---

_Explanation source: [original post](https://leetcode.com/problems/distribute-candies-among-children-i/solutions/6801630/)_

```java
import java.util.*;

public class Solution2928_DistributeCandiesAmongChildrenI {
    public int distributeCandies(int n, int limit) {
        int min = Math.max(0, n - 2 * limit); // Minimum candies first child can take
        int max = Math.min(n, limit);         // Maximum candies first child can take
        int ways = 0;

        for (int i = min; i <= max; i++) {
            int N = n - i; // Remaining candies after giving i to first child

            int minCh2 = Math.max(0, N - limit);  // Minimum for second child
            int maxCh2 = Math.min(N, limit);      // Maximum for second child

            ways += maxCh2 - minCh2 + 1; // Valid combinations for second and third child
        }

        return ways;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2928_DistributeCandiesAmongChildrenITest.java`](../../../../../../test/java/leetcode/math_bits/lc_2928_distribute_candies_among_children_i/java/Solution2928_DistributeCandiesAmongChildrenITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
