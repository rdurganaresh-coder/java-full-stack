[← Back to Stacks & Queues](../../README.md)

# 🧩 #1003 — Check If Word Is Valid After Substitutions (Python)

## 📖 Problem Statement

Given a string `s`, determine if it is **valid**.

A string `s` is **valid** if, starting with an empty string `t = ""`, you can **transform**`t`**into**`s` after performing the following operation **any number of times** :

  * Insert string `"abc"` into any position in `t`. More formally, `t` becomes `t_left + "abc" + t_right`, where `t == t_left + t_right`. Note that `t_left` and `t_right` may be **empty**.



Return `true` _if_`s` _is a**valid** string, otherwise, return_ `false`.

**Example 1:**
    
    
    **Input:** s = "aabcbc"
    **Output:** true
    **Explanation:**
    "" -> "_abc_ " -> "a _abc_ bc"
    Thus, "aabcbc" is valid.

**Example 2:**
    
    
    **Input:** s = "abcabcababcc"
    **Output:** true
    **Explanation:**
    "" -> "_abc_ " -> "abc _abc_ " -> "abcabc _abc_ " -> "abcabcab _abc_ c"
    Thus, "abcabcababcc" is valid.
    

**Example 3:**
    
    
    **Input:** s = "abccba"
    **Output:** false
    **Explanation:** It is impossible to get "abccba" using the operation.
    

**Constraints:**

  * `1 <= s.length <= 2 * 10^4`
  * `s` consists of letters `'a'`, `'b'`, and `'c'`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1003_CheckIfWordIsValidAfterSubstitutions_test.py`](../../../../../../test/python/stacks_queues/lc_1003_check_if_word_is_valid_after_substitutions/Solution1003_CheckIfWordIsValidAfterSubstitutions_test.py)

### 🐍 Python 1: python3 — [`Solution1003_CheckIfWordIsValidAfterSubstitutions.py`](./Solution1003_CheckIfWordIsValidAfterSubstitutions.py)

```python
class Solution1003_CheckIfWordIsValidAfterSubstitutions:
    def isValid(self, s: str) -> bool:
        if s == "abc" :
            return True
        if s[0] != "a" or s[-1] != "c" :
            return False
        l = list(s)
        for j in range(len(l)) :
            for i in range(0,len(l)-2) :
                if l == ["a","b","c"] :
                    return True
                if i + 2 <= len(l) - 1 :
                    if l[i] + l[i+1] + l[i+2] == "abc" :
                        for x in range(3) :
                            l.pop(i)
        if len(l) == 0 :
            return True
        return False
```
