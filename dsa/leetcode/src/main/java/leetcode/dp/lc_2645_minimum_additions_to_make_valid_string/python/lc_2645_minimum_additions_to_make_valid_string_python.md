[← Back to Dynamic Programming](../../README.md)

# 🧩 #2645 — Minimum Additions to Make Valid String (Python)

## 📖 Problem Statement

Given a string `word` to which you can insert letters "a", "b" or "c" anywhere and any number of times, return _the minimum number of letters that must be inserted so that`word` becomes **valid**._

A string is called **valid** if it can be formed by concatenating the string "abc" several times.

**Example 1:**
    
    
    **Input:** word = "b"
    **Output:** 2
    **Explanation:** Insert the letter "a" right before "b", and the letter "c" right next to "b" to obtain the valid string "**a** b**c** ".
    

**Example 2:**
    
    
    **Input:** word = "aaa"
    **Output:** 6
    **Explanation:** Insert letters "b" and "c" next to each "a" to obtain the valid string "a**bc** a**bc** a**bc** ".
    

**Example 3:**
    
    
    **Input:** word = "abc"
    **Output:** 0
    **Explanation:** word is already valid. No modifications are needed. 
    

**Constraints:**

  * `1 <= word.length <= 50`
  * `word` consists of letters "a", "b" and "c" only.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2645_MinimumAdditionsToMakeValidString_test.py`](../../../../../../test/python/dp/lc_2645_minimum_additions_to_make_valid_string/Solution2645_MinimumAdditionsToMakeValidString_test.py)

### 🐍 Python 1: Greedy Count of "abc" Groups, Beats 100% — [`Solution2645_MinimumAdditionsToMakeValidString.py`](./Solution2645_MinimumAdditionsToMakeValidString.py)

#### 📝 Explanation

**Intuition**

A valid string must be formed by repeating:

Instead of inserting characters, we can observe:
- Letters must follow a strict alphabetic order.
`a → b → c → a → b → c ...
`
- Whenever the order is not followed, a new "abc" group starts.
- Each group contributes three characters.
`insertions = groups × 3 − len(word)
`
**Approach**

1. Initialise groups=1 knowing that atleast one "abc" block is always needed.
2. Traverse the string from left to right.
`if word[i]<=word[i-1]`
the alphabetical order is broken, a new group is started ->`groups+=1`
3. Compute the final insertions
`groups*3-len(word)`

**Complexity**

- Time complexity:
**O(n)**: single pass through the string

- Space complexity:
**O(1)**: only a few variables used

_Explanation source: [original post](https://leetcode.com/problems/minimum-additions-to-make-valid-string/solutions/7564763/)_

```python
class Solution2645_MinimumAdditionsToMakeValidString:
    def addMinimum(self, word: str) -> int:
        groups=1
        for i in range(1,len(word)):
            if word[i]<=word[i-1]:
                groups+=1
        return groups*3-len(word)
```
