<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #459 — Repeated Substring Pattern

### *Strings · String, String Matching, Z Algorithm, Knuth–Morris–Pratt Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#459** | 🟢 Easy | String, String Matching, Z Algorithm, Knuth–Morris–Pratt Algorithm | [`Solution0459_RepeatedSubstringPattern.java`](./Solution0459_RepeatedSubstringPattern.java) | [Open Problem](https://leetcode.com/problems/repeated-substring-pattern/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, check if it can be constructed by taking a substring of it and appending multiple copies of the substring together.

**Example 1:**
    
    
    **Input:** s = "abab"
    **Output:** true
    **Explanation:** It is the substring "ab" twice.
    

**Example 2:**
    
    
    **Input:** s = "aba"
    **Output:** false
    

**Example 3:**
    
    
    **Input:** s = "abcabcabcabc"
    **Output:** true
    **Explanation:** It is the substring "abc" four times or the substring "abcabc" twice.
    

**Constraints:**

  * `1 <= s.length <= 10^4`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】2 solutions — [`Solution0459_RepeatedSubstringPattern.java`](./Solution0459_RepeatedSubstringPattern.java)

#### 📝 Explanation

I'm going to show you two ways to solve this quesiton.

**Solution Video**

**Please subscribe to my channel from here. I have 245 videos as of August 21th.**

---

**Approach1 with O(n^2) time**

This is based on Python. Other might be different a bit.

**1. Iterate through potential substring lengths.**
- The code begins by calculating the length of the input string 's'. It then enters a loop that iterates through possible substring lengths, ranging from 1 to half of the string length (n // 2).

**2. Check if the current length divides the string length evenly.**
- Within each loop iteration, the code verifies whether the current substring length 'i' evenly divides the length of the string 's' using the modulo operation (n % i == 0). This condition ensures that the substring could be repeated to form the original string.

**3. Compare the repeated substring with the original string.**
- If the current substring length is a valid divisor of the string length, the code extracts the substring of length 'i' from the start of the string 's'. It then constructs a repeated string by replicating this substring a certain number of times (s[:i] * (n // i)). The code subsequently checks if this repeated substring matches the original string 's'. If they match, it signifies that the string 's' can indeed be formed by repeating this particular substring, and the function returns True.

**4. Return False if no valid repeated substring is found.**
- In case the loop concludes without finding a valid repeated substring that can recreate the original string, the function returns False. This indicates that the input string cannot be generated through the repetition of any of its substrings.

In summary, the algorithm systematically examines all potential substring lengths to ascertain if any repeated substring can reconstruct the original string. If such a substring is identified, the function returns True; otherwise, it returns False.

**Complexity**

- Time complexity: O(n^2)

- Space complexity: O(1)

**Approach2 with O(n) time**

**1. Create a new string by concatenating the original string with itself.**
- The code starts by creating a new string, which is obtained by concatenating the original string 's' with itself (s + s).

**2. Check if the original string is a substring of the concatenated string excluding the first and last characters.**
- The code then uses the 'in' operator to check if the original string 's' is a substring of the concatenated string (s + s). However, the slice notation [1:-1] is applied to the concatenated string to exclude its first and last characters. This is because the original string cannot form a repeated substring pattern using the first and last characters of the concatenated string.

**3. Return True if the condition is met, otherwise return False.**
- If the check for substring existence is successful, indicating that the original string can be formed by repeating a substring, the function returns True. If the condition is not met, it returns False, indicating that the original string cannot be formed by repeating any substring.

In summary, the algorithm creates a new string by doubling the original string and then checks whether the original string is a substring of the doubled string excluding the first and last characters. If this condition is satisfied, the function returns True; otherwise, it returns False.

**Complexity**

- Time complexity: O(n)

- Space complexity: O(n)

**Code of Apporach1**

**Code of Apporach2**

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/repeated-substring-pattern/solutions/6756608/)_

```java
import java.util.*;

public class Solution0459_RepeatedSubstringPattern {
    public boolean repeatedSubstringPattern(String s) {
        int n = s.length();
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0 && s.substring(0, i).repeat(n / i).equals(s)) {
                return true;
            }
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0459_RepeatedSubstringPatternTest.java`](../../../../../../test/java/leetcode/strings/lc_0459_repeated_substring_pattern/java/Solution0459_RepeatedSubstringPatternTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
