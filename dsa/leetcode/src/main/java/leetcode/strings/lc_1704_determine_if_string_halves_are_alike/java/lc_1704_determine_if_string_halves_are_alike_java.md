<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1704 — Determine if String Halves Are Alike

### *Strings · String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1704** | 🟢 Easy | String, Counting | [`Solution1704_DetermineIfStringHalvesAreAlike.java`](./Solution1704_DetermineIfStringHalvesAreAlike.java) | [Open Problem](https://leetcode.com/problems/determine-if-string-halves-are-alike/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` of even length. Split this string into two halves of equal lengths, and let `a` be the first half and `b` be the second half.

Two strings are **alike** if they have the same number of vowels (`'a'`, `'e'`, `'i'`, `'o'`, `'u'`, `'A'`, `'E'`, `'I'`, `'O'`, `'U'`). Notice that `s` contains uppercase and lowercase letters.

Return `true` _if_`a` _and_`b` _are**alike**_. Otherwise, return `false`.

**Example 1:**
    
    
    **Input:** s = "book"
    **Output:** true
    **Explanation:** a = "b _o_ " and b = "_o_ k". a has 1 vowel and b has 1 vowel. Therefore, they are alike.
    

**Example 2:**
    
    
    **Input:** s = "textbook"
    **Output:** false
    **Explanation:** a = "t _e_ xt" and b = "b _oo_ k". a has 1 vowel whereas b has 2. Therefore, they are not alike.
    Notice that the vowel o is counted twice.
    

**Constraints:**

  * `2 <= s.length <= 1000`
  * `s.length` is even.
  * `s` consists of **uppercase and lowercase** letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1704_DetermineIfStringHalvesAreAlike.java`](./Solution1704_DetermineIfStringHalvesAreAlike.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**PLEASE UPVOTE IF IT HELPED**

---

---
**Approaches**

(Also explained in the code)

1. **Vowel Set:**

    - Create an unordered set (`vowels`) containing all the vowel characters.
1. **Initialize Variables:**

    - Initialize `vowelsCount` to 0 to keep track of the difference in the count of vowels between the two halves.
    - Find the `midIndex` of the string, which represents the index where the second half starts.
1. **Iterate Over Halves:**

    - Use a loop to iterate over the first half and the corresponding characters in the second half simultaneously.
    - Check if each character in both halves is a vowel, updating `vowelsCount` accordingly.
1. **Check Equality:**

    - After the loop, check if `vowelsCount` is equal to 0. If so, the two halves have an equal number of vowels.

**Complexity**

- Time complexity:
   $$O(n)$$

- Space complexity:
   $$O(1)$$

**PLEASE UPVOTE IF IT HELPED**

---
---

---

_Explanation source: [original post](https://leetcode.com/problems/determine-if-string-halves-are-alike/solutions/4549086/)_

```java
import java.util.*;

public class Solution1704_DetermineIfStringHalvesAreAlike {
    public boolean halvesAreAlike(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1704_DetermineIfStringHalvesAreAlikeTest.java`](../../../../../../test/java/leetcode/strings/lc_1704_determine_if_string_halves_are_alike/java/Solution1704_DetermineIfStringHalvesAreAlikeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
