<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #792 — Number of Matching Subsequences

### *Trees & Tries · Array, Hash Table, String, Binary Search, Dynamic Programming, Trie, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#792** | 🟡 Medium | Array, Hash Table, String, Binary Search, Dynamic Programming, Trie, Sorting | [`Solution0792_NumberOfMatchingSubsequences.java`](./Solution0792_NumberOfMatchingSubsequences.java) | [Open Problem](https://leetcode.com/problems/number-of-matching-subsequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` and an array of strings `words`, return _the number of_ `words[i]` _that is a subsequence of_ `s`.

A **subsequence** of a string is a new string generated from the original string with some characters (can be none) deleted without changing the relative order of the remaining characters.

  * For example, `"ace"` is a subsequence of `"abcde"`.



**Example 1:**
    
    
    **Input:** s = "abcde", words = ["a","bb","acd","ace"]
    **Output:** 3
    **Explanation:** There are three strings in words that are a subsequence of s: "a", "acd", "ace".
    

**Example 2:**
    
    
    **Input:** s = "dsahjpjauf", words = ["ahjpjau","ja","ahbwzgqnuk","tnmlanowax"]
    **Output:** 2
    

**Constraints:**

  * `1 <= s.length <= 5 * 10^4`
  * `1 <= words.length <= 5000`
  * `1 <= words[i].length <= 50`
  * `s` and `words[i]` consist of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 Fast Match Tracker: Count Matching Subsequences in One Pass! — [`Solution0792_NumberOfMatchingSubsequences.java`](./Solution0792_NumberOfMatchingSubsequences.java)

#### 📝 Explanation

**🧠 Intuition**

Checking every word one-by-one in `s` leads to repetitive scans. Instead, we can flip the problem:
**Let each character in `s` process all the words that are "waiting" for it.**

This is inspired by a **bucket-based approach**, where each character points to a queue of words waiting for it as the next letter.

---

**🔍 Approach**

1. Create a hashmap `buckets` where each key is a character `'a'`–`'z'` and value is a queue of `(word, position)` pairs.
2. Each word starts in the queue of its first character, pointing to index 0.
3. As we process characters in `s`, we:

   * Pop all words waiting for that character.
   * Advance their index and reassign them to the queue of their next required character.
   * If the index reaches the end of the word, it’s a matching subsequence.

This way, every word progresses linearly through `s`, making it highly efficient.

---

**⏱️ Complexity**

* **Time complexity:** $O(s + \sum{\text{len(word)}})$
  We process each character in `s` once and move each word's pointer at most its length.

* **Space complexity:** $O(\sum{\text{len(word)}})$
  We store pointers to each word's current matching state in queues.

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/number-of-matching-subsequences/solutions/6982860/)_

```java
import java.util.*;

public class Solution0792_NumberOfMatchingSubsequences {
    public int numMatchingSubseq(String s, String[] words) {
        Map<Character, Queue<Pair<String, Integer>>> buckets = new HashMap<>();
        for (char ch = 'a'; ch <= 'z'; ch++)
            buckets.put(ch, new LinkedList<>());

        for (String word : words)
            buckets.get(word.charAt(0)).offer(new Pair<>(word, 0));

        int count = 0;
        for (char c : s.toCharArray()) {
            Queue<Pair<String, Integer>> queue = buckets.get(c);
            int size = queue.size();
            while (size-- > 0) {
                Pair<String, Integer> pair = queue.poll();
                String word = pair.getKey();
                int idx = pair.getValue() + 1;
                if (idx == word.length()) count++;
                else buckets.get(word.charAt(idx)).offer(new Pair<>(word, idx));
            }
        }

        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0792_NumberOfMatchingSubsequencesTest.java`](../../../../../../test/java/leetcode/trees/lc_0792_number_of_matching_subsequences/java/Solution0792_NumberOfMatchingSubsequencesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
