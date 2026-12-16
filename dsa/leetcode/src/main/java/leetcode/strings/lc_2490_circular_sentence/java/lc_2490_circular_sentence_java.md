<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2490 — Circular Sentence

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2490** | 🟢 Easy | String | [`Solution2490_CircularSentence_Approach1.java`](./Solution2490_CircularSentence_Approach1.java) · [`Solution2490_CircularSentence_Approach2.java`](./Solution2490_CircularSentence_Approach2.java) | [Open Problem](https://leetcode.com/problems/circular-sentence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **sentence** is a list of words that are separated by a**single** space with no leading or trailing spaces.

  * For example, `"Hello World"`, `"HELLO"`, `"hello world hello world"` are all sentences.



Words consist of **only** uppercase and lowercase English letters. Uppercase and lowercase English letters are considered different.

A sentence is **circular** if:

  * The last character of each word in the sentence is equal to the first character of its next word.
  * The last character of the last word is equal to the first character of the first word.



For example, `"leetcode exercises sound delightful"`, `"eetcode"`, `"leetcode eats soul" `are all circular sentences. However, `"Leetcode is cool"`, `"happy Leetcode"`, `"Leetcode"` and `"I like Leetcode"` are **not** circular sentences.

Given a string `sentence`, return `true` _if it is circular_. Otherwise, return `false`.

**Example 1:**
    
    
    **Input:** sentence = "leetcode exercises sound delightful"
    **Output:** true
    **Explanation:** The words in sentence are ["leetcode", "exercises", "sound", "delightful"].
    - leetcod _e_ 's last character is equal to _e_ xercises's first character.
    - exercise _s_ 's last character is equal to _s_ ound's first character.
    - soun _d_ 's last character is equal to _d_ elightful's first character.
    - delightfu _l_ 's last character is equal to _l_ eetcode's first character.
    The sentence is circular.

**Example 2:**
    
    
    **Input:** sentence = "eetcode"
    **Output:** true
    **Explanation:** The words in sentence are ["eetcode"].
    - eetcod _e_ 's last character is equal to _e_ etcode's first character.
    The sentence is circular.

**Example 3:**
    
    
    **Input:** sentence = "Leetcode is cool"
    **Output:** false
    **Explanation:** The words in sentence are ["Leetcode", "is", "cool"].
    - Leetcod _e_ 's last character is **not** equal to _i_ s's first character.
    The sentence is **not** circular.

**Constraints:**

  * `1 <= sentence.length <= 500`
  * `sentence` consist of only lowercase and uppercase English letters and spaces.
  * The words in `sentence` are separated by a single space.
  * There are no leading or trailing spaces.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2490_CircularSentence_Approach1.java`](./Solution2490_CircularSentence_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Code (all beats 100%)**

**Without comments**

**Complexity**

- Time complexity: O(n)

- Space complexity: O(1)

**Intuition**

A circular sentence has two key properties:

1. The first character of the first word matches the last character of the last word
2. For any two consecutive words, the last character of the first word matches the first character of the second word

**Approach**

1. First Character-Last Character Check:
- Compare sentence[0] with sentence[n-1] to verify the circular property between first and last characters
- This handles the "wrap-around" requirement efficiently
2. Adjacent Words Check:
- Look for space characters as they indicate word boundaries
- When a space is found at position i:
    - sentence[i-1] is the last character of current word
    - sentence[i+1] is the first character of next word
    - These must match for the sentence to be circular

- Avoids splitting the string into words, making it memory efficient
- Handles the checks in-place using character comparisons

**Example**

For "leetcode exercises sound"

- First-Last check: \'l\' matches \'d\' **\u2713**
- At first space: \'e\' matches \'e\' **\u2713**
- At second space: \'s\' matches \'s\' **\u2713** Therefore, it\'s a circular sentence!

**Still dont understand string/array/pointers**

**Video with IMO best explained:** google "Pointers in C / C++ [Full Course]"
(leetscode flag video in solution :)

**Most common/key Interview String Problems**

[[3. Longest Substring Without Repeating Characters]](https://leetcode.com/problems/longest-substring-without-repeating-characters) [[76. Minimum Window Substring]](https://leetcode.com/problems/minimum-window-substring) [[10. Regular Expression Matching]](https://leetcode.com/problems/regular-expression-matching) [[72. Edit Distance]](https://leetcode.com/problems/edit-distance) [[8. String to Integer (atoi)]](https://leetcode.com/problems/string-to-integer-atoi) [[49. Group Anagrams]](https://leetcode.com/problems/group-anagrams) [[5. Longest Palindromic Substring]](https://leetcode.com/problems/longest-palindromic-substring) [[6. ZigZag Conversion]](https://leetcode.com/problems/zigzag-conversion) [[20. Valid Parentheses]](https://leetcode.com/problems/valid-parentheses) [[443. String Compression]](https://leetcode.com/problems/string-compression)

**[Interview Questions and Answers Repository](https://github.com/RooTinfinite/Interview-questions-and-answers)**

**Interview Priorities**

| Patterns                | Difficulty | Interview Frequently           |
|----------------------|---------------------|----------------------|
| **Basic [Array](https://leetcode.com/problems/two-sum/solutions/5999466/beats-100-explained-step-by-step-list-most-common-array-inverview) / String**                 | **Easy**              | **Very High**               |
| **Two Pointers**         | **Easy**                | **High**                 |
| **Sliding Window**       | **Easy**                | **High**                 |
| **Breadth-First Search** | **Easy**                | **High**                 |
| **Depth-First Search**   | **Medium**              | **High**                 |
| **[Backtracking](https://leetcode.com/problems/letter-combinations-of-a-phone-number/solutions/5976064/complex-backtracking-interview-prepare-list-of-backtracking-questions-beats-100)**         | **High**                | **High**                 |
| Heap                 | Medium              | Medium               |
| Binary Search        | Easy                | Medium               |
| [Dynamic Programming](https://leetcode.com/problem-list/atwflvk7/)  | High                | Medium               |
| Divide and Conquer   | Medium              | Low                  |
| Trie                 | Medium              | Low                  |
| Union Find           | Medium              | Low                  |
| Greedy               | High                | Low                  |

_Explanation source: [original post](https://leetcode.com/problems/circular-sentence/solutions/5995054/)_

```java
import java.util.*;

public class Solution2490_CircularSentence_Approach1 {

    public boolean isCircularSentence(String sentence) {
        // Use the split function to store the words in an array.
        String words[] = sentence.split(" ");
        int n = words.length;

        // Start comparing from the last character of the last word.
        char last = words[n - 1].charAt(words[n - 1].length() - 1);

        for (int i = 0; i < n; i++) {
            // If this character is not equal to the first character of current word, return
            // false.
            if (words[i].charAt(0) != last) return false;
            last = words[i].charAt(words[i].length() - 1);
        }

        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2490_CircularSentence_Approach2.java`](./Solution2490_CircularSentence_Approach2.java)

```java
import java.util.*;

public class Solution2490_CircularSentence_Approach2 {

    public boolean isCircularSentence(String sentence) {
        for (int i = 0; i < sentence.length(); ++i) if (
            sentence.charAt(i) == ' ' &&
            sentence.charAt(i - 1) != sentence.charAt(i + 1)
        ) return false;
        return sentence.charAt(0) == sentence.charAt(sentence.length() - 1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2490_CircularSentence_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2490_circular_sentence/java/Solution2490_CircularSentence_Approach1Test.java)
- [`Solution2490_CircularSentence_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2490_circular_sentence/java/Solution2490_CircularSentence_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
