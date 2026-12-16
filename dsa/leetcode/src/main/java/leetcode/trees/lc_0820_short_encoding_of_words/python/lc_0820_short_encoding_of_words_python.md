[← Back to Trees & Tries](../../README.md)

# 🧩 #820 — Short Encoding of Words (Python)

## 📖 Problem Statement

A **valid encoding** of an array of `words` is any reference string `s` and array of indices `indices` such that:

  * `words.length == indices.length`
  * The reference string `s` ends with the `'#'` character.
  * For each index `indices[i]`, the **substring** of `s` starting from `indices[i]` and up to (but not including) the next `'#'` character is equal to `words[i]`.



Given an array of `words`, return _the**length of the shortest reference string** _`s` _possible of any**valid encoding** of _`words` _._

**Example 1:**
    
    
    **Input:** words = ["time", "me", "bell"]
    **Output:** 10
    **Explanation:** A valid encoding would be s = "time#bell#" and indices = [0, 2, 5].
    words[0] = "time", the substring of s starting from indices[0] = 0 to the next '#' is underlined in "_time_ #bell#"
    words[1] = "me", the substring of s starting from indices[1] = 2 to the next '#' is underlined in "ti _me_ #bell#"
    words[2] = "bell", the substring of s starting from indices[2] = 5 to the next '#' is underlined in "time#_bell_ #"
    

**Example 2:**
    
    
    **Input:** words = ["t"]
    **Output:** 2
    **Explanation:** A valid encoding would be s = "t#" and indices = [0].
    

**Constraints:**

  * `1 <= words.length <= 2000`
  * `1 <= words[i].length <= 7`
  * `words[i]` consists of only lowercase letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0820_ShortEncodingOfWords_Approach1_test.py`](../../../../../../test/python/trees/lc_0820_short_encoding_of_words/Solution0820_ShortEncodingOfWords_Approach1_test.py) · [`Solution0820_ShortEncodingOfWords_Approach2_test.py`](../../../../../../test/python/trees/lc_0820_short_encoding_of_words/Solution0820_ShortEncodingOfWords_Approach2_test.py) · [`Solution0820_ShortEncodingOfWords_Approach3_test.py`](../../../../../../test/python/trees/lc_0820_short_encoding_of_words/Solution0820_ShortEncodingOfWords_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0820_ShortEncodingOfWords_Approach1.py`](./Solution0820_ShortEncodingOfWords_Approach1.py)

```python
class Solution0820_ShortEncodingOfWords_Approach1(object):
    def minimumLengthEncoding(self, words):
        good = set(words)
        for word in words:
            for k in range(1, len(word)):
                good.discard(word[k:])

        return sum(len(word) + 1 for word in good)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0820_ShortEncodingOfWords_Approach2.py`](./Solution0820_ShortEncodingOfWords_Approach2.py)

```python
class Solution0820_ShortEncodingOfWords_Approach2(object):
    def minimumLengthEncoding(self, words):
        words = list(set(words)) #remove duplicates
        #Trie is a nested dictionary with nodes created
        # when fetched entries are missing
        Trie = lambda: collections.defaultdict(Trie)
        trie = Trie()

        #reduce(..., S, trie) is trie[S[0]][S[1]][S[2]][...][S[S.length - 1]]
        nodes = [reduce(dict.__getitem__, word[::-1], trie)
                 for word in words]

        #Add word to the answer if it's node has no neighbors
        return sum(len(word) + 1
                   for i, word in enumerate(words)
                   if len(nodes[i]) == 0)
```

### 🐍 Python 3: [Python] Concise Brute Force & Trie Solutions with Explanation — [`Solution0820_ShortEncodingOfWords_Approach3.py`](./Solution0820_ShortEncodingOfWords_Approach3.py)

#### 📝 Explanation

**Introduction**

Given a list of words, find the length of the shortest string which contains all the words in the list appended with a hash "#" symbol.

Running through some test cases, we quickly see that the only way for the resultant string to be shorter than the sum of all lengths of the words in the list is if **there are words in the list that are suffixes of other words in the list**. For example:

As such, we require a solution that can **identify and group the words based on their suffixes**.

**Approaches**

**Brute Force Approach**

The simplest way to find out if a word `w1` is a suffix of another word `w2` is to check if `w2.endswith(w1)`. We can sort the list by word length in decreasing order, so that all words that are suffixes are guaranteed to be found.

**TC: $O(n^2k)$**, where $n$ is the number of words in the list and $k$ is the (maximum) length of the words; we check all words against one another in the worst case.
**SC: $O(n)$**; for the resultant list of words.

**Optimised Brute Force Approach**

Instead of constantly having to compare two strings (which is slow), we can instead **loop through all possible suffixes of each word and count the number of occurrences of each suffix**. If a particular suffix only occurs once, that indicates that the 'suffix' is actually a word to be added into the resultant string.

**TC: $O(nk)$**; each character of each word is visited once.
**SC: $O(nk)$**; each string has $k$ substrings as keys in the dictionary.

**Trie Approach**

A trie is a specialised data structure that is useful for storing and searching for strings. [This article](https://towardsdatascience.com/implementing-a-trie-data-structure-in-python-in-less-than-100-lines-of-code-a877ea23c1a1) might help get you started if you're unfamiliar with the data structure.

Essentially, we can find similar suffixes by **reversing each word and adding it to our trie**. Then, we can perform DFS on the tree-like structure to obtain all maximum-length chains; i.e., words that are not suffixes.

A less verbose but more concise implementation:

A similar solution I found in the official solution post which uses a slightly different approach:

> If the concise implementations are not sufficiently readable, please use the original implementation instead - it's the implementation that I first used when solving this problem! I just wanted to show that it is possible to write concise code for trie implementations even when it's not traditionally the way to write the code.

**TC: $O(nk)$**; the worst-case scenario is if none of the words match with one another, in which case we have $n$ chains of length $k$.
**SC: $O(nk)$**; similar reasoning as above.

---

_Explanation source: [original post](https://leetcode.com/problems/short-encoding-of-words/solutions/2172401/)_

```python
class Solution0820_ShortEncodingOfWords_Approach3:
    def minimumLengthEncoding(self, words: List[str]) -> int:
        words.sort(key=len, reverse=True)
        res = [suffix for suffix in words if not any(word.endswith(suffix) for word in res)]
        return sum(len(word) + 1 for word in res)  # append hash '#' symbol to each word that is not a suffix
```
