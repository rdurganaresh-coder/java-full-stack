[← Back to Strings](../../README.md)

# 🧩 #2185 — Counting Words With a Given Prefix (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution2185_CountingWordsWithAGivenPrefix_Approach1_test.py`](../../../../../../test/python/strings/lc_2185_counting_words_with_a_given_prefix/Solution2185_CountingWordsWithAGivenPrefix_Approach1_test.py) · [`Solution2185_CountingWordsWithAGivenPrefix_Approach2_test.py`](../../../../../../test/python/strings/lc_2185_counting_words_with_a_given_prefix/Solution2185_CountingWordsWithAGivenPrefix_Approach2_test.py) · [`Solution2185_CountingWordsWithAGivenPrefix_Approach3_test.py`](../../../../../../test/python/strings/lc_2185_counting_words_with_a_given_prefix/Solution2185_CountingWordsWithAGivenPrefix_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2185_CountingWordsWithAGivenPrefix_Approach1.py`](./Solution2185_CountingWordsWithAGivenPrefix_Approach1.py)

```python
class Solution2185_CountingWordsWithAGivenPrefix_Approach1:
    def prefixCount(self, words: List[str], pref: str) -> int:
        count = 0
        for word in words:
            count += self._has_prefix(word, pref)
        return count

    # Returns 1 if str has pref as prefix, 0 otherwise
    def _has_prefix(self, str: str, pref: str) -> int:
        itr = 0
        # Compare characters until we reach the end of either string
        while itr < len(str) and itr < len(pref):
            if str[itr] != pref[itr]:
                return 0  # Mismatch found
            itr += 1

        # Check if we've matched the entire prefix
        if itr != len(pref):
            return 0  # str is shorter than pref
        return 1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2185_CountingWordsWithAGivenPrefix_Approach2.py`](./Solution2185_CountingWordsWithAGivenPrefix_Approach2.py)

```python
class Solution2185_CountingWordsWithAGivenPrefix_Approach2:
    def prefixCount(self, words: List[str], pref: str) -> int:
        return sum(word.startswith(pref) for word in words)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2185_CountingWordsWithAGivenPrefix_Approach3.py`](./Solution2185_CountingWordsWithAGivenPrefix_Approach3.py)

```python
class Solution2185_CountingWordsWithAGivenPrefix_Approach3:
    def prefixCount(self, words: List[str], pref: str) -> int:
        trie = self._Trie()

        # Add all words to trie
        for word in words:
            trie._add_word(word)
        return trie._count_prefix(pref)

    class _Trie:
        # Node class represents each character in Trie
        class _Node:
            def __init__(self):
                # Links to child nodes
                self.links = [None] * 26
                # Number of strings having prefix till this node
                self.count = 0

        def __init__(self):
            self.root = self._Node()

        # Add word to trie and update prefix counts
        def _add_word(self, word: str) -> None:
            curr = self.root
            for c in word:
                idx = ord(c) - ord("a")
                if curr.links[idx] is None:
                    curr.links[idx] = self._Node()
                curr = curr.links[idx]
                curr.count += 1  # Increment count for this prefix

        # Return count of strings having pref as prefix
        def _count_prefix(self, pref: str) -> int:
            curr = self.root
            for c in pref:
                idx = ord(c) - ord("a")
                if curr.links[idx] is None:
                    return 0  # Prefix not found
                curr = curr.links[idx]
            return curr.count  # Return count at last node
```
