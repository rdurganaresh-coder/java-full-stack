<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1234 — Replace the Substring for Balanced String

### *Sliding Window & Two Pointers · String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1234** | 🟡 Medium | String, Sliding Window | [`Solution1234_ReplaceTheSubstringForBalancedString.java`](./Solution1234_ReplaceTheSubstringForBalancedString.java) | [Open Problem](https://leetcode.com/problems/replace-the-substring-for-balanced-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string s of length `n` containing only four kinds of characters: `'Q'`, `'W'`, `'E'`, and `'R'`.

A string is said to be **balanced** __ if each of its characters appears `n / 4` times where `n` is the length of the string.

Return _the minimum length of the substring that can be replaced with**any** other string of the same length to make _`s` _**balanced**_. If s is already **balanced** , return `0`.

**Example 1:**
    
    
    **Input:** s = "QWER"
    **Output:** 0
    **Explanation:** s is already balanced.
    

**Example 2:**
    
    
    **Input:** s = "QQWE"
    **Output:** 1
    **Explanation:** We need to replace a 'Q' to 'R', so that "RQWE" (or "QRWE") is balanced.
    

**Example 3:**
    
    
    **Input:** s = "QQQW"
    **Output:** 2
    **Explanation:** We can replace the first "QQ" to "ER". 
    

**Constraints:**

  * `n == s.length`
  * `4 <= n <= 10^5`
  * `n` is a multiple of `4`.
  * `s` contains only `'Q'`, `'W'`, `'E'`, and `'R'`.

---

## ☕ Java Solutions

### 💡 Approach 1: replace-the-substring-for-balanced-string || JAVA SOLUTION — [`Solution1234_ReplaceTheSubstringForBalancedString.java`](./Solution1234_ReplaceTheSubstringForBalancedString.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/replace-the-substring-for-balanced-string/solutions/6710406/)_

```java
import java.util.*;

public class Solution1234_ReplaceTheSubstringForBalancedString {
    public int balancedString(String s) {
        Map<Character, Integer> freq = new HashMap<>();
        freq.put('Q', 0);
        freq.put('W', 0);
        freq.put('E', 0);
        freq.put('R', 0);

        for (char c : s.toCharArray()) {
            freq.put(c, freq.get(c) + 1);
        }

        int target = s.length() / 4;
        int left = 0, minLen = s.length();

        
        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);
            freq.put(rightChar, freq.get(rightChar) - 1);

            
            while (left < s.length() &&
                   freq.get('Q') <= target &&
                   freq.get('W') <= target &&
                   freq.get('E') <= target &&
                   freq.get('R') <= target) {

                minLen = Math.min(minLen, right - left + 1);

               
                char leftChar = s.charAt(left);
                freq.put(leftChar, freq.get(leftChar) + 1);
                left++;
            }
        }

        return minLen;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1234_ReplaceTheSubstringForBalancedStringTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_1234_replace_the_substring_for_balanced_string/java/Solution1234_ReplaceTheSubstringForBalancedStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
