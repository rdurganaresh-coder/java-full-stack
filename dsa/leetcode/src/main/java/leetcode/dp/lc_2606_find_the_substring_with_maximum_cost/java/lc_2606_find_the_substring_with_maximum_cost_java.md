<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2606 — Find the Substring With Maximum Cost

### *Dynamic Programming · Array, Hash Table, String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2606** | 🟡 Medium | Array, Hash Table, String, Dynamic Programming | [`Solution2606_FindTheSubstringWithMaximumCost.java`](./Solution2606_FindTheSubstringWithMaximumCost.java) | [Open Problem](https://leetcode.com/problems/find-the-substring-with-maximum-cost/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`, a string `chars` of **distinct** characters and an integer array `vals` of the same length as `chars`.

The **cost of the substring** is the sum of the values of each character in the substring. The cost of an empty string is considered `0`.

The **value of the character** is defined in the following way:

  * If the character is not in the string `chars`, then its value is its corresponding position **(1-indexed)** in the alphabet. 
    * For example, the value of `'a'` is `1`, the value of `'b'` is `2`, and so on. The value of `'z'` is `26`.
  * Otherwise, assuming `i` is the index where the character occurs in the string `chars`, then its value is `vals[i]`.



Return _the maximum cost among all substrings of the string_ `s`.

**Example 1:**
    
    
    **Input:** s = "adaa", chars = "d", vals = [-1000]
    **Output:** 2
    **Explanation:** The value of the characters "a" and "d" is 1 and -1000 respectively.
    The substring with the maximum cost is "aa" and its cost is 1 + 1 = 2.
    It can be proven that 2 is the maximum cost.
    

**Example 2:**
    
    
    **Input:** s = "abc", chars = "abc", vals = [-1,-1,-1]
    **Output:** 0
    **Explanation:** The value of the characters "a", "b" and "c" is -1, -1, and -1 respectively.
    The substring with the maximum cost is the empty substring "" and its cost is 0.
    It can be proven that 0 is the maximum cost.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consist of lowercase English letters.
  * `1 <= chars.length <= 26`
  * `chars` consist of **distinct** lowercase English letters.
  * `vals.length == chars.length`
  * `-1000 <= vals[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2606_FindTheSubstringWithMaximumCost.java`](./Solution2606_FindTheSubstringWithMaximumCost.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

Transform `<chars, vals>` into a hashmap `m`, so we can get each characters value in `O(1)`.
If `m[c]` exist, the value is `m[c]`, otherwise is `c - \'a\' + 1`.

Then we can iterate the string `s` as an array,
and apply Kadane\u2019s algorithm to solve the maximum subarray.
<br>

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/find-the-substring-with-maximum-cost/solutions/3366705/)_

```java
import java.util.*;

public class Solution2606_FindTheSubstringWithMaximumCost {
    public int maximumCostSubstring(String s, String chars, int[] vals) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2606_FindTheSubstringWithMaximumCostTest.java`](../../../../../../test/java/leetcode/dp/lc_2606_find_the_substring_with_maximum_cost/java/Solution2606_FindTheSubstringWithMaximumCostTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
