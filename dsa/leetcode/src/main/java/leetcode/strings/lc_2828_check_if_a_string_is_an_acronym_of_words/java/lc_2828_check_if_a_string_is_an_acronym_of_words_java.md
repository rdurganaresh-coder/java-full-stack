<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2828 — Check if a String Is an Acronym of Words

### *Strings · Array, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2828** | 🟢 Easy | Array, String | [`Solution2828_CheckIfAStringIsAnAcronymOfWords.java`](./Solution2828_CheckIfAStringIsAnAcronymOfWords.java) | [Open Problem](https://leetcode.com/problems/check-if-a-string-is-an-acronym-of-words/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of strings `words` and a string `s`, determine if `s` is an **acronym** of words.

The string `s` is considered an acronym of `words` if it can be formed by concatenating the **first** character of each string in `words` **in order**. For example, `"ab"` can be formed from `["apple", "banana"]`, but it can't be formed from `["bear", "aardvark"]`.

Return `true` _if_`s` _is an acronym of_`words` _, and_`false` _otherwise._

**Example 1:**
    
    
    **Input:** words = ["alice","bob","charlie"], s = "abc"
    **Output:** true
    **Explanation:** The first character in the words "alice", "bob", and "charlie" are 'a', 'b', and 'c', respectively. Hence, s = "abc" is the acronym. 
    

**Example 2:**
    
    
    **Input:** words = ["an","apple"], s = "a"
    **Output:** false
    **Explanation:** The first character in the words "an" and "apple" are 'a' and 'a', respectively. 
    The acronym formed by concatenating these characters is "aa". 
    Hence, s = "a" is not the acronym.
    

**Example 3:**
    
    
    **Input:** words = ["never","gonna","give","up","on","you"], s = "ngguoy"
    **Output:** true
    **Explanation:** By concatenating the first character of the words in the array, we get the string "ngguoy". 
    Hence, s = "ngguoy" is the acronym.
    

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 10`
  * `1 <= s.length <= 100`
  * `words[i]` and `s` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple One-Pass Java Solution | O(n) Time & O(1) Space — [`Solution2828_CheckIfAStringIsAnAcronymOfWords.java`](./Solution2828_CheckIfAStringIsAnAcronymOfWords.java)

#### 📝 Explanation

**Intuition**

My first thought was to compare the first character of each word with the corresponding character in the given string. If all characters match, the string is an acronym of the given words.

**Approach**

1. First, check whether the number of words is equal to the length of the given string. If not, return `false`.
2. Iterate through the words using a for loop.
3. Compare the first character of each word with the corresponding character in the string.
4. If any character doesn't match, return `false`.
5. If all characters match, return `true`.

**Complexity**

- **Time Complexity:** O(n) – We iterate through the list of words only once.
- **Space Complexity:** O(1) – We use only a constant amount of extra space.

_Explanation source: [original post](https://leetcode.com/problems/check-if-a-string-is-an-acronym-of-words/solutions/8644331/)_

```java
import java.util.*;

public class Solution2828_CheckIfAStringIsAnAcronymOfWords {
    public boolean isAcronym(List<String> words, String s) {
        if(words.size()!=s.length()) return false;
        for(int i=0;i<words.size();i++){
            if(words.get(i).charAt(0)!=s.charAt(i)) return false;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2828_CheckIfAStringIsAnAcronymOfWordsTest.java`](../../../../../../test/java/leetcode/strings/lc_2828_check_if_a_string_is_an_acronym_of_words/java/Solution2828_CheckIfAStringIsAnAcronymOfWordsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
