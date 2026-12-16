<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1374 — Generate a String With Characters That Have Odd Counts

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1374** | 🟢 Easy | String | [`Solution1374_GenerateAStringWithCharactersThatHaveOddCounts.java`](./Solution1374_GenerateAStringWithCharactersThatHaveOddCounts.java) | [Open Problem](https://leetcode.com/problems/generate-a-string-with-characters-that-have-odd-counts/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, _return a string with`n` characters such that each character in such string occurs **an odd number of times**_.

The returned string must contain only lowercase English letters. If there are multiples valid strings, return **any** of them. 

**Example 1:**
    
    
    **Input:** n = 4
    **Output:** "pppz"
    **Explanation:** "pppz" is a valid string since the character 'p' occurs three times and the character 'z' occurs once. Note that there are many other valid strings such as "ohhh" and "love".
    

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** "xy"
    **Explanation:** "xy" is a valid string since the characters 'x' and 'y' occur once. Note that there are many other valid strings such as "ag" and "ur".
    

**Example 3:**
    
    
    **Input:** n = 7
    **Output:** "holasss"
    

**Constraints:**

  * `1 <= n <= 500`

---

## ☕ Java Solutions

### 💡 Approach 1: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution1374_GenerateAStringWithCharactersThatHaveOddCounts.java`](./Solution1374_GenerateAStringWithCharactersThatHaveOddCounts.java)

#### 📝 Explanation

**Intuition**

This problem asks us to generate a string of length n where the frequency of every character is odd. The simplest approach is to use mostly one character and adjust for parity. If n is odd, we can use a single character repeated n times (frequency n, which is odd). If n is even, we need to use n-1 of one character and 1 of another to ensure both frequencies are odd.

**Approach**

We'll use a parity-based character allocation strategy:
1. **Parity check**: Determine if n is even or odd
2. **Odd case**: Use single character 'a' repeated n times (frequency = n, which is odd)
3. **Even case**: Use 'a' repeated n-1 times and add one 'b' (both frequencies are odd)
4. **Frequency guarantee**: This ensures all character frequencies are odd numbers
5. **String construction**: Build the result using repetition and concatenation

This approach guarantees the odd frequency requirement with minimal character variety.

**Complexity**

- Time complexity: $$O(n)$$
  String concatenation and repetition operations are proportional to the string length.

- Space complexity: $$O(n)$$
  We create a string of length n to store the result.

**Code (My Initial Approach)**

_Explanation source: [original post](https://leetcode.com/problems/generate-a-string-with-characters-that-have-odd-counts/solutions/7250150/)_

```java
import java.util.*;

public class Solution1374_GenerateAStringWithCharactersThatHaveOddCounts {
    public String generateTheString(int n) {
        if (n % 2 == 1) {
            return "a".repeat(n);
        } else {
            return "a".repeat(n - 1) + "b";
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1374_GenerateAStringWithCharactersThatHaveOddCountsTest.java`](../../../../../../test/java/leetcode/strings/lc_1374_generate_a_string_with_characters_that_have_odd_counts/java/Solution1374_GenerateAStringWithCharactersThatHaveOddCountsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
