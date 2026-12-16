[← Back to Stacks & Queues](../../README.md)

# 🧩 #2390 — Removing Stars From a String (Python)

## 📖 Problem Statement

You are given a string `s`, which contains stars `*`.

In one operation, you can:

  * Choose a star in `s`.
  * Remove the closest **non-star** character to its **left** , as well as remove the star itself.



Return _the string after**all** stars have been removed_.

**Note:**

  * The input will be generated such that the operation is always possible.
  * It can be shown that the resulting string will always be unique.



**Example 1:**
    
    
    **Input:** s = "leet**cod*e"
    **Output:** "lecoe"
    **Explanation:** Performing the removals from left to right:
    - The closest character to the 1^st star is 't' in "lee** _t_** **cod*e". s becomes "lee*cod*e".
    - The closest character to the 2^nd star is 'e' in "le** _e_** *cod*e". s becomes "lecod*e".
    - The closest character to the 3^rd star is 'd' in "leco** _d_** *e". s becomes "lecoe".
    There are no more stars, so we return "lecoe".

**Example 2:**
    
    
    **Input:** s = "erase*****"
    **Output:** ""
    **Explanation:** The entire string is removed, so we return an empty string.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters and stars `*`.
  * The operation above can be performed on `s`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2390_RemovingStarsFromAString_test.py`](../../../../../../test/python/stacks_queues/lc_2390_removing_stars_from_a_string/Solution2390_RemovingStarsFromAString_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution2390_RemovingStarsFromAString.py`](./Solution2390_RemovingStarsFromAString.py)

```python
# https://leetcode.com/problems/removing-stars-from-a-string/submissions/1011668695/
class Solution2390_RemovingStarsFromAString(object) :
    def removeStars(self, s) :
        res = []
        for c in s :
            if res and c == '*':
                res.pop()
            else:
                res.append(c)
        return ''.join(res)
```
