<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1816 — Truncate Sentence

### *Strings · Array, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1816** | 🟢 Easy | Array, String | [`Solution1816_TruncateSentence_Approach1.java`](./Solution1816_TruncateSentence_Approach1.java) · [`Solution1816_TruncateSentence_Approach2.java`](./Solution1816_TruncateSentence_Approach2.java) | [Open Problem](https://leetcode.com/problems/truncate-sentence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **sentence** is a list of words that are separated by a single space with no leading or trailing spaces. Each of the words consists of **only** uppercase and lowercase English letters (no punctuation).

  * For example, `"Hello World"`, `"HELLO"`, and `"hello world hello world"` are all sentences.



You are given a sentence `s`​​​​​​ and an integer `k`​​​​​​. You want to **truncate** `s`​​​​​​ such that it contains only the **first** `k`​​​​​​ words. Return `s`​​​​ _​​ after**truncating** it._

**Example 1:**
    
    
    **Input:** s = "Hello how are you Contestant", k = 4
    **Output:** "Hello how are you"
    **Explanation:**
    The words in s are ["Hello", "how", "are", "you", "Contestant"].
    The first 4 words are ["Hello", "how", "are", "you"].
    Hence, you should return "Hello how are you".
    

**Example 2:**
    
    
    **Input:** s = "What is the solution to this problem", k = 4
    **Output:** "What is the solution"
    **Explanation:**
    The words in s are ["What", "is", "the", "solution", "to", "this", "problem"].
    The first 4 words are ["What", "is", "the", "solution"].
    Hence, you should return "What is the solution".

**Example 3:**
    
    
    **Input:** s = "chopper is not a tanuki", k = 5
    **Output:** "chopper is not a tanuki"
    

**Constraints:**

  * `1 <= s.length <= 500`
  * `k` is in the range `[1, the number of words in s]`.
  * `s` consist of only lowercase and uppercase English letters and spaces.
  * The words in `s` are separated by a single space.
  * There are no leading or trailing spaces.

---

## ☕ Java Solutions

### 💡 Approach 1: 😼 5-Line Java Solution — [`Solution1816_TruncateSentence_Approach1.java`](./Solution1816_TruncateSentence_Approach1.java)

#### 📝 Explanation

**Approach**

We iterate over all chars in the given sentence `s`. Every time we encounter a space `' '`, we know that a word has ended. After encountering `k` words we know where to truncate. Since we are iterating, we can just use the current position `i` together with a `substring`. If we never encountered `k` words, then we can safely return the full sentence.

_Explanation source: [original post](https://leetcode.com/problems/truncate-sentence/solutions/8581182/)_

```java
import java.util.*;

public class Solution1816_TruncateSentence_Approach1 {
    public String truncateSentence(String s, int k) {
        int words = 0;
        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == ' ') words++;
            if(words == k) return s.substring(0,i);
        }

        return s;
    }
}
```

### 💡 Approach 2: Clean ✅ | Simple ✨ | Beats 💯% | 2-Liner 📝| Easy to Understand 💡  — [`Solution1816_TruncateSentence_Approach2.java`](./Solution1816_TruncateSentence_Approach2.java)

#### 📝 Explanation

**Intuition**

This problem asks us to truncate a sentence to keep only the first k words. We need to split the sentence into words, take the first k words, then reconstruct a sentence with proper spacing between words. The key is handling spaces correctly - we need spaces between words but not after the last word.

**Approach**

We'll use a split-slice-join strategy:
1. **Word extraction**: Split the sentence by spaces to get individual words
2. **Iteration control**: Loop exactly k times to process only the required words
3. **Word accumulation**: Add each word to the result string
4. **Space management**: Add spaces between words, but not after the last word
5. **Conditional spacing**: Check if current word is not the last one before adding space

This approach builds the truncated sentence incrementally while managing inter-word spacing.

**Complexity**

- Time complexity: $$O(n)$$
  Where n is the length of the original sentence, for splitting and string concatenation operations.

- Space complexity: $$O(n)$$
  We store the word list and build a new result string.

**Code (My Initial Approach)**

_Explanation source: [original post](https://leetcode.com/problems/truncate-sentence/solutions/7259015/)_

```java
import java.util.*;

public class Solution1816_TruncateSentence_Approach2 {
    public String truncateSentence(String s, int k) {
        String[] words = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < k; i++) {
            if (i > 0) sb.append(" ");
            sb.append(words[i]);
        }
        return sb.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1816_TruncateSentence_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1816_truncate_sentence/java/Solution1816_TruncateSentence_Approach1Test.java)
- [`Solution1816_TruncateSentence_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1816_truncate_sentence/java/Solution1816_TruncateSentence_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
