<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1832 — Check if the Sentence Is Pangram

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1832** | 🟢 Easy | Hash Table, String | [`Solution1832_CheckIfTheSentenceIsPangram.java`](./Solution1832_CheckIfTheSentenceIsPangram.java) | [Open Problem](https://leetcode.com/problems/check-if-the-sentence-is-pangram/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **pangram** is a sentence where every letter of the English alphabet appears at least once.

Given a string `sentence` containing only lowercase English letters, return __`true` _if_`sentence` _is a**pangram** , or _`false` _otherwise._

**Example 1:**
    
    
    **Input:** sentence = "thequickbrownfoxjumpsoverthelazydog"
    **Output:** true
    **Explanation:** sentence contains at least one of every letter of the English alphabet.
    

**Example 2:**
    
    
    **Input:** sentence = "leetcode"
    **Output:** false
    

**Constraints:**

  * `1 <= sentence.length <= 1000`
  * `sentence` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: simplest solution you have never seen if you are a beginner[beats 100% of solution check it out — [`Solution1832_CheckIfTheSentenceIsPangram.java`](./Solution1832_CheckIfTheSentenceIsPangram.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:o(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-if-the-sentence-is-pangram/solutions/6256739/)_

```java
import java.util.*;

public class Solution1832_CheckIfTheSentenceIsPangram {
    public boolean checkIfPangram(String sentence) {
        if(sentence.length()<26) return false;
        for(char ch='a';ch<='z';ch++){
            if(sentence.indexOf(ch)<0){
                return false;
            }
         }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1832_CheckIfTheSentenceIsPangramTest.java`](../../../../../../test/java/leetcode/strings/lc_1832_check_if_the_sentence_is_pangram/java/Solution1832_CheckIfTheSentenceIsPangramTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
