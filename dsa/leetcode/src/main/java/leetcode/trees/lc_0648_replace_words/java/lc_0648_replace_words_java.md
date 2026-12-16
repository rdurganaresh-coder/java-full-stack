<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #648 — Replace Words

### *Trees & Tries · Array, Hash Table, String, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#648** | 🟡 Medium | Array, Hash Table, String, Trie | [`Solution0648_ReplaceWords_Approach1.java`](./Solution0648_ReplaceWords_Approach1.java) · [`Solution0648_ReplaceWords_Approach2.java`](./Solution0648_ReplaceWords_Approach2.java) | [Open Problem](https://leetcode.com/problems/replace-words/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In English, we have a concept called **root** , which can be followed by some other word to form another longer word - let's call this word **derivative**. For example, when the **root** `"help"` is followed by the word `"ful"`, we can form a derivative `"helpful"`.

Given a `dictionary` consisting of many **roots** and a `sentence` consisting of words separated by spaces, replace all the derivatives in the sentence with the **root** forming it. If a derivative can be replaced by more than one **root** , replace it with the **root** that has **the shortest length**.

Return _the`sentence`_ after the replacement.

**Example 1:**
    
    
    **Input:** dictionary = ["cat","bat","rat"], sentence = "the cattle was rattled by the battery"
    **Output:** "the cat was rat by the bat"
    

**Example 2:**
    
    
    **Input:** dictionary = ["a","b","c"], sentence = "aadsfasf absbs bbab cadsfafs"
    **Output:** "a a b c"
    

**Constraints:**

  * `1 <= dictionary.length <= 1000`
  * `1 <= dictionary[i].length <= 100`
  * `dictionary[i]` consists of only lower-case letters.
  * `1 <= sentence.length <= 10^6`
  * `sentence` consists of only lower-case letters and spaces.
  * The number of words in `sentence` is in the range `[1, 1000]`
  * The length of each word in `sentence` is in the range `[1, 1000]`
  * Every two consecutive words in `sentence` will be separated by exactly one space.
  * `sentence` does not have leading or trailing spaces.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0648_ReplaceWords_Approach1.java`](./Solution0648_ReplaceWords_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The goal of this problem is to replace words in a sentence with their corresponding roots from a given dictionary. The solution involves efficiently checking each word in the sentence to see if it starts with any of the roots in the dictionary. If a word starts with a root, it should be replaced with that root. To ensure that the solution is efficient and scalable, a Trie (prefix tree) data structure is used, which allows for fast prefix search operations.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Trie Construction:**
   - First, we create a Trie data structure to store all the roots from the dictionary. Each node in the Trie represents a character, and nodes are linked to form paths representing the roots.
   - We insert each root into the Trie. During insertion, if a character is not already a child of the current node, a new Trie node is created.

2. **Sentence Processing:**
   - Split the sentence into individual words.
   - For each word, search the Trie to find the shortest prefix that matches any root in the Trie.
   - If a matching prefix is found, replace the word with this prefix. If no matching prefix is found, retain the original word.
   - Reconstruct the sentence from the processed words.

3. **Trie Search:**
   - To search for the shortest prefix, traverse the Trie character by character.
   - If a node is marked as the end of a root during traversal, return the prefix up to that node.
   - If traversal ends without finding any root, return the original word.

**Complexity**

- **Time Complexity:**
  - **Trie Construction:** Inserting each root into the Trie takes O(L), where L is the length of the root. For N roots, this results in O(NL) time.
  - **Sentence Processing:** For each word in the sentence, the Trie is traversed character by character, taking O(L\') time per word, where L\' is the length of the word. For M words in the sentence, this results in O(M * L\') time.
  - Overall, the time complexity is O(NL + M * L\'), where N is the number of roots, L is the average length of the roots, M is the number of words in the sentence, and L\' is the average length of the words.

- **Space Complexity:**
  - The space complexity is O(26 * NL) for storing the Trie nodes, where each node can have up to 26 children (one for each lowercase letter).
  - Additionally, storing the input sentence and the resulting sentence takes O(M * L\') space.
  - Overall, the space complexity is O(NL + M * L\').

**Explanation Using Tables**

| **Step** | **Operation** | **Description** |
|----------|---------------|-----------------|
| 1        | Insert "cat"  | Create nodes for \'c\', \'a\', \'t\' in the Trie and mark \'t\' as end. |
| 2        | Insert "bat"  | Create nodes for \'b\', \'a\', \'t\' in the Trie and mark \'t\' as end. |
| 3        | Insert "rat"  | Create nodes for \'r\', \'a\', \'t\' in the Trie and mark \'t\' as end. |
| 4        | Process "the" | No root match in Trie, retain "the". |
| 5        | Process "cattle" | Match \'cat\', replace "cattle" with "cat". |
| 6        | Process "was" | No root match in Trie, retain "was". |
| 7        | Process "rattled" | Match \'rat\', replace "rattled" with "rat". |
| 8        | Process "by" | No root match in Trie, retain "by". |
| 9        | Process "the" | No root match in Trie, retain "the". |
| 10       | Process "battery" | Match \'bat\', replace "battery" with "bat". |
| 11       | Combine Words | Join processed words to form the final sentence. |

**Step By Step Explanation**

1. **Trie Construction**
   - First, we need to construct a Trie from the dictionary of roots.
   - Each node in the Trie represents a character.
   - We will insert each root word into the Trie, marking the end of each root.

   **Example Dictionary:**

   **Trie Construction Table:**
   | Root | Trie Construction                                |
   |------|-------------------------------------------------|
   | "cat"| c -> a -> t (mark \'t\' as end)                   |
   | "bat"| b -> a -> t (mark \'t\' as end)                   |
   | "rat"| r -> a -> t (mark \'t\' as end)                   |

2. **Sentence Processing**
   - Split the input sentence into individual words.
   - For each word, traverse the Trie to find the shortest root that matches the beginning of the word.
   - If a root is found, replace the word with that root. If no root is found, retain the original word.

   **Example Sentence:**

   **Sentence Processing Table:**
   | Word     | Trie Traversal Result | Replacement |
   |----------|-----------------------|-------------|
   | "the"    | No match              | "the"       |
   | "cattle" | Match with "cat"      | "cat"       |
   | "was"    | No match              | "was"       |
   | "rattled"| Match with "rat"      | "rat"       |
   | "by"     | No match              | "by"        |
   | "the"    | No match              | "the"       |
   | "battery"| Match with "bat"      | "bat"       |

3. **Final Sentence Construction**
   - Combine the processed words to form the final sentence.

   **Final Sentence:**

_Explanation source: [original post](https://leetcode.com/problems/replace-words/solutions/5271643/)_

```java
import java.util.*;

