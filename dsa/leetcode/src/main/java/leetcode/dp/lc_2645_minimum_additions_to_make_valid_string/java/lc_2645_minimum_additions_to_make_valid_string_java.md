<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2645 — Minimum Additions to Make Valid String

### *Dynamic Programming · String, Dynamic Programming, Stack, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2645** | 🟡 Medium | String, Dynamic Programming, Stack, Greedy | [`Solution2645_MinimumAdditionsToMakeValidString.java`](./Solution2645_MinimumAdditionsToMakeValidString.java) | [Open Problem](https://leetcode.com/problems/minimum-additions-to-make-valid-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `word` to which you can insert letters "a", "b" or "c" anywhere and any number of times, return _the minimum number of letters that must be inserted so that`word` becomes **valid**._

A string is called **valid** if it can be formed by concatenating the string "abc" several times.

**Example 1:**
    
    
    **Input:** word = "b"
    **Output:** 2
    **Explanation:** Insert the letter "a" right before "b", and the letter "c" right next to "b" to obtain the valid string "**a** b**c** ".
    

**Example 2:**
    
    
    **Input:** word = "aaa"
    **Output:** 6
    **Explanation:** Insert letters "b" and "c" next to each "a" to obtain the valid string "a**bc** a**bc** a**bc** ".
    

**Example 3:**
    
    
    **Input:** word = "abc"
    **Output:** 0
    **Explanation:** word is already valid. No modifications are needed. 
    

**Constraints:**

  * `1 <= word.length <= 50`
  * `word` consists of letters "a", "b" and "c" only.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2645_MinimumAdditionsToMakeValidString.java`](./Solution2645_MinimumAdditionsToMakeValidString.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Why somebody downvoted me without a word?**

**Please Upvote \uD83C\uDD99\uD83C\uDD99\uD83C\uDD99**

<br>

**Intuition**

Same problem:
Find out the minimum `k` where `word` is subsequence of `"abc"` repeated `k` times.

Since `"abc"` is increasing,
so we can split the original `work` into `k` strict increasing subarray.
<br>

**Explanation**

Initial the `prev` as a big char,
then iterate each char `c` in `word`.
If `c <= prev`, it means we need to start a new `"abc"`,
then we increase `k++`.

Finally we find `k`, `word` is subsequence of `"abc"` repeated `k` times.
We return `k * 3 - n`.
<br>

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

**Python 1-Liner**

_Explanation source: [original post](https://leetcode.com/problems/minimum-additions-to-make-valid-string/solutions/3421831/)_

```java
import java.util.*;

public class Solution2645_MinimumAdditionsToMakeValidString {
    public int addMinimum(String word) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2645_MinimumAdditionsToMakeValidStringTest.java`](../../../../../../test/java/leetcode/dp/lc_2645_minimum_additions_to_make_valid_string/java/Solution2645_MinimumAdditionsToMakeValidStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
