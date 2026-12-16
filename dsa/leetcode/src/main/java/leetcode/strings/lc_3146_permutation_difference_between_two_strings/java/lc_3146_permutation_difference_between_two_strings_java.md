<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3146 — Permutation Difference between Two Strings

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3146** | 🟢 Easy | Hash Table, String | [`Solution3146_PermutationDifferenceBetweenTwoStrings.java`](./Solution3146_PermutationDifferenceBetweenTwoStrings.java) | [Open Problem](https://leetcode.com/problems/permutation-difference-between-two-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `s` and `t` such that every character occurs **at most** once in `s` and `t` is a **permutation** of `s`.

The **permutation difference** between `s` and `t` is defined as the **sum** of the **absolute difference** between the index of the occurrence of each character in `s` and the index of the occurrence of the same character in `t`.

Return the **permutation difference** between `s` and `t`.

**Example 1:**

**Input:** s = "abc", t = "bac"

**Output:** 2

**Explanation:**

For `s = "abc"` and `t = "bac"`, the permutation difference of `s` and `t` is equal to the sum of:

  * The absolute difference between the index of the occurrence of `"a"` in `s` and the index of the occurrence of `"a"` in `t`.
  * The absolute difference between the index of the occurrence of `"b"` in `s` and the index of the occurrence of `"b"` in `t`.
  * The absolute difference between the index of the occurrence of `"c"` in `s` and the index of the occurrence of `"c"` in `t`.



That is, the permutation difference between `s` and `t` is equal to `|0 - 1| + |1 - 0| + |2 - 2| = 2`.

**Example 2:**

**Input:** s = "abcde", t = "edbac"

**Output:** 12

**Explanation:** The permutation difference between `s` and `t` is equal to `|0 - 3| + |1 - 2| + |2 - 4| + |3 - 1| + |4 - 0| = 12`.

**Constraints:**

  * `1 <= s.length <= 26`
  * Each character occurs at most once in `s`.
  * `t` is a permutation of `s`.
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: O(n) || Hashmap — [`Solution3146_PermutationDifferenceBetweenTwoStrings.java`](./Solution3146_PermutationDifferenceBetweenTwoStrings.java)

#### 📝 Explanation

**Intuition**

- Use a map to store indices of characters of either string.
- Iterative over the other string and add to the answer, the absolute difference of indices of both character.
<!-- Describe your first thoughts on how to solve this problem. -->

<!-- # Approach -->
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/permutation-difference-between-two-strings/solutions/5145646/)_

```java
import java.util.*;

public class Solution3146_PermutationDifferenceBetweenTwoStrings {
    public int findPermutationDifference(String s, String t) {
        HashMap<Character, Integer> mp = new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            mp.put(t.charAt(i), i);
        }
        int res = 0;
        for (int i = 0; i < s.length(); i++) {
            res += Math.abs(i - mp.get(s.charAt(i)));
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3146_PermutationDifferenceBetweenTwoStringsTest.java`](../../../../../../test/java/leetcode/strings/lc_3146_permutation_difference_between_two_strings/java/Solution3146_PermutationDifferenceBetweenTwoStringsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
