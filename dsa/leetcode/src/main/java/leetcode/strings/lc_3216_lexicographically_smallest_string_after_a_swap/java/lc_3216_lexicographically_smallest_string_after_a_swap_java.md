<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3216 — Lexicographically Smallest String After a Swap

### *Strings · String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3216** | 🟢 Easy | String, Greedy | [`Solution3216_LexicographicallySmallestStringAfterASwap.java`](./Solution3216_LexicographicallySmallestStringAfterASwap.java) | [Open Problem](https://leetcode.com/problems/lexicographically-smallest-string-after-a-swap/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` containing only digits, return the lexicographically smallest string that can be obtained after swapping **adjacent** digits in `s` with the same **parity** at most **once**.

Digits have the same parity if both are odd or both are even. For example, 5 and 9, as well as 2 and 4, have the same parity, while 6 and 9 do not.

**Example 1:**

**Input:** s = "45320"

**Output:** "43520"

**Explanation:**

`s[1] == '5'` and `s[2] == '3'` both have the same parity, and swapping them results in the lexicographically smallest string.

**Example 2:**

**Input:** s = "001"

**Output:** "001"

**Explanation:**

There is no need to perform a swap because `s` is already the lexicographically smallest.

**Constraints:**

  * `2 <= s.length <= 100`
  * `s` consists only of digits.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3216_LexicographicallySmallestStringAfterASwap.java`](./Solution3216_LexicographicallySmallestStringAfterASwap.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Dry Run few examples and observe how you can swap the values

***Easy Video Explanation***

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    O(N)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
    O(1)

**If you like the solution Please Upvote and subscribe to my youtube channel**

***It Motivates me to record more videos***

*Thank you* \uD83D\uDE00

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-smallest-string-after-a-swap/solutions/5473408/)_

```java
import java.util.*;

public class Solution3216_LexicographicallySmallestStringAfterASwap {
    public String getSmallestString(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3216_LexicographicallySmallestStringAfterASwapTest.java`](../../../../../../test/java/leetcode/strings/lc_3216_lexicographically_smallest_string_after_a_swap/java/Solution3216_LexicographicallySmallestStringAfterASwapTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
