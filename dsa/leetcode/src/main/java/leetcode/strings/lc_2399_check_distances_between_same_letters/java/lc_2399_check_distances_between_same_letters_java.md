<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2399 — Check Distances Between Same Letters

### *Strings · Array, Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2399** | 🟢 Easy | Array, Hash Table, String | [`Solution2399_CheckDistancesBetweenSameLetters.java`](./Solution2399_CheckDistancesBetweenSameLetters.java) | [Open Problem](https://leetcode.com/problems/check-distances-between-same-letters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `s` consisting of only lowercase English letters, where each letter in `s` appears **exactly** **twice**. You are also given a **0-indexed** integer array `distance` of length `26`.

Each letter in the alphabet is numbered from `0` to `25` (i.e. `'a' -> 0`, `'b' -> 1`, `'c' -> 2`, ... , `'z' -> 25`).

In a **well-spaced** string, the number of letters between the two occurrences of the `i^th` letter is `distance[i]`. If the `i^th` letter does not appear in `s`, then `distance[i]` can be **ignored**.

Return `true` _if_`s` _is a**well-spaced** string, otherwise return _`false`.

**Example 1:**
    
    
    **Input:** s = "abaccb", distance = [1,3,0,5,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0]
    **Output:** true
    **Explanation:**
    - 'a' appears at indices 0 and 2 so it satisfies distance[0] = 1.
    - 'b' appears at indices 1 and 5 so it satisfies distance[1] = 3.
    - 'c' appears at indices 3 and 4 so it satisfies distance[2] = 0.
    Note that distance[3] = 5, but since 'd' does not appear in s, it can be ignored.
    Return true because s is a well-spaced string.
    

**Example 2:**
    
    
    **Input:** s = "aa", distance = [1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0]
    **Output:** false
    **Explanation:**
    - 'a' appears at indices 0 and 1 so there are zero letters between them.
    Because distance[0] = 1, s is not a well-spaced string.
    

**Constraints:**

  * `2 <= s.length <= 52`
  * `s` consists only of lowercase English letters.
  * Each letter appears in `s` exactly twice.
  * `distance.length == 26`
  * `0 <= distance[i] <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2399_CheckDistancesBetweenSameLetters.java`](./Solution2399_CheckDistancesBetweenSameLetters.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Track First Position**

**C++**

**Check Second Position**

Thanks [SunnyvaleCA](https://leetcode.com/SunnyvaleCA/) for the idea. The approach above would not work if we change the problem to allow a single letter.

Instead, when we encounter `s[i]` letter for the first time, we can check that `s[i] == s[i + d + 1]`, where `d` is the distance for that letter.

After that, we set the distance to `-1`, so it would work for the second letter (it will be checked against itself).

**Java**

**C++**

_Explanation source: [original post](https://leetcode.com/problems/check-distances-between-same-letters/solutions/2527292/)_

```java
import java.util.*;

public class Solution2399_CheckDistancesBetweenSameLetters {
    public boolean checkDistances(String s, int[] distance) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2399_CheckDistancesBetweenSameLettersTest.java`](../../../../../../test/java/leetcode/strings/lc_2399_check_distances_between_same_letters/java/Solution2399_CheckDistancesBetweenSameLettersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
