<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2156 — Find Substring With Given Hash Value

### *Sliding Window & Two Pointers · String, Sliding Window, Rolling Hash, Hash Function*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2156** | 🔴 Hard | String, Sliding Window, Rolling Hash, Hash Function | [`Solution2156_FindSubstringWithGivenHashValue.java`](./Solution2156_FindSubstringWithGivenHashValue.java) | [Open Problem](https://leetcode.com/problems/find-substring-with-given-hash-value/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The hash of a **0-indexed** string `s` of length `k`, given integers `p` and `m`, is computed using the following function:

  * `hash(s, p, m) = (val(s[0]) * p^0 + val(s[1]) * p^1 + ... + val(s[k-1]) * p^k-1) mod m`.



Where `val(s[i])` represents the index of `s[i]` in the alphabet from `val('a') = 1` to `val('z') = 26`.

You are given a string `s` and the integers `power`, `modulo`, `k`, and `hashValue.` Return `sub`,_the**first** **substring** of _`s` _of length_`k` _such that_`hash(sub, power, modulo) == hashValue`.

The test cases will be generated such that an answer always **exists**.

A **substring** is a contiguous non-empty sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "leetcode", power = 7, modulo = 20, k = 2, hashValue = 0
    **Output:** "ee"
    **Explanation:** The hash of "ee" can be computed to be hash("ee", 7, 20) = (5 * 1 + 5 * 7) mod 20 = 40 mod 20 = 0. 
    "ee" is the first substring of length 2 with hashValue 0. Hence, we return "ee".
    

**Example 2:**
    
    
    **Input:** s = "fbxzaad", power = 31, modulo = 100, k = 3, hashValue = 32
    **Output:** "fbx"
    **Explanation:** The hash of "fbx" can be computed to be hash("fbx", 31, 100) = (6 * 1 + 2 * 31 + 24 * 31^2) mod 100 = 23132 mod 100 = 32. 
    The hash of "bxz" can be computed to be hash("bxz", 31, 100) = (2 * 1 + 24 * 31 + 26 * 31^2) mod 100 = 25732 mod 100 = 32. 
    "fbx" is the first substring of length 3 with hashValue 32. Hence, we return "fbx".
    Note that "bxz" also has a hash of 32 but it appears later than "fbx".
    

**Constraints:**

  * `1 <= k <= s.length <= 2 * 10^4`
  * `1 <= power, modulo <= 10^9`
  * `0 <= hashValue < modulo`
  * `s` consists of lowercase English letters only.
  * The test cases are generated such that an answer always **exists**.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2156_FindSubstringWithGivenHashValue.java`](./Solution2156_FindSubstringWithGivenHashValue.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Good time to learn rolling hash.
what\'s hash?
The definition `hash(s, p, m)` in the description is the hash of string `s` based on `p`.

what\'s rolling hash?
The hash of substring is a sliding window.
So the basis of rolling hash is sliding window.

**Explanation**

Calculate the rolling hash backward.
In this process, we slide a window of size `k` from the end to the begin.

Firstly calculate the substring hash of the last `k` characters,
then we add one previous backward and drop the last characters.

Why traverse from end instead of front?
Because `cur` is reminder by mod `m`,
`cur = cur * p` works easier.
`cur = cur / p` doesn\'r work easily.
<br>

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/find-substring-with-given-hash-value/solutions/1730321/)_

```java
import java.util.*;

public class Solution2156_FindSubstringWithGivenHashValue {
    public String subStrHash(String s, int power, int modulo, int k, int hashValue) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2156_FindSubstringWithGivenHashValueTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_2156_find_substring_with_given_hash_value/java/Solution2156_FindSubstringWithGivenHashValueTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
