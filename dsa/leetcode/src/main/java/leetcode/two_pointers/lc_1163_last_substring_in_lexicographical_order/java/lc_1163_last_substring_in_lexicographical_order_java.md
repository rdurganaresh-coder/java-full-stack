<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1163 — Last Substring in Lexicographical Order

### *Sliding Window & Two Pointers · Two Pointers, String, Lyndon Factorization*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1163** | 🔴 Hard | Two Pointers, String, Lyndon Factorization | [`Solution1163_LastSubstringInLexicographicalOrder.java`](./Solution1163_LastSubstringInLexicographicalOrder.java) | [Open Problem](https://leetcode.com/problems/last-substring-in-lexicographical-order/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, return _the last substring of_ `s` _in lexicographical order_.

**Example 1:**
    
    
    **Input:** s = "abab"
    **Output:** "bab"
    **Explanation:** The substrings are ["a", "ab", "aba", "abab", "b", "ba", "bab"]. The lexicographically maximum substring is "bab".
    

**Example 2:**
    
    
    **Input:** s = "leetcode"
    **Output:** "tcode"
    

**Constraints:**

  * `1 <= s.length <= 4 * 10^5`
  * `s` contains only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Guaranteed Understanding || Most Easy Way to know how Algo Came Up || illustration + Video — [`Solution1163_LastSubstringInLexicographicalOrder.java`](./Solution1163_LastSubstringInLexicographicalOrder.java)

#### 📝 Explanation

**Video Explanation**

**Lecture Notes**

> Explanation is a little bit long, So tight Your seat belt and let's Go !!!

**Code Explanation**

Step 1: Setup Two Pointers

`int i = 0, j = 1, k = 0;`
i is the start index of our best candidate (the best substring found so far).

j is a rival index — another position we’re comparing to i to see if it gives a better result.

k is the offset to compare characters from both substrings starting at i and j.

Step 2: Keep Comparing While Both Substrings Are Valid

`while (j + k < s.size())`
We compare characters at i + k and j + k. We stop if j + k goes out of bounds.

Step 3: Characters Match — Go Deeper

If characters match at offset k, just keep comparing next characters.

We increment k and move deeper into both substrings.

Step 4: i Substring is Better

If `s[i + k] > s[j + k]`, it means the substring starting at `i` is better.

So we skip this rival `j`and move it forward to start a new comparison.

Reset `k to 0` to start fresh comparison with the new `j`

Step 5: j Substring is Better

Now `s[j + k] > s[i + k]`, so the rival j is giving a better substring.

We want to move i forward — possibly skipping to rival’s position or slightly earlier.

This helps in avoiding overlaps or re-checking same pairs.

Again, we reset k = 0 and continue.

Step 6: Return the Best Substring

`return s.substr(i);`
Once the loop ends, we know the best starting index for the substring is `i`. So return s.substr(i).

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/last-substring-in-lexicographical-order/solutions/6817396/)_

```java
import java.util.*;

public class Solution1163_LastSubstringInLexicographicalOrder {
    public String lastSubstring(String s) {
        int i = 0, j = 1, k = 0;
        int n = s.length();

        while (j + k < n) {
            if (s.charAt(i + k) == s.charAt(j + k)) {
                k++;
            } else if (s.charAt(i + k) > s.charAt(j + k)) {
                j = j + k + 1;
                k = 0;
            } else {
                if (i + k + 1 > j) {
                    i = j + k - 1;
                } else {
                    i = j;
                }
                j = i + 1;
                k = 0;
            }
        }

        return s.substring(i);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1163_LastSubstringInLexicographicalOrderTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_1163_last_substring_in_lexicographical_order/java/Solution1163_LastSubstringInLexicographicalOrderTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
