<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1859 — Sorting the Sentence

### *Strings · String, Sorting, Bubble Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1859** | 🟢 Easy | String, Sorting, Bubble Sort | [`Solution1859_SortingTheSentence.java`](./Solution1859_SortingTheSentence.java) | [Open Problem](https://leetcode.com/problems/sorting-the-sentence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **sentence** is a list of words that are separated by a single space with no leading or trailing spaces. Each word consists of lowercase and uppercase English letters.

A sentence can be **shuffled** by appending the **1-indexed word position** to each word then rearranging the words in the sentence.

  * For example, the sentence `"This is a sentence"` can be shuffled as `"sentence4 a3 is2 This1"` or `"is2 sentence4 This1 a3"`.



Given a **shuffled sentence** `s` containing no more than `9` words, reconstruct and return _the original sentence_.

**Example 1:**
    
    
    **Input:** s = "is2 sentence4 This1 a3"
    **Output:** "This is a sentence"
    **Explanation:** Sort the words in s to their original positions "This1 is2 a3 sentence4", then remove the numbers.
    

**Example 2:**
    
    
    **Input:** s = "Myself2 Me1 I4 and3"
    **Output:** "Me Myself and I"
    **Explanation:** Sort the words in s to their original positions "Me1 Myself2 and3 I4", then remove the numbers.
    

**Constraints:**

  * `2 <= s.length <= 200`
  * `s` consists of lowercase and uppercase English letters, spaces, and digits from `1` to `9`.
  * The number of words in `s` is between `1` and `9`.
  * The words in `s` are separated by a single space.
  * `s` contains no leading or trailing spaces.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1859_SortingTheSentence.java`](./Solution1859_SortingTheSentence.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Writing a program that is easily understandable and uses the basic knowledge of strings and array.

**Approach**

The approach followed in this program is:
1. The sentence is store in an array using s.split(" "), where we detect a space we will separate the word and store it in array.
2. We have defined another array to store the words in a sequence.
3. Begin a for loop that goes till the length of the array (i.e. \'n\' here).
4. In the for loop first we will extract the last character of the word and then we will store the word in a new array at the position extracted from the word. We will use the substring function to store the word from 0 to l-1 (l = length of the word here).
5. Make a new string variable and add the word in the new string with a space between them.
6. Return the new string variable formed and trim the end to remove the space.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sorting-the-sentence/solutions/3038987/)_

```java
import java.util.*;

public class Solution1859_SortingTheSentence {
    public String sortSentence(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1859_SortingTheSentenceTest.java`](../../../../../../test/java/leetcode/strings/lc_1859_sorting_the_sentence/java/Solution1859_SortingTheSentenceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
