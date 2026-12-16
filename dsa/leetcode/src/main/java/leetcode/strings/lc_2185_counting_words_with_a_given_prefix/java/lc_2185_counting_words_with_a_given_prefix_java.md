<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2185 — Counting Words With a Given Prefix

### *Strings · Array, String, String Matching*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2185** | 🟢 Easy | Array, String, String Matching | [`Solution2185_CountingWordsWithAGivenPrefix_Approach1.java`](./Solution2185_CountingWordsWithAGivenPrefix_Approach1.java) · [`Solution2185_CountingWordsWithAGivenPrefix_Approach2.java`](./Solution2185_CountingWordsWithAGivenPrefix_Approach2.java) · [`Solution2185_CountingWordsWithAGivenPrefix_Approach3.java`](./Solution2185_CountingWordsWithAGivenPrefix_Approach3.java) | [Open Problem](https://leetcode.com/problems/counting-words-with-a-given-prefix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of strings `words` and a string `pref`.

Return _the number of strings in_`words` _that contain_`pref` _as a**prefix**_.

A **prefix** of a string `s` is any leading contiguous substring of `s`.

**Example 1:**
    
    
    **Input:** words = ["pay","**_at_** tention","practice","_**at**_ tend"], pref = "at"
    **Output:** 2
    **Explanation:** The 2 strings that contain "at" as a prefix are: "_**at**_ tention" and "_**at**_ tend".
    

**Example 2:**
    
    
    **Input:** words = ["leetcode","win","loops","success"], pref = "code"
    **Output:** 0
    **Explanation:** There are no strings that contain "code" as a prefix.
    

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length, pref.length <= 100`
  * `words[i]` and `pref` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2185_CountingWordsWithAGivenPrefix_Approach1.java`](./Solution2185_CountingWordsWithAGivenPrefix_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**🌟 Count Prefix Matches**

In this problem, you are given an array of strings `words` and a string `pref`. The task is to return the number of strings in `words` that contain `pref` as a prefix. A **prefix** refers to the beginning part of a string.

**Channel https://www.youtube.com/@Sumeet_Sharma-1**

**Telegram https://t.me/leetmath**

**10 jan Simple Solution : [SOlUTION](https://leetcode.com/problems/word-subsets/solutions/6257553/memset-max-freq-detailed-explanation-solution/)**

---

**🧠 Intuition**

A **prefix** is the starting substring of a given string. To solve the problem:
1. We will iterate through the list of strings in `words`.
2. For each string, we will check if it starts with the given prefix `pref`.
3. We will count how many strings in the array match the prefix condition.

**Example**

- For the string `"pay"` and the prefix `"at"`, we check if `"pay"` starts with `"at"`. It does NOt , so it's not a match.
- For the string `"attention"` and the prefix `"at"`, we check if `"attention"` starts with `"at"`. It does, so it's a match.
- For the string `"practice"` and the prefix `"at"`, we check if `"practice"` starts with `"at"`. It does NOt , so it's not a match.
- For the string `"attend"` and the prefix `"at"`, we check if `"attend"` starts with `"at"`. It does, so it's a match.

---

**🛠️ Approach**

Here’s how to approach solving the problem step-by-step:

1. **Iterate Through the Array**:
   - Loop through each string in the `words` array.

2. **Check for Prefix**:
   - For each string, check if it starts with the given prefix `pref`.
   - In Python, you can use the built-in method `startswith()`. Other languages have similar methods or you can manually compare the first characters.

3. **Count Matches**:
   - Maintain a counter variable to track how many words start with the prefix `pref`.
   - Every time a match is found, increment the counter by 1.

4. **Return Result**:
   - After checking all words, return the final count of prefix matches.

---

**📊 Complexity**

**Time Complexity**

- **O(n * m)**
  - \(n\) is the number of words in the array.
  - \(m\) is the average length of each word.
  - For each word, checking the prefix using `startswith()` takes \(O(m)\) time.

**Space Complexity**

- **O(1)**
  - We only use a counter variable for storing the result, so the space complexity is constant.

---

**Trie Aproch**

_Explanation source: [original post](https://leetcode.com/problems/counting-words-with-a-given-prefix/solutions/6251654/)_

```java
import java.util.*;

public class Solution2185_CountingWordsWithAGivenPrefix_Approach1 {

    public int prefixCount(String[] words, String pref) {
        int count = 0;
        for (String word : words) {
            count += hasPrefix(word, pref);
        }
        return count;
    }

    // Returns 1 if str has pref as prefix, 0 otherwise
    private int hasPrefix(String str, String pref) {
        int itr;
        // Compare characters until we reach end of either string
        for (itr = 0; itr < str.length() && itr < pref.length(); itr++) {
            if (str.charAt(itr) != pref.charAt(itr)) {
                return 0; // Mismatch found
            }
        }

        // Check if we've matched entire prefix
        if (itr != pref.length()) {
            return 0; // str is shorter than pref
        }
        return 1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2185_CountingWordsWithAGivenPrefix_Approach2.java`](./Solution2185_CountingWordsWithAGivenPrefix_Approach2.java)

```java
import java.util.*;

public class Solution2185_CountingWordsWithAGivenPrefix_Approach2 {

    public int prefixCount(String[] words, String pref) {
        int count = 0;
        for (String word : words) {
            if (word.startsWith(pref)) {
                count++; // Found a string with pref as prefix
            }
        }
        return count;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2185_CountingWordsWithAGivenPrefix_Approach3.java`](./Solution2185_CountingWordsWithAGivenPrefix_Approach3.java)

```java
import java.util.*;

public class Solution2185_CountingWordsWithAGivenPrefix_Approach3 {

    public int prefixCount(String[] words, String pref) {
        int count = 0;
        Trie trie = new Trie();

        // Add all words to trie
        for (String word : words) {
            trie.addWord(word);
        }
        return trie.countPrefix(pref);
    }

    private class Trie {

        // Node class represents each character in Trie
        class Node {

            // Links to child nodes
            Node[] links;
            // Number of strings having prefix till this node
            int count;

            Node() {
                // For lowercase English letters
                links = new Node[26];
                count = 0;
            }
        }

        Node root;

        Trie() {
            root = new Node();
        }

        // Add word to trie and update prefix counts
        public void addWord(String word) {
            Node curr = root;
            for (int i = 0; i < word.length(); i++) {
                char c = word.charAt(i);
                if (curr.links[c - 'a'] == null) {
                    curr.links[c - 'a'] = new Node();
                }
                curr = curr.links[c - 'a'];
                curr.count++; // Increment count for this prefix
            }
        }

        // Return count of strings having pref as prefix
        public int countPrefix(String pref) {
            Node curr = root;
            for (int i = 0; i < pref.length(); i++) {
                char c = pref.charAt(i);
                if (curr.links[c - 'a'] == null) {
                    return 0; // Prefix not found
                }
                curr = curr.links[c - 'a'];
            }
            return curr.count; // Return count at last node
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2185_CountingWordsWithAGivenPrefix_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2185_counting_words_with_a_given_prefix/java/Solution2185_CountingWordsWithAGivenPrefix_Approach1Test.java)
- [`Solution2185_CountingWordsWithAGivenPrefix_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2185_counting_words_with_a_given_prefix/java/Solution2185_CountingWordsWithAGivenPrefix_Approach2Test.java)
- [`Solution2185_CountingWordsWithAGivenPrefix_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2185_counting_words_with_a_given_prefix/java/Solution2185_CountingWordsWithAGivenPrefix_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
