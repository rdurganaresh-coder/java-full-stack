<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1668 — Maximum Repeating Substring

### *Dynamic Programming · String, Dynamic Programming, String Matching*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1668** | 🟢 Easy | String, Dynamic Programming, String Matching | [`Solution1668_MaximumRepeatingSubstring.java`](./Solution1668_MaximumRepeatingSubstring.java) | [Open Problem](https://leetcode.com/problems/maximum-repeating-substring/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

For a string `sequence`, a string `word` is **`k`-repeating** if `word` concatenated `k` times is a substring of `sequence`. The `word`'s **maximum`k`-repeating value** is the highest value `k` where `word` is `k`-repeating in `sequence`. If `word` is not a substring of `sequence`, `word`'s maximum `k`-repeating value is `0`.

Given strings `sequence` and `word`, return _the**maximum`k`-repeating value** of `word` in `sequence`_.

**Example 1:**
    
    
    **Input:** sequence = "ababc", word = "ab"
    **Output:** 2
    **Explanation:** "abab" is a substring in "_abab_ c".
    

**Example 2:**
    
    
    **Input:** sequence = "ababc", word = "ba"
    **Output:** 1
    **Explanation:** "ba" is a substring in "a _ba_ bc". "baba" is not a substring in "ababc".
    

**Example 3:**
    
    
    **Input:** sequence = "ababc", word = "ac"
    **Output:** 0
    **Explanation:** "ac" is not a substring in "ababc". 
    

**Constraints:**

  * `1 <= sequence.length <= 100`
  * `1 <= word.length <= 100`
  * `sequence` and `word` contains only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1668_MaximumRepeatingSubstring.java`](./Solution1668_MaximumRepeatingSubstring.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Let\'s try to understand this approach with an example -

sequence = "ababcababcabababc";
word = "ab";

The desired output here is 3 since we have a substring `ababab` which has `ab` repeated thrice.

1. Initially, find is an empty string, and sequence contains an empty string, so the loop starts.
2. After the first iteration, find becomes "ab" because "ab" is found at the beginning of the sequence.
3. In the second iteration, "ab" is found at the beginning again, and find becomes "abab."
4. In the third iteration, "abab" is found again at the beginning, and find becomes "ababab."
5. In the fourth iteration, "ababab" is found at the end, and find becomes "abababab."
6. In the fifth iteration, "abababab" is not found in the sequence, so the loop stops.

Now, the length of find is 8, and the length of word is 2. So, the code calculates `(8 - 2) / 2`, which is 3. This means that the word "ab" can be consecutively repeated 6 times in the sequence "ababcababcabababc." The code will return 6 as the maximum repeating count. The reason behind subtracting the `word length` is that the code appends find with an extra length of word before exiting the loop.

_Explanation source: [original post](https://leetcode.com/problems/maximum-repeating-substring/solutions/981906/)_

```java
import java.util.*;

public class Solution1668_MaximumRepeatingSubstring {
    public int maxRepeating(String sequence, String word) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1668_MaximumRepeatingSubstringTest.java`](../../../../../../test/java/leetcode/dp/lc_1668_maximum_repeating_substring/java/Solution1668_MaximumRepeatingSubstringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
