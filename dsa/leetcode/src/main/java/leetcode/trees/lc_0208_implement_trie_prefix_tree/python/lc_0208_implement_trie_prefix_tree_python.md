[← Back to Trees & Tries](../../README.md)

# 🧩 #208 — Implement Trie (Prefix Tree) (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0208_ImplementTriePrefixTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0208_implement_trie_prefix_tree/Solution0208_ImplementTriePrefixTree_Approach1_test.py) · [`Solution0208_ImplementTriePrefixTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0208_implement_trie_prefix_tree/Solution0208_ImplementTriePrefixTree_Approach2_test.py)

### 🐍 Python 1: ✅ 🔥 11 ms Runtime Beats 97.41% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0208_ImplementTriePrefixTree_Approach1.py`](./Solution0208_ImplementTriePrefixTree_Approach1.py)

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

```python
class TrieNode:
    def __init__(self):
        self.children = [None] * 26  # Fixed size array for 'a' to 'z'
        self.isEnd = False

class Trie:
    def __init__(self):
        self.root = TrieNode()

    def insert(self, word: str) -> None:
        node = self.root
        for char in word:
            index = ord(char) - ord('a')
            if not node.children[index]:
                node.children[index] = TrieNode()
            node = node.children[index]
        node.isEnd = True

    def search(self, word: str) -> bool:
        node = self.root
        for char in word:
            index = ord(char) - ord('a')
            if not node.children[index]:
                return False
            node = node.children[index]
        return node.isEnd

    def startsWith(self, prefix: str) -> bool:
        node = self.root
        for char in prefix:
            index = ord(char) - ord('a')
            if not node.children[index]:
                return False
            node = node.children[index]
        return True
```

### 🐍 Python 2: NeetCode Python — [`Solution0208_ImplementTriePrefixTree_Approach2.py`](./Solution0208_ImplementTriePrefixTree_Approach2.py)

```python
class TrieNode:
    def __init__(self):
        self.children = [None] * 26
        self.end = False


class Trie:
    def __init__(self):
        """
        Initialize your data structure here.
        """
        self.root = TrieNode()

    def insert(self, word: str) -> None:
        """
        Inserts a word into the trie.
        """
        curr = self.root
        for c in word:
            i = ord(c) - ord("a")
            if curr.children[i] is None:
                curr.children[i] = TrieNode()
            curr = curr.children[i]
        curr.end = True

    def search(self, word: str) -> bool:
        """
        Returns if the word is in the trie.
        """
        curr = self.root
        for c in word:
            i = ord(c) - ord("a")
            if curr.children[i] is None:
                return False
            curr = curr.children[i]
        return curr.end

    def startsWith(self, prefix: str) -> bool:
        """
        Returns if there is any word in the trie that starts with the given prefix.
        """
        curr = self.root
        for c in prefix:
            i = ord(c) - ord("a")
            if curr.children[i] is None:
                return False
            curr = curr.children[i]
        return True
```
