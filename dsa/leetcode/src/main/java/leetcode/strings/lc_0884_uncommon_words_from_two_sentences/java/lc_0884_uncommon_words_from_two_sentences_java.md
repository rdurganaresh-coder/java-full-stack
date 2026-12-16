<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #884 — Uncommon Words from Two Sentences

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#884** | 🟢 Easy | Hash Table, String, Counting | [`Solution0884_UncommonWordsFromTwoSentences.java`](./Solution0884_UncommonWordsFromTwoSentences.java) | [Open Problem](https://leetcode.com/problems/uncommon-words-from-two-sentences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **sentence** is a string of single-space separated words where each word consists only of lowercase letters.

A word is **uncommon** if it appears exactly once in one of the sentences, and **does not appear** in the other sentence.

Given two **sentences** `s1` and `s2`, return _a list of all the**uncommon words**_. You may return the answer in **any order**.

**Example 1:**

**Input:** s1 = "this apple is sweet", s2 = "this apple is sour"

**Output:** ["sweet","sour"]

**Explanation:**

The word `"sweet"` appears only in `s1`, while the word `"sour"` appears only in `s2`.

**Example 2:**

**Input:** s1 = "apple apple", s2 = "banana"

**Output:** ["banana"]

**Constraints:**

  * `1 <= s1.length, s2.length <= 200`
  * `s1` and `s2` consist of lowercase English letters and spaces.
  * `s1` and `s2` do not have leading or trailing spaces.
  * All the words in `s1` and `s2` are separated by a single space.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0884_UncommonWordsFromTwoSentences.java`](./Solution0884_UncommonWordsFromTwoSentences.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Youtube Explanation**

Edited:
> Start Points,
For Beginner : 00:00
For Non-StringStream Concept : 10:53
For StringString Concept : 18:51

**Intuition & Approach**

> Jump on whichever Section You need to Learn, as it include beginner\'s Concepts

**Code - 01 [ Without String-Stream ]**

**Why and How Using stringstream help ?**

**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/uncommon-words-from-two-sentences/solutions/5797112/)_

```java
import java.util.*;

public class Solution0884_UncommonWordsFromTwoSentences {

    public String[] uncommonFromSentences(String A, String B) {
        Map<String, Integer> count = new HashMap();
        for (String word : A.split(" ")) count.put(
            word,
            count.getOrDefault(word, 0) + 1
        );
        for (String word : B.split(" ")) count.put(
            word,
            count.getOrDefault(word, 0) + 1
        );

        List<String> ans = new LinkedList();
        for (String word : count.keySet()) if (count.get(word) == 1) ans.add(
            word
        );

        return ans.toArray(new String[ans.size()]);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0884_UncommonWordsFromTwoSentencesTest.java`](../../../../../../test/java/leetcode/strings/lc_0884_uncommon_words_from_two_sentences/java/Solution0884_UncommonWordsFromTwoSentencesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
