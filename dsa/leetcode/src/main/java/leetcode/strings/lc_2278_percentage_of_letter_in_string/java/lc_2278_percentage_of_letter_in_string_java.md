<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2278 — Percentage of Letter in String

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2278** | 🟢 Easy | String | [`Solution2278_PercentageOfLetterInString.java`](./Solution2278_PercentageOfLetterInString.java) | [Open Problem](https://leetcode.com/problems/percentage-of-letter-in-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` and a character `letter`, return _the**percentage** of characters in _`s` _that equal_`letter` _**rounded down** to the nearest whole percent._

**Example 1:**
    
    
    **Input:** s = "foobar", letter = "o"
    **Output:** 33
    **Explanation:**
    The percentage of characters in s that equal the letter 'o' is 2 / 6 * 100% = 33% when rounded down, so we return 33.
    

**Example 2:**
    
    
    **Input:** s = "jjjj", letter = "k"
    **Output:** 0
    **Explanation:**
    The percentage of characters in s that equal the letter 'k' is 0%, so we return 0.

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists of lowercase English letters.
  * `letter` is a lowercase English letter.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy solution || Beats 100 % || Using java — [`Solution2278_PercentageOfLetterInString.java`](./Solution2278_PercentageOfLetterInString.java)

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

_Explanation source: [original post](https://leetcode.com/problems/percentage-of-letter-in-string/solutions/6461102/)_

```java
import java.util.*;

public class Solution2278_PercentageOfLetterInString {
    public int percentageLetter(String s, char letter) {
        int count=0;
        int n=s.length();
        for(int i=0;i<s.length();i++) {
            char ch=s.charAt(i);
            if(ch==letter) {
                count++;
            }
        }
        int ans=(count*100)/n;
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2278_PercentageOfLetterInStringTest.java`](../../../../../../test/java/leetcode/strings/lc_2278_percentage_of_letter_in_string/java/Solution2278_PercentageOfLetterInStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
