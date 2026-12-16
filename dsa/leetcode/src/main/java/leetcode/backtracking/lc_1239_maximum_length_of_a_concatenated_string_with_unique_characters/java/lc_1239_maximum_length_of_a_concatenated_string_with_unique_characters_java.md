<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #1239 — Maximum Length of a Concatenated String with Unique Characters

### *Backtracking · Array, String, Backtracking, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1239** | 🟡 Medium | Array, String, Backtracking, Bit Manipulation | [`Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharacters.java`](./Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharacters.java) | [Open Problem](https://leetcode.com/problems/maximum-length-of-a-concatenated-string-with-unique-characters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of strings `arr`. A string `s` is formed by the **concatenation** of a **subsequence** of `arr` that has **unique characters**.

Return _the**maximum** possible length_ of `s`.

A **subsequence** is an array that can be derived from another array by deleting some or no elements without changing the order of the remaining elements.

**Example 1:**
    
    
    **Input:** arr = ["un","iq","ue"]
    **Output:** 4
    **Explanation:** All the valid concatenations are:
    - ""
    - "un"
    - "iq"
    - "ue"
    - "uniq" ("un" + "iq")
    - "ique" ("iq" + "ue")
    Maximum length is 4.
    

**Example 2:**
    
    
    **Input:** arr = ["cha","r","act","ers"]
    **Output:** 6
    **Explanation:** Possible longest valid concatenations are "chaers" ("cha" + "ers") and "acters" ("act" + "ers").
    

**Example 3:**
    
    
    **Input:** arr = ["abcdefghijklmnopqrstuvwxyz"]
    **Output:** 26
    **Explanation:** The only string in arr has all 26 characters.
    

**Constraints:**

  * `1 <= arr.length <= 16`
  * `1 <= arr[i].length <= 26`
  * `arr[i]` contains only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Backtracking With a Letter Mask | C++ Java Python JS — [`Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharacters.java`](./Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharacters.java)

#### 📝 Explanation

**Intuition**

**With at most 16 strings, there are at most `2^16 = 65,536` subsets, so trying every one is fine.** The only rule is that the chosen strings must not share a letter, and a 26-slot table of used letters checks that quickly.

**Approach**

First drop any string that repeats a letter by itself, since it can never be part of an answer. Then recurse over the strings: always try skipping string `i`; if none of its letters is used yet, also try taking it, marking its letters, recursing, and unmarking on the way back. Return the best length.

For `arr = ["un","iq","ue"]`, the valid choices include `iq + ue` and `un + iq`, both 4 letters, while `un + ue` repeats `u`. The answer is **4**.

*Why prefilter strings like `"aa"`?* The used-letter check compares a string against the letters already chosen, not against itself. Removing self-repeating strings first keeps that check correct.

**Complexity**

- Time complexity: $O(2^n \cdot L)$ -- every subset, with a letter check per string
- Space complexity: $O(n)$ -- the recursion depth and the 26-slot table

_Explanation source: [original post](https://leetcode.com/problems/maximum-length-of-a-concatenated-string-with-unique-characters/solutions/8637236/)_

```java
import java.util.*;

public class Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharacters {
    public int maxLength(List<String> arr) {
        List<String> arr1 = new ArrayList<>();
        for (String s : arr) {
            if (isUniqueString(s)) arr1.add(s);
        }
        int[] cache = new int[26];
        return solve(0, cache, arr1);
    }

    private boolean isUniqueString(String s) {
        Set<Character> seen = new HashSet<>();
        for (char ch : s.toCharArray()) {
            if (!seen.add(ch)) return false;
        }
        return true;
    }

    private boolean isUnique(int[] cache, String s) {
        for (char ch : s.toCharArray()) {
            if (cache[ch - 'a'] == 1) return false;
        }
        return true;
    }

    private int solve(int i, int[] cache, List<String> arr) {
        if (i == arr.size()) return 0;
        int nonPick = solve(i + 1, cache, arr);
        if (isUnique(cache, arr.get(i))) {
            for (char ch : arr.get(i).toCharArray()) cache[ch - 'a'] = 1;
            int x = arr.get(i).length() + solve(i + 1, cache, arr);
            nonPick = Math.max(x, nonPick);
            for (char ch : arr.get(i).toCharArray()) cache[ch - 'a'] = 0;
        }
        return nonPick;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharactersTest.java`](../../../../../../test/java/leetcode/backtracking/lc_1239_maximum_length_of_a_concatenated_string_with_unique_characters/java/Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharactersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
