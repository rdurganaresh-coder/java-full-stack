<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #748 — Shortest Completing Word

### *Strings · Array, Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#748** | 🟢 Easy | Array, Hash Table, String | [`Solution0748_ShortestCompletingWord.java`](./Solution0748_ShortestCompletingWord.java) | [Open Problem](https://leetcode.com/problems/shortest-completing-word/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `licensePlate` and an array of strings `words`, find the **shortest completing** word in `words`.

A **completing** word is a word that **contains all the letters** in `licensePlate`. **Ignore numbers and spaces** in `licensePlate`, and treat letters as **case insensitive**. If a letter appears more than once in `licensePlate`, then it must appear in the word the same number of times or more.

For example, if `licensePlate`` = "aBc 12c"`, then it contains letters `'a'`, `'b'` (ignoring case), and `'c'` twice. Possible **completing** words are `"abccdef"`, `"caaacab"`, and `"cbca"`.

Return _the shortest**completing** word in _`words` _._ It is guaranteed an answer exists. If there are multiple shortest **completing** words, return the **first** one that occurs in `words`.

**Example 1:**
    
    
    **Input:** licensePlate = "1s3 PSt", words = ["step","steps","stripe","stepple"]
    **Output:** "steps"
    **Explanation:** licensePlate contains letters 's', 'p', 's' (ignoring case), and 't'.
    "step" contains 't' and 'p', but only contains 1 's'.
    "steps" contains 't', 'p', and both 's' characters.
    "stripe" is missing an 's'.
    "stepple" is missing an 's'.
    Since "steps" is the only word containing all the letters, that is the answer.
    

**Example 2:**
    
    
    **Input:** licensePlate = "1s3 456", words = ["looks","pest","stew","show"]
    **Output:** "pest"
    **Explanation:** licensePlate only contains the letter 's'. All the words contain 's', but among these "pest", "stew", and "show" are shortest. The answer is "pest" because it is the word that appears earliest of the 3.
    

**Constraints:**

  * `1 <= licensePlate.length <= 7`
  * `licensePlate` contains digits, letters (uppercase or lowercase), or space `' '`.
  * `1 <= words.length <= 1000`
  * `1 <= words[i].length <= 15`
  * `words[i]` consists of lower case English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0748_ShortestCompletingWord.java`](./Solution0748_ShortestCompletingWord.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Use array of length 26 and keep count of occurances.

**Approach**

Build and array for the occurances of alpahbets from licensePlate String, the iterate over the list of string and use the same logic of creating an array for occurance count. Then check if the array from string has count greater than or euqals for each index.

**Complexity**

- Time complexity:
-$$O(n*m)$$

- Space complexity:
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/shortest-completing-word/solutions/4245617/)_

```java
import java.util.*;

public class Solution0748_ShortestCompletingWord {
    public String shortestCompletingWord(String licensePlate, String[] words) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0748_ShortestCompletingWordTest.java`](../../../../../../test/java/leetcode/strings/lc_0748_shortest_completing_word/java/Solution0748_ShortestCompletingWordTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
