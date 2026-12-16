[← Back to Trees & Tries](../../README.md)

# 🧩 #1178 — Number of Valid Words for Each Puzzle (Python)

## 📖 Problem Statement

With respect to a given `puzzle` string, a `word` is _valid_ if both the following conditions are satisfied: 

  * `word` contains the first letter of `puzzle`.
  * For each letter in `word`, that letter is in `puzzle`. 
    * For example, if the puzzle is `"abcdefg"`, then valid words are `"faced"`, `"cabbage"`, and `"baggage"`, while
    * invalid words are `"beefed"` (does not include `'a'`) and `"based"` (includes `'s'` which is not in the puzzle).

Return _an array_`answer` _, where_`answer[i]`_is the number of words in the given word list_`words` _that is valid with respect to the puzzle_`puzzles[i]`. 

**Example 1:**
    
    
    **Input:** words = ["aaaa","asas","able","ability","actt","actor","access"], puzzles = ["aboveyz","abrodyz","abslute","absoryz","actresz","gaswxyz"]
    **Output:** [1,1,3,2,4,0]
    **Explanation:** 
    1 valid word for "aboveyz" : "aaaa" 
    1 valid word for "abrodyz" : "aaaa"
    3 valid words for "abslute" : "aaaa", "asas", "able"
    2 valid words for "absoryz" : "aaaa", "asas"
    4 valid words for "actresz" : "aaaa", "asas", "actt", "access"
    There are no valid words for "gaswxyz" cause none of the words in the list contains letter 'g'.
    

**Example 2:**
    
    
    **Input:** words = ["apple","pleas","please"], puzzles = ["aelwxyz","aelpxyz","aelpsxy","saelpxy","xaelpsy"]
    **Output:** [0,1,3,2,0]
    

**Constraints:**

  * `1 <= words.length <= 10^5`
  * `4 <= words[i].length <= 50`
  * `1 <= puzzles.length <= 10^4`
  * `puzzles[i].length == 7`
  * `words[i]` and `puzzles[i]` consist of lowercase English letters.
  * Each `puzzles[i] `does not contain repeated characters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1178_NumberOfValidWordsForEachPuzzle_test.py`](../../../../../../test/python/trees/lc_1178_number_of_valid_words_for_each_puzzle/Solution1178_NumberOfValidWordsForEachPuzzle_test.py)

### 🐍 Python 1: Number of Valid Words for Each Puzzle — Bitmasking & Subset Enumeration Optimization. — [`Solution1178_NumberOfValidWordsForEachPuzzle.py`](./Solution1178_NumberOfValidWordsForEachPuzzle.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-valid-words-for-each-puzzle/solutions/7821334/)_

```python
class Solution1178_NumberOfValidWordsForEachPuzzle:
    def findNumOfValidWords(self, words: List[str], puzzles: List[str]) -> List[int]:
        words = [sorted(set(w)) for w in words]
        puzzles = [(p[0], set(p)) for p in puzzles]
        trees = [Trie() for _ in range(26)]
        for w in words:
            for char in w:
                trees[ord(char) - 97].insert(w)
        return [trees[ord(f) - 97].puzzle_match(p) for f,p in puzzles]

class Node(object):
    def __init__(self, val):
        self.val = val
        self.children = {}
        self.tail = 0

class Trie(object):
    def __init__(self):
        self.root = Node(None)

    def insert(self, word):
        curr = self.root
        for char in word:
            if char not in curr.children:
                curr.children[char] = Node(char)
            curr = curr.children[char]
        curr.tail += 1

    def puzzle_match(self, puzzle):
        def helper(node):
            nonlocal res
            res += node.tail
            for child in node.children:
                if child in puzzle:
                    helper(node.children[child])
        res = 0
        helper(self.root)
        return res
```
