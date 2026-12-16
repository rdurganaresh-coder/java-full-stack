<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1798 — Maximum Number of Consecutive Values You Can Make

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1798** | 🟡 Medium | Array, Greedy, Sorting | [`Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake.java`](./Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-consecutive-values-you-can-make/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `coins` of length `n` which represents the `n` coins that you own. The value of the `i^th` coin is `coins[i]`. You can **make** some value `x` if you can choose some of your `n` coins such that their values sum up to `x`.

Return the _maximum number of consecutive integer values that you**can** **make** with your coins **starting** from and **including** _`0`.

Note that you may have multiple coins of the same value.

**Example 1:**
    
    
    **Input:** coins = [1,3]
    **Output:** 2
    **Explanation:** You can make the following values:
    - 0: take []
    - 1: take [1]
    You can make 2 consecutive integer values starting from 0.

**Example 2:**
    
    
    **Input:** coins = [1,1,1,4]
    **Output:** 8
    **Explanation:** You can make the following values:
    - 0: take []
    - 1: take [1]
    - 2: take [1,1]
    - 3: take [1,1,1]
    - 4: take [4]
    - 5: take [4,1]
    - 6: take [4,1,1]
    - 7: take [4,1,1,1]
    You can make 8 consecutive integer values starting from 0.

**Example 3:**
    
    
    **Input:** coins = [1,4,10,3,1]
    **Output:** 20

**Constraints:**

  * `coins.length == n`
  * `1 <= n <= 4 * 10^4`
  * `1 <= coins[i] <= 4 * 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Java Solution!!! — [`Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake.java`](./Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake.java)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-consecutive-values-you-can-make/solutions/8382870/)_

```java
import java.util.*;

public class Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake {
    public int getMaximumConsecutive(int[] coins) {
        Arrays.sort(coins);
        int res = 1;
        for(int a : coins)
            {
                if(a>res)break;
                res+=a;
            }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1798_MaximumNumberOfConsecutiveValuesYouCanMakeTest.java`](../../../../../../test/java/leetcode/arrays/lc_1798_maximum_number_of_consecutive_values_you_can_make/java/Solution1798_MaximumNumberOfConsecutiveValuesYouCanMakeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
