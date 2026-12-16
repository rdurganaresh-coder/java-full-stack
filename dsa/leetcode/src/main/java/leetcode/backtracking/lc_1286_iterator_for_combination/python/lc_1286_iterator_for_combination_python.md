[← Back to Backtracking](../../README.md)

# 🧩 #1286 — Iterator for Combination (Python)

## 📖 Problem Statement

Design the `CombinationIterator` class:

  * `CombinationIterator(string characters, int combinationLength)` Initializes the object with a string `characters` of **sorted distinct** lowercase English letters and a number `combinationLength` as arguments.
  * `next()` Returns the next combination of length `combinationLength` in **lexicographical order**.
  * `hasNext()` Returns `true` if and only if there exists a next combination.



**Example 1:**
    
    
    **Input**
    ["CombinationIterator", "next", "hasNext", "next", "hasNext", "next", "hasNext"]
    [["abc", 2], [], [], [], [], [], []]
    **Output**
    [null, "ab", true, "ac", true, "bc", false]
    
    **Explanation**
    CombinationIterator itr = new CombinationIterator("abc", 2);
    itr.next();    // return "ab"
    itr.hasNext(); // return True
    itr.next();    // return "ac"
    itr.hasNext(); // return True
    itr.next();    // return "bc"
    itr.hasNext(); // return False
    

**Constraints:**

  * `1 <= combinationLength <= characters.length <= 15`
  * All the characters of `characters` are **unique**.
  * At most `10^4` calls will be made to `next` and `hasNext`.
  * It is guaranteed that all calls of the function `next` are valid.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1286_IteratorForCombination_test.py`](../../../../../../test/python/backtracking/lc_1286_iterator_for_combination/Solution1286_IteratorForCombination_test.py)

### 🐍 Python 1: ✅ One Line Solution — [`Solution1286_IteratorForCombination.py`](./Solution1286_IteratorForCombination.py)

#### 📝 Explanation

**Code #1 - One Line**

Time complexity: $$O(C_n^m*m)$$. Space complexity: $$O(C_n^m*m)$$.

[Ref](https://leetcode.com/problems/iterator-for-combination/solutions/451385/3-lines-python-ruby/)

**Code #2 - Regular Solution**

Time complexity: $$O(C_n^m*m)$$. Space complexity: $$O(n)$$.

_Explanation source: [original post](https://leetcode.com/problems/iterator-for-combination/solutions/6373619/)_

```python
class CombinationIterator:
    def __init__(self, *q):
        self.next,self.hasNext=(b:=[*map(''.join,combinations(*q))][::-1]).pop,lambda:bool(b)
```
