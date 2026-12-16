<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1247 — Minimum Swaps to Make Strings Equal

### *Bit Manipulation & Math · Math, String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1247** | 🟡 Medium | Math, String, Greedy | [`Solution1247_MinimumSwapsToMakeStringsEqual.java`](./Solution1247_MinimumSwapsToMakeStringsEqual.java) | [Open Problem](https://leetcode.com/problems/minimum-swaps-to-make-strings-equal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `s1` and `s2` of equal length consisting of letters `"x"` and `"y"` **only**. Your task is to make these two strings equal to each other. You can swap any two characters that belong to **different** strings, which means: swap `s1[i]` and `s2[j]`.

Return the minimum number of swaps required to make `s1` and `s2` equal, or return `-1` if it is impossible to do so.

**Example 1:**
    
    
    **Input:** s1 = "xx", s2 = "yy"
    **Output:** 1
    **Explanation:** Swap s1[0] and s2[1], s1 = "yx", s2 = "yx".
    

**Example 2:**
    
    
    **Input:** s1 = "xy", s2 = "yx"
    **Output:** 2
    **Explanation:** Swap s1[0] and s2[0], s1 = "yy", s2 = "xx".
    Swap s1[0] and s2[1], s1 = "xy", s2 = "xy".
    Note that you cannot swap s1[0] and s1[1] to make s1 equal to "yx", cause we can only swap chars in different strings.
    

**Example 3:**
    
    
    **Input:** s1 = "xx", s2 = "xy"
    **Output:** -1
    

**Constraints:**

  * `1 <= s1.length, s2.length <= 1000`
  * `s1.length == s2.length`
  * `s1, s2` only contain `'x'` or `'y'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Cpp / Java ||🫅Greedy ||👍100% beats || easy to understand  — [`Solution1247_MinimumSwapsToMakeStringsEqual.java`](./Solution1247_MinimumSwapsToMakeStringsEqual.java)

#### 📝 Explanation

**Intuition**

The problem involves transforming two strings (`s1` and `s2`) made of characters `'x'` and `'y'` into the same string by swapping characters between them. A mismatch at a given index (like `'x'` in `s1` and `'y'` in `s2`) needs to be corrected. Since each swap can only change two positions, our goal is to count how many mismatched pairs we have and determine the minimum number of swaps needed to fix all of them.

---
**Approach**

We count the number of mismatches of type:
- `'x'` in `s1` and `'y'` in `s2` (let’s call this `xy`)
- `'y'` in `s1` and `'x'` in `s2` (call this `yx`)

There are three possible scenarios:
1. If the sum of `xy + yx` is **odd**, it's impossible to make the strings equal — return -1.
2. Each pair of the same mismatch (2 `xy`s or 2 `yx`s) can be resolved in 1 swap.
3. If there's one `xy` and one `yx` left (i.e., both are odd), then we need 2 swaps to fix them.

Thus, the formula becomes: `xy/2 + yx/2 + (xy%2)*2`.

---
**Complexity**

- Time complexity: $$O(n)$$ — We iterate through the strings once.
- Space complexity: $$O(1)$$ — Only a few counters are used.

---

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-swaps-to-make-strings-equal/solutions/6735924/)_

```java
import java.util.*;

public class Solution1247_MinimumSwapsToMakeStringsEqual {
    public int minimumSwap(String s1, String s2) {
        int xy = 0, yx = 0;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) == 'x' && s2.charAt(i) == 'y') xy++;
            else if (s1.charAt(i) == 'y' && s2.charAt(i) == 'x') yx++;
        }

        if ((xy + yx) % 2 != 0) return -1;

        return xy / 2 + yx / 2 + (xy % 2) * 2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1247_MinimumSwapsToMakeStringsEqualTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1247_minimum_swaps_to_make_strings_equal/java/Solution1247_MinimumSwapsToMakeStringsEqualTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
