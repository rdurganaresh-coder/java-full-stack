<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #692 — Top K Frequent Words

### *Trees & Tries · Array, Hash Table, String, Trie, Sorting, Heap (Priority Queue), Bucket Sort, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#692** | 🟡 Medium | Array, Hash Table, String, Trie, Sorting, Heap (Priority Queue), Bucket Sort, Counting | [`Solution0692_TopKFrequentWords.java`](./Solution0692_TopKFrequentWords.java) | [Open Problem](https://leetcode.com/problems/top-k-frequent-words/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of strings `words` and an integer `k`, return _the_`k` _most frequent strings_.

Return the answer **sorted** by **the frequency** from highest to lowest. Sort the words with the same frequency by their **lexicographical order**.

**Example 1:**
    
    
    **Input:** words = ["i","love","leetcode","i","love","coding"], k = 2
    **Output:** ["i","love"]
    **Explanation:** "i" and "love" are the two most frequent words.
    Note that "i" comes before "love" due to a lower alphabetical order.
    

**Example 2:**
    
    
    **Input:** words = ["the","day","is","sunny","the","the","the","sunny","is","is"], k = 4
    **Output:** ["the","is","sunny","day"]
    **Explanation:** "the", "is", "sunny" and "day" are the four most frequent words, with the number of occurrence being 4, 3, 2 and 1 respectively.
    

**Constraints:**

  * `1 <= words.length <= 500`
  * `1 <= words[i].length <= 10`
  * `words[i]` consists of lowercase English letters.
  * `k` is in the range `[1, The number of **unique** words[i]]`



**Follow-up:** Could you solve it in `O(n log(k))` time and `O(n)` extra space?

---

## ☕ Java Solutions

### 💡 Approach 1: 🔝📝 "Top-K Frequent Words" — Frequency with Lexicographic Order 📝🔝 || C++ || Java || Python || — [`Solution0692_TopKFrequentWords.java`](./Solution0692_TopKFrequentWords.java)

#### 📝 Explanation

**Intuition**

We are given a list of words and a number k. The task is to return the k most frequent words, sorted by:

Frequency (high to low).

If frequency is the same, lexicographical order (low to high).

**Approach**

1. Use a HashMap to count the frequency of each word.

2. Store the pairs (word, frequency) in a list.

3. Sort the list:

+ By frequency (descending).

+ Lexicographically if frequency is the same.

4. Return the top k words from the sorted list.

**Complexity**

- Time Complexity:
O(nlogn) — for sorting the frequency list.

- Space Complexity:
O(n) — for storing the frequency map and sorted list.

_Explanation source: [original post](https://leetcode.com/problems/top-k-frequent-words/solutions/8648271/)_

```java
import java.util.*;

public class Solution0692_TopKFrequentWords {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> map = new HashMap<>();

        // Step 1: Count frequencies
        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        // Step 2: Transfer to list and sort
        List<Map.Entry<String, Integer>> list = new ArrayList<>(map.entrySet());

        list.sort((a, b) -> {
            if (!a.getValue().equals(b.getValue())) {
                return b.getValue() - a.getValue(); // frequency descending
            }
            return a.getKey().compareTo(b.getKey()); // lexicographically ascending
        });

        // Step 3: Collect top k
        List<String> res = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            res.add(list.get(i).getKey());
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0692_TopKFrequentWordsTest.java`](../../../../../../test/java/leetcode/trees/lc_0692_top_k_frequent_words/java/Solution0692_TopKFrequentWordsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
