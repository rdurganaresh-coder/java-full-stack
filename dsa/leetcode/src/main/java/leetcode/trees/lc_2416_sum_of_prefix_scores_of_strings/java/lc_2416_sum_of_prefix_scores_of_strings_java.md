<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2416 — Sum of Prefix Scores of Strings

### *Trees & Tries · Array, String, Trie, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2416** | 🔴 Hard | Array, String, Trie, Counting | [`Solution2416_SumOfPrefixScoresOfStrings.java`](./Solution2416_SumOfPrefixScoresOfStrings.java) | [Open Problem](https://leetcode.com/problems/sum-of-prefix-scores-of-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `words` of size `n` consisting of **non-empty** strings.

We define the **score** of a string `term` as the **number** of strings `words[i]` such that `term` is a **prefix** of `words[i]`.

  * For example, if `words = ["a", "ab", "abc", "cab"]`, then the score of `"ab"` is `2`, since `"ab"` is a prefix of both `"ab"` and `"abc"`.



Return _an array_`answer` _of size_`n` _where_`answer[i]`_is the**sum** of scores of every **non-empty** prefix of _`words[i]`.

**Note** that a string is considered as a prefix of itself.

**Example 1:**
    
    
    **Input:** words = ["abc","ab","bc","b"]
    **Output:** [5,4,3,2]
    **Explanation:** The answer for each string is the following:
    - "abc" has 3 prefixes: "a", "ab", and "abc".
    - There are 2 strings with the prefix "a", 2 strings with the prefix "ab", and 1 string with the prefix "abc".
    The total is answer[0] = 2 + 2 + 1 = 5.
    - "ab" has 2 prefixes: "a" and "ab".
    - There are 2 strings with the prefix "a", and 2 strings with the prefix "ab".
    The total is answer[1] = 2 + 2 = 4.
    - "bc" has 2 prefixes: "b" and "bc".
    - There are 2 strings with the prefix "b", and 1 string with the prefix "bc".
    The total is answer[2] = 2 + 1 = 3.
    - "b" has 1 prefix: "b".
    - There are 2 strings with the prefix "b".
    The total is answer[3] = 2.
    

**Example 2:**
    
    
    **Input:** words = ["abcd"]
    **Output:** [4]
    **Explanation:**
    "abcd" has 4 prefixes: "a", "ab", "abc", and "abcd".
    Each prefix has a score of one, so the total is answer[0] = 1 + 1 + 1 + 1 = 4.
    

**Constraints:**

  * `1 <= words.length <= 1000`
  * `1 <= words[i].length <= 1000`
  * `words[i]` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2416_SumOfPrefixScoresOfStrings.java`](./Solution2416_SumOfPrefixScoresOfStrings.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem can be effectively solved using a Trie (prefix tree) data structure. The Trie structure allows us to efficiently store and traverse the prefixes of words. Each node in the Trie keeps track of how many times a particular prefix has appeared. This enables us to calculate the prefix scores for each word by summing the count of nodes that match the word\'s prefix.

The main idea is to:

1. **Insert each word** into the Trie, where each node tracks how many times a prefix has been encountered.
1. **Query the prefix** score of each word by summing the prefix counts while traversing the Trie.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Trie Construction:

    - Each node of the Trie contains a count (to store the number of words that pass through this node) and an array to hold child nodes corresponding to each character (a-z).
    - When inserting a word, for each character in the word:
        - If the node for the character doesn\u2019t exist, create it.
        - Increment the count for the node to indicate that a word has passed through this node.
1. Prefix Score Calculation:

    - To calculate the prefix score for a word, traverse the Trie for each character in the word.
    - At each step, add the count of the node to the result, which will give the total number of words that share the prefix.
1. Efficiency:

    - Insertion and prefix calculation are both O(L) operations, where L is the length of the word. This ensures efficient processing even for larger input sizes.
1. **Steps:**
    - Insert all words into the Trie:
For each word in the input list, add it to the Trie, updating the count of each node.
    - Calculate the prefix scores:
For each word, traverse the Trie and sum the counts of the nodes along the way to calculate the total prefix score for that word.

**Complexity**

- Time complexity:O(N*W)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(N*W)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sum-of-prefix-scores-of-strings/solutions/5830227/)_

```java
import java.util.*;

class TrieNode {

    TrieNode[] next = new TrieNode[26];
    int cnt = 0;
}

public class Solution2416_SumOfPrefixScoresOfStrings {

    // Initialize the root node of the trie.
    TrieNode root = new TrieNode();

    // Insert function for the word.
    void insert(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            // If new prefix, create a new trie node.
            if (node.next[c - 'a'] == null) {
                node.next[c - 'a'] = new TrieNode();
            }
            // Increment the count of the current prefix.
            node.next[c - 'a'].cnt++;
            node = node.next[c - 'a'];
        }
    }

    // Calculate the prefix count using this function.
    int count(String s) {
        TrieNode node = root;
        int ans = 0;
        // The ans would store the total sum of counts.
        for (char c : s.toCharArray()) {
            ans += node.next[c - 'a'].cnt;
            node = node.next[c - 'a'];
        }
        return ans;
    }

    public int[] sumPrefixScores(String[] words) {
        int N = words.length;
        // Insert words in trie.
        for (int i = 0; i < N; i++) {
            insert(words[i]);
        }
        int[] scores = new int[N];
        for (int i = 0; i < N; i++) {
            // Get the count of all prefixes of given string.
            scores[i] = count(words[i]);
        }
        return scores;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2416_SumOfPrefixScoresOfStringsTest.java`](../../../../../../test/java/leetcode/trees/lc_2416_sum_of_prefix_scores_of_strings/java/Solution2416_SumOfPrefixScoresOfStringsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