public class Solution0648_ReplaceWords_Approach1 {

    public String replaceWords(List<String> dictionary, String sentence) {
        String[] wordArray = sentence.split(" ");
        Set<String> dictSet = new HashSet<>(dictionary);

        // Replace each word in sentence with the corresponding shortest root
        for (int i = 0; i < wordArray.length; i++) {
            wordArray[i] = shortestRoot(wordArray[i], dictSet);
        }

        return String.join(" ", wordArray);
    }

    private String shortestRoot(String word, Set<String> dictSet) {
        // Find the shortest root of the word in the dictionary
        for (int i = 1; i <= word.length(); i++) {
            String root = word.substring(0, i);
            if (dictSet.contains(root)) {
                return root;
            }
        }
        // There is not a corresponding root in the dictionary
        return word;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0648_ReplaceWords_Approach2.java`](./Solution0648_ReplaceWords_Approach2.java)

```java
import java.util.*;

class TrieNode {

    boolean isEnd;
    TrieNode[] children;

    TrieNode() {
        isEnd = false;
        children = new TrieNode[26];
    }
}

class Trie {

    private TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode current = root;
        for (char c : word.toCharArray()) {
            if (current.children[c - 'a'] == null) {
                current.children[c - 'a'] = new TrieNode();
            }
            current = current.children[c - 'a'];
        }
        current.isEnd = true;
    }

    // Find the shortest root of the word in the trie
    public String shortestRoot(String word) {
        TrieNode current = root;
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (current.children[c - 'a'] == null) {
                // There is not a corresponding root in the trie
                return word;
            }
            current = current.children[c - 'a'];
            if (current.isEnd) {
                return word.substring(0, i + 1);
            }
        }
        // There is not a corresponding root in the trie
        return word;
    }
}

public class Solution0648_ReplaceWords_Approach2 {

    public String replaceWords(List<String> dictionary, String sentence) {
        String wordArray[] = sentence.split(" ");

        Trie dictTrie = new Trie();
        for (String word : dictionary) {
            dictTrie.insert(word);
        }

        // Replace each word in the sentence with the corresponding shortest root
        for (int word = 0; word < wordArray.length; word++) {
            wordArray[word] = dictTrie.shortestRoot(wordArray[word]);
        }

        return String.join(" ", wordArray);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0648_ReplaceWords_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0648_replace_words/java/Solution0648_ReplaceWords_Approach1Test.java)
- [`Solution0648_ReplaceWords_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0648_replace_words/java/Solution0648_ReplaceWords_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
