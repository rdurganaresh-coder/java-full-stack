[← Back to Trees & Tries](../../README.md)

# 🧩 #745 — Prefix and Suffix Search (Python)

## 📖 Problem Statement

Design a special dictionary that searches the words in it by a prefix and a suffix.

Implement the `WordFilter` class:

  * `WordFilter(string[] words)` Initializes the object with the `words` in the dictionary.
  * `f(string pref, string suff)` Returns _the index of the word in the dictionary,_ which has the prefix `pref` and the suffix `suff`. If there is more than one valid index, return **the largest** of them. If there is no such word in the dictionary, return `-1`.



**Example 1:**
    
    
    **Input**
    ["WordFilter", "f"]
    [[["apple"]], ["a", "e"]]
    **Output**
    [null, 0]
    **Explanation**
    WordFilter wordFilter = new WordFilter(["apple"]);
    wordFilter.f("a", "e"); // return 0, because the word at index 0 has prefix = "a" and suffix = "e".
    

**Constraints:**

  * `1 <= words.length <= 10^4`
  * `1 <= words[i].length <= 7`
  * `1 <= pref.length, suff.length <= 7`
  * `words[i]`, `pref` and `suff` consist of lowercase English letters only.
  * At most `10^4` calls will be made to the function `f`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0745_PrefixAndSuffixSearch_Approach1_test.py`](../../../../../../test/python/trees/lc_0745_prefix_and_suffix_search/Solution0745_PrefixAndSuffixSearch_Approach1_test.py) · [`Solution0745_PrefixAndSuffixSearch_Approach2_test.py`](../../../../../../test/python/trees/lc_0745_prefix_and_suffix_search/Solution0745_PrefixAndSuffixSearch_Approach2_test.py) · [`Solution0745_PrefixAndSuffixSearch_Approach3_test.py`](../../../../../../test/python/trees/lc_0745_prefix_and_suffix_search/Solution0745_PrefixAndSuffixSearch_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0745_PrefixAndSuffixSearch_Approach1.py`](./Solution0745_PrefixAndSuffixSearch_Approach1.py)

```python
Trie = lambda: collections.defaultdict(Trie)
WEIGHT = False

class WordFilter:
    def __init__(self, words: List[str]):
        self.trie = Trie()

        for weight, word in enumerate(words):
            cur = self.trie
            cur[WEIGHT] = weight
            for i, x in enumerate(word):
                #Put all prefixes and suffixes
                tmp = cur
                for letter in word[i:]:
                    tmp = tmp[letter, None]
                    tmp[WEIGHT] = weight

                tmp = cur
                for letter in word[:-i or None][::-1]:
                    tmp = tmp[None, letter]
                    tmp[WEIGHT] = weight

                #Advance letters
                cur = cur[x, word[~i]]
                cur[WEIGHT] = weight

    def f(self, pref: str, suff: str) -> int:
        cur = self.trie
        for a, b in zip_longest(pref, suff[::-1]):
            if (a, b) not in cur:
                return -1
            cur = cur[a, b]
        return cur[WEIGHT]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0745_PrefixAndSuffixSearch_Approach2.py`](./Solution0745_PrefixAndSuffixSearch_Approach2.py)

```python
Trie = lambda: collections.defaultdict(Trie)
WEIGHT = False

class WordFilter:
    def __init__(self, words: List[str]):
        self.trie = Trie()

        for weight, word in enumerate(words):
            word += '#'
            for i in range(len(word)):
                cur = self.trie
                cur[WEIGHT] = weight
                for j in range(i, 2 * len(word) - 1):
                    cur = cur[word[j % len(word)]]
                    cur[WEIGHT] = weight

    def f(self, pref: str, suff: str) -> int:
        cur = self.trie
        for letter in suff + '#' + pref:
            if letter not in cur:
                return -1
            cur = cur[letter]
        return cur[WEIGHT]
```

### 🐍 Python 3: Single hashmap | simple approach | beats 92% | python |  15 lines code — [`Solution0745_PrefixAndSuffixSearch_Approach3.py`](./Solution0745_PrefixAndSuffixSearch_Approach3.py)

#### 📝 Explanation

For each possible word, we ask the question: **What possible queries can lead to this word?**.

For example consider the word: `abd`. Below are the possible (prefix, suffix) queries that can return `abd`

Now, given word.length <= 7. Each word can at maximum generate `7*7=49` such pairs. Can we store all of them in a hashmap? Yes, because the total storage = `49 * number of words = O(n)` Which is acceptable for this problem.

What if there is already a value for (prefix,suffix) in current word. Shall we override it. We need the latest index right?

_Explanation source: [original post](https://leetcode.com/problems/prefix-and-suffix-search/solutions/6946937/)_

```python
class WordFilter:
    def __init__(self, words: List[str]):
        self.map = {}

        for widx, w in enumerate(words):

            for i in range( len(w) ):
                prefix = w[:i+1]

                for j in range( len(w) ):
                    suffix = w[j:]

                    # for all possible prefix suffix queries that might route
                    # to current word. We set it in dictionary overriding previously
                    # inserted values to get the maximum index
                    key = prefix + '|' + suffix
                    self.map[key] = widx

    def f(self, pref: str, suff: str) -> int:
        key = pref + '|' + suff
        return self.map.get(key, -1)
```
