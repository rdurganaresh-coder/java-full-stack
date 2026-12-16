<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #208 — Implement Trie (Prefix Tree)

### *Trees & Tries · Hash Table, String, Design, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#208** | 🟡 Medium | Hash Table, String, Design, Trie | [`Solution0208_ImplementTriePrefixTree_Approach1.java`](./Solution0208_ImplementTriePrefixTree_Approach1.java) · [`Solution0208_ImplementTriePrefixTree_Approach2.java`](./Solution0208_ImplementTriePrefixTree_Approach2.java) | [Open Problem](https://leetcode.com/problems/implement-trie-prefix-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A [**trie**](https://en.wikipedia.org/wiki/Trie) (pronounced as "try") or **prefix tree** is a tree data structure used to efficiently store and retrieve keys in a dataset of strings. There are various applications of this data structure, such as autocomplete and spellchecker.

Implement the Trie class:

  * `Trie()` Initializes the trie object.
  * `void insert(String word)` Inserts the string `word` into the trie.
  * `boolean search(String word)` Returns `true` if the string `word` is in the trie (i.e., was inserted before), and `false` otherwise.
  * `boolean startsWith(String prefix)` Returns `true` if there is a previously inserted string `word` that has the prefix `prefix`, and `false` otherwise.



**Example 1:**
    
    
    **Input**
    ["Trie", "insert", "search", "search", "startsWith", "insert", "search"]
    [[], ["apple"], ["apple"], ["app"], ["app"], ["app"], ["app"]]
    **Output**
    [null, null, true, false, true, null, true]
    
    **Explanation**
    Trie trie = new Trie();
    trie.insert("apple");
    trie.search("apple");   // return True
    trie.search("app");     // return False
    trie.startsWith("app"); // return True
    trie.insert("app");
    trie.search("app");     // return True
    

**Constraints:**

  * `1 <= word.length, prefix.length <= 2000`
  * `word` and `prefix` consist only of lowercase English letters.
  * At most `3 * 10^4` calls **in total** will be made to `insert`, `search`, and `startsWith`.

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ 🔥 11 ms Runtime Beats 97.41% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0208_ImplementTriePrefixTree_Approach1.java`](./Solution0208_ImplementTriePrefixTree_Approach1.java)

#### 📝 Explanation

1. **Compact Node Representation**:
   - Instead of using a full character map for children (like `unordered_map` or `HashMap`), use a **fixed array of size 26** to represent each possible child node. This drastically reduces memory overhead compared to hash-based approaches while still maintaining constant-time access.

2. **Avoid Redundant Data**:
   - Instead of storing entire words or additional metadata, only store what is essential for the Trie operations: a boolean `isEnd` to signify the end of a word and the necessary child pointers.

3. **Iterative Search and Insertion**:
   - Keep operations iterative instead of recursive to reduce stack memory usage during function calls.

---

**Code Idea**

- Use a **fixed-size array** (26 slots) for child nodes instead of a hash map.
- Avoid storing any unnecessary data like word lists.
- Ensure all operations (`insert`, `search`, and `startsWith`) remain efficient by processing each character in constant time O(1) per character.

---

**Time and Space Complexity**

- **Time Complexity**:
  - **Insert**:  O(m)  —  m  is the length of the word.
  - **Search**:O(m)  —  m  is the length of the word.
  - **Prefix Search (startsWith)**:  O(m)  —  m  is the length of the prefix.

- **Space Complexity**:
  -  O(n.m) , where  n  is the number of words and  m  is the average length of the words.

---

**Code Implementations**

---

**C++ Implementation**

---

**Java Implementation**

---

**Python 3 Implementation**

---

**Explanation of Logic**

1. **Insert Operation**:
   - Traverse the Trie, creating a new node when necessary (i.e., when a character doesn’t have an associated child node).
   - After inserting all characters of the word, mark the final node with `isEnd = True`.

2. **Search Operation**:
   - Traverse through each character of the word.
   - If any character doesn’t exist in the Trie, return `False`.
   - Return `True` only if the traversal completes and the final node is marked as an end node (`isEnd = True`).

3. **Prefix Search (startsWith)**:
   - Traverse through each character of the prefix.
   - Return `False` if any character is missing.
   - Return `True` if all characters are successfully traversed.

---

**Advantages of This Approach**

1. **Minimal Memory Usage**:
   - Fixed-size arrays for children drastically reduce the overhead compared to hash maps.
2. **Fast Lookups**:
   - Each character lookup takes constant time  O(1) , making insert and search operations efficient.

_Explanation source: [original post](https://leetcode.com/problems/implement-trie-prefix-tree/solutions/6102615/)_

```java
import java.util.*;

public class Solution0208_ImplementTriePrefixTree_Approach1 {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];  // Fixed array for a-z
        boolean isEnd = false;
    }
    
    class Trie {
        private TrieNode root;
    
        public Trie() {
            root = new TrieNode();
        }
    
        public void insert(String word) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                int index = c - 'a';
                if (node.children[index] == null) {
                    node.children[index] = new TrieNode();
                }
                node = node.children[index];
            }
            node.isEnd = true;
        }
    
        public boolean search(String word) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                int index = c - 'a';
                if (node.children[index] == null) {
                    return false;
                }
                node = node.children[index];
            }
            return node.isEnd;
        }
    
        public boolean startsWith(String prefix) {
            TrieNode node = root;
            for (char c : prefix.toCharArray()) {
                int index = c - 'a';
                if (node.children[index] == null) {
                    return false;
                }
                node = node.children[index];
            }
            return true;
        }
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0208_ImplementTriePrefixTree_Approach2.java`](./Solution0208_ImplementTriePrefixTree_Approach2.java)

```java
import java.util.*;

public class Solution0208_ImplementTriePrefixTree_Approach2 {
    class Trie {
    
        Node root;
    
        public Trie() {
            root = new Node('\0'); //dummy node
        }
    
        public void insert(String word) {
            Node curr = root;
            for (char x : word.toCharArray()) {
                if (curr.children[x - 'a'] == null) {
                    curr.children[x - 'a'] = new Node(x);
                }
                curr = curr.children[x - 'a'];
            }
            curr.isWord = true;
        }
    
        public boolean search(String word) {
            Node res = getLast(word);
            return (res != null && res.isWord);
        }
    
        //helper method
        public Node getLast(String word) {
            Node curr = root;
            for (char x : word.toCharArray()) {
                if (curr.children[x - 'a'] == null) {
                    return null;
                }
    
                curr = curr.children[x - 'a'];
            }
            return curr;
        }
    
        public boolean startsWith(String prefix) {
            Node res = getLast(prefix);
            if (res == null) return false;
            return true;
        }
    
        class Node {
    
            private char value;
            private boolean isWord;
            private Node[] children;
    
            public Node(char val) {
                this.value = val;
                this.isWord = false;
                this.children = new Node[26];
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0208_ImplementTriePrefixTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0208_implement_trie_prefix_tree/java/Solution0208_ImplementTriePrefixTree_Approach1Test.java)
- [`Solution0208_ImplementTriePrefixTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0208_implement_trie_prefix_tree/java/Solution0208_ImplementTriePrefixTree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
