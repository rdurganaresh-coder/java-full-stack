[← Back to Trees & Tries](../../README.md)

# 🧩 #720 — Longest Word in Dictionary (Python)

## 📖 Problem Statement

Given an array of strings `words` representing an English Dictionary, return _the longest word in_ `words` _that can be built one character at a time by other words in_ `words`.

If there is more than one possible answer, return the longest word with the smallest lexicographical order. If there is no answer, return the empty string.

Note that the word should be built from left to right with each additional character being added to the end of a previous word. 

**Example 1:**
    
    
    **Input:** words = ["w","wo","wor","worl","world"]
    **Output:** "world"
    **Explanation:** The word "world" can be built one character at a time by "w", "wo", "wor", and "worl".
    

**Example 2:**
    
    
    **Input:** words = ["a","banana","app","appl","ap","apply","apple"]
    **Output:** "apple"
    **Explanation:** Both "apply" and "apple" can be built from other words in the dictionary. However, "apple" is lexicographically smaller than "apply".
    

**Constraints:**

  * `1 <= words.length <= 1000`
  * `1 <= words[i].length <= 30`
  * `words[i]` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0720_LongestWordInDictionary_Approach1_test.py`](../../../../../../test/python/trees/lc_0720_longest_word_in_dictionary/Solution0720_LongestWordInDictionary_Approach1_test.py) · [`Solution0720_LongestWordInDictionary_Approach2_test.py`](../../../../../../test/python/trees/lc_0720_longest_word_in_dictionary/Solution0720_LongestWordInDictionary_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0720_LongestWordInDictionary_Approach1.py`](./Solution0720_LongestWordInDictionary_Approach1.py)

```python
class Solution0720_LongestWordInDictionary_Approach1(object):
    def longestWord(self, words):
        wordset = set(words)
        words.sort(key = lambda c: (-len(c), c))
        for word in words:
            if all(word[:k] in wordset for k in xrange(1, len(word))):
                return word

        return ""
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0720_LongestWordInDictionary_Approach2.py`](./Solution0720_LongestWordInDictionary_Approach2.py)

```python
class Solution0720_LongestWordInDictionary_Approach2(object):
    def longestWord(self, words):
        Trie = lambda: collections.defaultdict(Trie)
        trie = Trie()
        END = True

        for i, word in enumerate(words):
            reduce(dict.__getitem__, word, trie)[END] = i

        stack = trie.values()
        ans = ""
        while stack:
            cur = stack.pop()
            if END in cur:
                word = words[cur[END]]
                if len(word) > len(ans) or len(word) == len(ans) and word < ans:
                    ans = word
                stack.extend([cur[letter] for letter in cur if letter != END])

        return ans
```
