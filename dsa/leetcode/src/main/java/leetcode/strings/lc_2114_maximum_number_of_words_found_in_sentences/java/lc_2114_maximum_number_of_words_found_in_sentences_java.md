<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2114 — Maximum Number of Words Found in Sentences

### *Strings · Array, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2114** | 🟢 Easy | Array, String | [`Solution2114_MaximumNumberOfWordsFoundInSentences.java`](./Solution2114_MaximumNumberOfWordsFoundInSentences.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-words-found-in-sentences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **sentence** is a list of **words** that are separated by a single space with no leading or trailing spaces.

You are given an array of strings `sentences`, where each `sentences[i]` represents a single **sentence**.

Return _the**maximum number of words** that appear in a single sentence_.

**Example 1:**
    
    
    **Input:** sentences = ["alice and bob love leetcode", "i think so too", _"this is great thanks very much"_]
    **Output:** 6
    **Explanation:** 
    - The first sentence, "alice and bob love leetcode", has 5 words in total.
    - The second sentence, "i think so too", has 4 words in total.
    - The third sentence, "this is great thanks very much", has 6 words in total.
    Thus, the maximum number of words in a single sentence comes from the third sentence, which has 6 words.
    

**Example 2:**
    
    
    **Input:** sentences = ["please wait", _"continue to fight"_ , _"continue to win"_]
    **Output:** 3
    **Explanation:** It is possible that multiple sentences contain the same number of words. 
    In this example, the second and third sentences (underlined) have the same number of words.
    

**Constraints:**

  * `1 <= sentences.length <= 100`
  * `1 <= sentences[i].length <= 100`
  * `sentences[i]` consists only of lowercase English letters and `' '` only.
  * `sentences[i]` does not have leading or trailing spaces.
  * All the words in `sentences[i]` are separated by a single space.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2114_MaximumNumberOfWordsFoundInSentences.java`](./Solution2114_MaximumNumberOfWordsFoundInSentences.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

This one is the same but slightly readable **(UPDATED)**

**Old Code**

So, first of all I initialized **int max = 0**. (It stores the **max words** in each sentences)
Now, we run a for loop which takes the **max between max and the words in that sentence.**

*Let\'s break it down!*
**sentences[i]** is nothing but the sentence at **\'i\' th index** of the String array.
We are **splitting up** all the whitespaces present in it to **calculate number of words.**
**Logic:** If you remove all the whitespaces of that sentence, you get number of words, right?
now we use **.length** method to find the number of words.

**Lets rewind at Math.max:**
Here max is initially 0, and we check **max vs number of words of the sentence present at index of the array.**

Here you get the max number of word, just **return it**!

If my solution and explanation was helpful then

Thank you :)

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-words-found-in-sentences/solutions/1662598/)_

```java
import java.util.*;

public class Solution2114_MaximumNumberOfWordsFoundInSentences {
    public int mostWordsFound(String[] sentences) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2114_MaximumNumberOfWordsFoundInSentencesTest.java`](../../../../../../test/java/leetcode/strings/lc_2114_maximum_number_of_words_found_in_sentences/java/Solution2114_MaximumNumberOfWordsFoundInSentencesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
