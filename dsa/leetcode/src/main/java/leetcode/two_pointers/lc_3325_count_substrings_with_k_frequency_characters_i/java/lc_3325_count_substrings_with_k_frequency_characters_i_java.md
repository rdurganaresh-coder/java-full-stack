<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3325 — Count Substrings With K-Frequency Characters I

### *Sliding Window & Two Pointers · Hash Table, String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3325** | 🟡 Medium | Hash Table, String, Sliding Window | [`Solution3325_CountSubstringsWithKFrequencyCharactersI.java`](./Solution3325_CountSubstringsWithKFrequencyCharactersI.java) | [Open Problem](https://leetcode.com/problems/count-substrings-with-k-frequency-characters-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` and an integer `k`, return the total number of substrings of `s` where **at least one** character appears **at least** `k` times.

**Example 1:**

**Input:** s = "abacb", k = 2

**Output:** 4

**Explanation:**

The valid substrings are:

  * `"aba"` (character `'a'` appears 2 times).
  * `"abac"` (character `'a'` appears 2 times).
  * `"abacb"` (character `'a'` appears 2 times).
  * `"bacb"` (character `'b'` appears 2 times).



**Example 2:**

**Input:** s = "abcde", k = 1

**Output:** 15

**Explanation:**

All substrings are valid because every character appears at least once.

**Constraints:**

  * `1 <= s.length <= 3000`
  * `1 <= k <= s.length`
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3325_CountSubstringsWithKFrequencyCharactersI.java`](./Solution3325_CountSubstringsWithKFrequencyCharactersI.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

`(n + 1) * n // 2` substrings in total.
Find the number of substrings,
each char appears at most  `k - 1` times.
<br>

**Intuition2**

No problem **II** in the contest?
and submit it directly in next contest!
<br>

**Explanation**

Solve with sliding window:

Each iteration,
append `s[j]` on the right,
while `count[s[j]] >= k`,
move the left pointer until it\'s not.
count the substring ending with `s[j]` in the window.
remove them from result.
<br>

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

_Explanation source: [original post](https://leetcode.com/problems/count-substrings-with-k-frequency-characters-i/solutions/5939947/)_

```java
import java.util.*;

public class Solution3325_CountSubstringsWithKFrequencyCharactersI {
    public int numberOfSubstrings(String s, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3325_CountSubstringsWithKFrequencyCharactersITest.java`](../../../../../../test/java/leetcode/two_pointers/lc_3325_count_substrings_with_k_frequency_characters_i/java/Solution3325_CountSubstringsWithKFrequencyCharactersITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
