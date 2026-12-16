<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1858 — Longest Word With All Prefixes

### *Trees & Tries · Array, String, Depth-First Search, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1858** | 🟡 Medium | Array, String, Depth-First Search, Trie | [`Solution1858_LongestWordWithAllPrefixes_Approach1.java`](./Solution1858_LongestWordWithAllPrefixes_Approach1.java) · [`Solution1858_LongestWordWithAllPrefixes_Approach2.java`](./Solution1858_LongestWordWithAllPrefixes_Approach2.java) | [Open Problem](https://leetcode.com/problems/longest-word-with-all-prefixes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/longest-word-with-all-prefixes/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1858_LongestWordWithAllPrefixes_Approach1.java`](./Solution1858_LongestWordWithAllPrefixes_Approach1.java)

```java
import java.util.*;

public class Solution1858_LongestWordWithAllPrefixes_Approach1 {

    public String longestWord(String[] words) {
        // Sort the words lexicographically
        Arrays.sort(words);

        // Set to store valid words
        Set<String> validWords = new HashSet<>();
        String longestValidWord = "";

        // Iterate through each word
        for (String currentWord : words) {
            // Check if the word is of length 1 or if its prefix exists in the set
            if (
                currentWord.length() == 1 ||
                validWords.contains(
                    currentWord.substring(0, currentWord.length() - 1)
                )
            ) {
                // Add the current word to the set of valid words
                validWords.add(currentWord);

                // Update the longest valid word if necessary
                if (longestValidWord.length() < currentWord.length()) {
                    longestValidWord = currentWord;
                }
            }
        }

        // Return the longest valid word found
        return longestValidWord;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1858_LongestWordWithAllPrefixes_Approach2.java`](./Solution1858_LongestWordWithAllPrefixes_Approach2.java)

```java
import java.util.*;

public class Solution1858_LongestWordWithAllPrefixes_Approach2 {

    public String longestWord(String[] words) {
        Trie trie = new Trie();
        String longestValidWord = "";

        // Insert all words into the trie
        for (String word : words) {
            trie.insert(word);
        }

        // Check each word and update the longest valid word
        for (String word : words) {
            if (trie.hasAllPrefixes(word)) {
                if (
                    word.length() > longestValidWord.length() ||
                    (word.length() == longestValidWord.length() &&
                        word.compareTo(longestValidWord) < 0)
                ) {
                    longestValidWord = word;
                }
            }
        }

        return longestValidWord;
    }

    private static class Trie {

        private static class TrieNode {

            TrieNode[] children = new TrieNode[26];
            boolean isEndOfWord;
        }

        private final TrieNode root = new TrieNode();

        // Insert a word into the trie
        public void insert(String word) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                int index = c - 'a';
                if (node.children[index] == null) {
                    node.children[index] = new TrieNode();
                }
                node = node.children[index];
            }
            node.isEndOfWord = true;
        }

        // Check if all prefixes of the word exist in the trie
        public boolean hasAllPrefixes(String word) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                node = node.children[c - 'a'];
                if (node == null || !node.isEndOfWord) {
                    return false;
                }
            }
            return true;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1858_LongestWordWithAllPrefixes_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1858_longest_word_with_all_prefixes/java/Solution1858_LongestWordWithAllPrefixes_Approach1Test.java)
- [`Solution1858_LongestWordWithAllPrefixes_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1858_longest_word_with_all_prefixes/java/Solution1858_LongestWordWithAllPrefixes_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
