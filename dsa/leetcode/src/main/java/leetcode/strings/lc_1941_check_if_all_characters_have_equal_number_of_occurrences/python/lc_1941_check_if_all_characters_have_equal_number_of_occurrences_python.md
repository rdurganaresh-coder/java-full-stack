[← Back to Strings](../../README.md)

# 🧩 #1941 — Check if All Characters Have Equal Number of Occurrences (Python)

## 📖 Problem Statement

Given a string `s`, return `true` _if_`s` _is a**good** string, or _`false` _otherwise_.

A string `s` is **good** if **all** the characters that appear in `s` have the **same** number of occurrences (i.e., the same frequency).

**Example 1:**
    
    
    **Input:** s = "abacbc"
    **Output:** true
    **Explanation:** The characters that appear in s are 'a', 'b', and 'c'. All characters occur 2 times in s.
    

**Example 2:**
    
    
    **Input:** s = "aaabb"
    **Output:** false
    **Explanation:** The characters that appear in s are 'a' and 'b'.
    'a' occurs 3 times while 'b' occurs 2 times, which is not the same number of times.
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_test.py`](../../../../../../test/python/strings/lc_1941_check_if_all_characters_have_equal_number_of_occurrences/Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_test.py)

### 🐍 Python 1: Intuitive Python Solution TC (On) — [`Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences.py`](./Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences.py)

#### 📝 Explanation

**Intuition**

Create a hashmap to map occurences of all characters. If all values are same, i.e. all characters will have same occurence frequency, then there will be only 1 value in the set. Return True if that's the case else False.

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/check-if-all-characters-have-equal-number-of-occurrences/solutions/6172283/)_

```python
class Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences:
    def areOccurrencesEqual(self, s: str) -> bool:
        d = {}
        for i in s: 
            if i in d:
                d[i] += 1
            else:
                d[i] = 1
        all_vals = d.values()
        return len(set(all_vals)) == 1
```
