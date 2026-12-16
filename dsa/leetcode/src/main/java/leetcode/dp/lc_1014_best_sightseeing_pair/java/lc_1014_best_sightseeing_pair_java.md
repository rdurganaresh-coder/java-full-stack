<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1014 — Best Sightseeing Pair

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1014** | 🟡 Medium | Array, Dynamic Programming | [`Solution1014_BestSightseeingPair_Approach1.java`](./Solution1014_BestSightseeingPair_Approach1.java) · [`Solution1014_BestSightseeingPair_Approach2.java`](./Solution1014_BestSightseeingPair_Approach2.java) · [`Solution1014_BestSightseeingPair_Approach3.java`](./Solution1014_BestSightseeingPair_Approach3.java) | [Open Problem](https://leetcode.com/problems/best-sightseeing-pair/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `values` where values[i] represents the value of the `i^th` sightseeing spot. Two sightseeing spots `i` and `j` have a **distance** `j - i` between them.

The score of a pair (`i < j`) of sightseeing spots is `values[i] + values[j] + i - j`: the sum of the values of the sightseeing spots, minus the distance between them.

Return _the maximum score of a pair of sightseeing spots_.

**Example 1:**
    
    
    **Input:** values = [8,1,5,2,6]
    **Output:** 11
    **Explanation:** i = 0, j = 2, values[i] + values[j] + i - j = 8 + 5 + 0 - 2 = 11
    

**Example 2:**
    
    
    **Input:** values = [1,2]
    **Output:** 2
    

**Constraints:**

  * `2 <= values.length <= 5 * 10^4`
  * `1 <= values[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1014_BestSightseeingPair_Approach1.java`](./Solution1014_BestSightseeingPair_Approach1.java)

```java
import java.util.*;

public class Solution1014_BestSightseeingPair_Approach1 {

    public int maxScoreSightseeingPair(int[] values) {
        int n = values.length;
        // Initialize an array to store the maximum left scores up to each index.
        int[] maxLeftScore = new int[n];
        // The left score at the first index is just the value of the first element.
        maxLeftScore[0] = values[0];

        int maxScore = 0;

        for (int i = 1; i < n; i++) {
            int currentRightScore = values[i] - i;
            // Update the maximum score by combining the best left score so far with the current right score.
            maxScore = Math.max(
                maxScore,
                maxLeftScore[i - 1] + currentRightScore
            );

            int currentLeftScore = values[i] + i;
            // Update the maximum left score up to the current index.
            maxLeftScore[i] = Math.max(maxLeftScore[i - 1], currentLeftScore);
        }

        return maxScore;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1014_BestSightseeingPair_Approach2.java`](./Solution1014_BestSightseeingPair_Approach2.java)

```java
import java.util.*;

public class Solution1014_BestSightseeingPair_Approach2 {

    public int maxScoreSightseeingPair(int[] values) {
        int n = values.length;

        // The left score is initially just the value of the first element.
        int maxLeftScore = values[0];

        int maxScore = 0;

        for (int i = 1; i < n; i++) {
            int currentRightScore = values[i] - i;
            // Update the maximum score by combining the best left score so far with the current right score.
            maxScore = Math.max(maxScore, maxLeftScore + currentRightScore);

            int currentLeftScore = values[i] + i;
            // Update the maximum left score up to the current index.
            maxLeftScore = Math.max(maxLeftScore, currentLeftScore);
        }

        return maxScore;
    }
}
```

### 💡 Approach 3: ✅ 🔥 BEATS 100% PROOF🔥|| 💡 CONCISE CODE ✅ || 🌟 JAVA || 🧑‍💻 BEGINNER FREINDLY — [`Solution1014_BestSightseeingPair_Approach3.java`](./Solution1014_BestSightseeingPair_Approach3.java)

#### 📝 Explanation

**📝 Proof**

---

---

**💡 Intuition**

---
<!-- Describe your first thoughts on how to solve this problem. -->
**The formula for the score is: `score = values[i] + values[j] + i - j`.**

**This can be rewritten as: `score = (values[i] + i) + (values[j] - j)`.**

**Here**

- `values[i] + i` represents the "potential" of the first sightseeing spot `i`.
- `values[j] - j` represents the "reduced" value of the second sightseeing spot `j` due to the distance penalty.

---

**🧠 Approach**

---
<!-- Describe your approach to solving the problem. -->
**1. Keep track of the maximum value of `values[i] + i` (denoted as `m`) as you iterate through the array.**

**2. For each index `j`**

- Calculate the score using the formula: `m + values[j] - j`.
- Update the maximum score (`ans`) based on the current score.
**3. Update m to be the maximum of its current value and `values[j] + j`, which accounts for the new index `j`.**

**4. Repeat this for all indices and return the maximum score.**

---

**🌟 Complexity**

---
**1. Time complexity**

<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- $$O(n)$$, as we only traverse the array once.
---
**2. Space complexity**

<!-- Add your space complexity here, e.g. $$O(n)$$ -->
- $$O(1)$$, as no extra space is used.

---

**🏷️ Concept of Tags Used**

---
**1. Greedy Algorithm**

- The solution uses a greedy approach by maintaining the best possible value (`m`) of `values[i] + i` up to the current index. At each step, it calculates the score for index `j` and updates `m` for future iterations.
**2. Array**

- The input is an array of integers, and the operations are performed using array indexing to calculate the required scores efficiently.
**3. Dynamic Programming Concept**

- Although this problem does not use a formal DP table, it employs a similar concept by maintaining the maximum value of `values[i] + i` dynamically as the iteration progresses.
**4. Two Pointers (Implicit)**

- The solution indirectly mimics a two-pointer-like behavior by keeping track of the best `i` for each `j` without explicitly using two pointers.

---

**📒 Code**

---

---

---

_Explanation source: [original post](https://leetcode.com/problems/best-sightseeing-pair/solutions/6190958/)_

```java
import java.util.*;

public class Solution1014_BestSightseeingPair_Approach3 {
    public int maxScoreSightseeingPair(int[] values) {
        int ans = Integer.MIN_VALUE;
        int m = values[0];

        for (int i = 1; i < values.length; i++) {
            if (values[i] - i + m > ans) 
                ans = values[i] - i + m;
            
            if (values[i] + i > m) 
                m = values[i] + i;
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1014_BestSightseeingPair_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1014_best_sightseeing_pair/java/Solution1014_BestSightseeingPair_Approach1Test.java)
- [`Solution1014_BestSightseeingPair_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1014_best_sightseeing_pair/java/Solution1014_BestSightseeingPair_Approach2Test.java)
- [`Solution1014_BestSightseeingPair_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1014_best_sightseeing_pair/java/Solution1014_BestSightseeingPair_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
