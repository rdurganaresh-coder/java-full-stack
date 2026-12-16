[← Back to Strings](../../README.md)

# 🧩 #890 — Find and Replace Pattern (Python)

## 📖 Problem Statement

Given a list of strings `words` and a string `pattern`, return _a list of_ `words[i]` _that match_ `pattern`. You may return the answer in **any order**.

A word matches the pattern if there exists a permutation of letters `p` so that after replacing every letter `x` in the pattern with `p(x)`, we get the desired word.

Recall that a permutation of letters is a bijection from letters to letters: every letter maps to another letter, and no two letters map to the same letter.

**Example 1:**
    
    
    **Input:** words = ["abc","deq","mee","aqq","dkd","ccc"], pattern = "abb"
    **Output:** ["mee","aqq"]
    **Explanation:** "mee" matches the pattern because there is a permutation {a -> m, b -> e, ...}. 
    "ccc" does not match the pattern because {a -> c, b -> c, ...} is not a permutation, since a and b map to the same letter.
    

**Example 2:**
    
    
    **Input:** words = ["a","b","c"], pattern = "a"
    **Output:** ["a","b","c"]
    

**Constraints:**

  * `1 <= pattern.length <= 20`
  * `1 <= words.length <= 50`
  * `words[i].length == pattern.length`
  * `pattern` and `words[i]` are lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0890_FindAndReplacePattern_test.py`](../../../../../../test/python/strings/lc_0890_find_and_replace_pattern/Solution0890_FindAndReplacePattern_test.py)

### 🐍 Python 1: 🌟 Simplest Solution For Beginners 💯🔥 — [`Solution0890_FindAndReplacePattern.py`](./Solution0890_FindAndReplacePattern.py)

#### 📝 Explanation

**Approach**

First, I used list comprehension to store the index of each element in pattern to check against the elements in words.

Then, I used a for loop to pick one word in words, and inside that loop, another for loop to get the indexes of the element and store them in count.

Finally, I checked if count is equal to counts, and if it is, I appended the word to res, res means result.

Easy Peasy

_Explanation source: [original post](https://leetcode.com/problems/find-and-replace-pattern/solutions/6390254/)_

```python
class Solution0890_FindAndReplacePattern:
    def findAndReplacePattern(self, words: List[str], pattern: str) -> List[str]:

        counts = [pattern.index(i) for i in pattern]
        res = []
        for i in words:
            count = []
            for j in i:
                count.append(i.index(j))
            if count == counts:
                res.append(i)
        return res
```
