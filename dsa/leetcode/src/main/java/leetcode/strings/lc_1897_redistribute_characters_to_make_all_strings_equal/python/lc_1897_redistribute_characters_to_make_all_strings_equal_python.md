[← Back to Strings](../../README.md)

# 🧩 #1897 — Redistribute Characters to Make All Strings Equal (Python)

## 📖 Problem Statement

You are given an array of strings `words` (**0-indexed**).

In one operation, pick two **distinct** indices `i` and `j`, where `words[i]` is a non-empty string, and move **any** character from `words[i]` to **any** position in `words[j]`.

Return `true` _if you can make**every** string in _`words` _**equal** using **any** number of operations_,_and_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** words = ["abc","aabc","bc"]
    **Output:** true
    **Explanation:** Move the first 'a' in words[1] to the front of words[2],
    to make words[1] = "abc" and words[2] = "abc".
    All the strings are now equal to "abc", so return true.
    

**Example 2:**
    
    
    **Input:** words = ["ab","a"]
    **Output:** false
    **Explanation:** It is impossible to make all the strings equal using the operation.
    

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 100`
  * `words[i]` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach1_test.py`](../../../../../../test/python/strings/lc_1897_redistribute_characters_to_make_all_strings_equal/Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach1_test.py) · [`Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach2_test.py`](../../../../../../test/python/strings/lc_1897_redistribute_characters_to_make_all_strings_equal/Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach2_test.py) · [`Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach3_test.py`](../../../../../../test/python/strings/lc_1897_redistribute_characters_to_make_all_strings_equal/Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach1.py`](./Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach1.py)

```python
class Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach1:
    def makeEqual(self, words: List[str]) -> bool:
        counts = defaultdict(int)
        for word in words:
            for c in word:
                counts[c] += 1

        n = len(words)
        for val in counts.values():
            if val % n != 0:
                return False

        return True
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach2.py`](./Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach2.py)

```python
class Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach2:
    def makeEqual(self, words: List[str]) -> bool:
        return not any([val % len(words) for val in collections.Counter("".join(words)).values()])
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach3.py`](./Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach3.py)

```python
class Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach3:
    def makeEqual(self, words: List[str]) -> bool:
        counts = [0] * 26
        for word in words:
            for c in word:
                counts[ord(c) - ord('a')] += 1

        n = len(words)
        for val in counts:
            if val % n != 0:
                return False

        return True
```
