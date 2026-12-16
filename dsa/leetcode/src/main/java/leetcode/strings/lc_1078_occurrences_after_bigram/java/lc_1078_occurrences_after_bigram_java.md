<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1078 — Occurrences After Bigram

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1078** | 🟢 Easy | String | [`Solution1078_OccurrencesAfterBigram.java`](./Solution1078_OccurrencesAfterBigram.java) | [Open Problem](https://leetcode.com/problems/occurrences-after-bigram/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `first` and `second`, consider occurrences in some text of the form `"first second third"`, where `second` comes immediately after `first`, and `third` comes immediately after `second`.

Return _an array of all the words_ `third` _for each occurrence of_ `"first second third"`.

**Example 1:**
    
    
    **Input:** text = "alice is a good girl she is a good student", first = "a", second = "good"
    **Output:** ["girl","student"]
    

**Example 2:**
    
    
    **Input:** text = "we will we will rock you", first = "we", second = "will"
    **Output:** ["we","rock"]
    

**Constraints:**

  * `1 <= text.length <= 1000`
  * `text` consists of lowercase English letters and spaces.
  * All the words in `text` are separated by **a single space**.
  * `1 <= first.length, second.length <= 10`
  * `first` and `second` consist of lowercase English letters.
  * `text` will not have any leading or trailing spaces.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy | Beats 100% | Java — [`Solution1078_OccurrencesAfterBigram.java`](./Solution1078_OccurrencesAfterBigram.java)

#### 📝 Explanation

**Approach**

- Split the input string `text` into an array of words `words` using spaces as delimiters
- Calculate `len` as the number of words minus one `words.length - 1` to avoid out-of-bound access when checking the next word
- Initialize a list `rez` to store the resulting words that follow the given sequence
- Iterate over `words` starting from index `1` up to `len - 1` (the last word is not checked because there is no next word to follow even if the previous word equals `first`)
	- If the current word `words[i]` equals `second` **and** the previous word `words[i - 1]` equals `first` then add the next word `words[i + 1]` to `rez`
- Finally convert the list `rez` into a string array and return it
**Complexity**

- Time complexity:
O(n) - We traverse the array of words once

- Space complexity:
O(n) - We use an additional list to store matching results

_Explanation source: [original post](https://leetcode.com/problems/occurrences-after-bigram/solutions/7247976/)_

```java
import java.util.*;

public class Solution1078_OccurrencesAfterBigram {
    public String[] findOcurrences(String text, String first, String second) {

        String[] words = text.split(" ");
        int len = words.length - 1;
        List<String> rez = new ArrayList<>(len);

        for (int i = 1; i < len; i++) {

            if (words[i].equals(second) && words[i - 1].equals(first)) {
                rez.add(words[i + 1]);
            }
        }

        return rez.toArray(new String[0]);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1078_OccurrencesAfterBigramTest.java`](../../../../../../test/java/leetcode/strings/lc_1078_occurrences_after_bigram/java/Solution1078_OccurrencesAfterBigramTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
