<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2957 — Remove Adjacent Almost-Equal Characters

### *Dynamic Programming · String, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2957** | 🟡 Medium | String, Dynamic Programming, Greedy | [`Solution2957_RemoveAdjacentAlmostEqualCharacters.java`](./Solution2957_RemoveAdjacentAlmostEqualCharacters.java) | [Open Problem](https://leetcode.com/problems/remove-adjacent-almost-equal-characters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `word`.

In one operation, you can pick any index `i` of `word` and change `word[i]` to any lowercase English letter.

Return _the**minimum** number of operations needed to remove all adjacent **almost-equal** characters from_ `word`.

Two characters `a` and `b` are **almost-equal** if `a == b` or `a` and `b` are adjacent in the alphabet.

**Example 1:**
    
    
    **Input:** word = "aaaaa"
    **Output:** 2
    **Explanation:** We can change word into "a** _c_** a _**c**_ a" which does not have any adjacent almost-equal characters.
    It can be shown that the minimum number of operations needed to remove all adjacent almost-equal characters from word is 2.
    

**Example 2:**
    
    
    **Input:** word = "abddez"
    **Output:** 2
    **Explanation:** We can change word into "**_y_** bd _**o**_ ez" which does not have any adjacent almost-equal characters.
    It can be shown that the minimum number of operations needed to remove all adjacent almost-equal characters from word is 2.

**Example 3:**
    
    
    **Input:** word = "zyxyxyz"
    **Output:** 3
    **Explanation:** We can change word into "z _**a**_ x _**a**_ x** _a_** z" which does not have any adjacent almost-equal characters. 
    It can be shown that the minimum number of operations needed to remove all adjacent almost-equal characters from word is 3.
    

**Constraints:**

  * `1 <= word.length <= 100`
  * `word` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2957_RemoveAdjacentAlmostEqualCharacters.java`](./Solution2957_RemoveAdjacentAlmostEqualCharacters.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

- Iterate from i = 1 to the string end.
- For each i check if its prev char is almost equal aplohabet or not => where abs diff of current char and prev char is less than equal to 1.
- If almost equal found then we have to change the curr index char to a char diff from prev as well as diff from the next. So we increment the change count. We don\'t hv to care about the what the new char will be.
- Also if we change the char to a new one that means we are sure that the next char should not be checked so iterate one more to skip check for the immidiate next char.

**C++**

**Java**

---

<b>Here is an article of my last interview experience - A Journey to FAANG Company, I recomand you to go through this to know which all resources I have used & how I cracked interview at Amazon:
https://leetcode.com/discuss/interview-experience/3171859/Journey-to-a-FAANG-Company-Amazon-or-SDE2-(L5)-or-Bangalore-or-Oct-2022-Accepted

---

_Explanation source: [original post](https://leetcode.com/problems/remove-adjacent-almost-equal-characters/solutions/4382595/)_

```java
import java.util.*;

public class Solution2957_RemoveAdjacentAlmostEqualCharacters {
    public int removeAlmostEqualCharacters(String word) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2957_RemoveAdjacentAlmostEqualCharactersTest.java`](../../../../../../test/java/leetcode/dp/lc_2957_remove_adjacent_almost_equal_characters/java/Solution2957_RemoveAdjacentAlmostEqualCharactersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
