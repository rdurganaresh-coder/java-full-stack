[← Back to Strings](../../README.md)

# 🧩 #2309 — Greatest English Letter in Upper and Lower Case (Python)

## 📖 Problem Statement

Given a string of English letters `s`, return _the**greatest** English letter which occurs as **both** a lowercase and uppercase letter in_ `s`. The returned letter should be in **uppercase**. If no such letter exists, return _an empty string_.

An English letter `b` is **greater** than another letter `a` if `b` appears **after** `a` in the English alphabet.

**Example 1:**
    
    
    **Input:** s = "l** _Ee_** TcOd _**E**_ "
    **Output:** "E"
    **Explanation:**
    The letter 'E' is the only letter to appear in both lower and upper case.
    

**Example 2:**
    
    
    **Input:** s = "a** _rR_** AzFif"
    **Output:** "R"
    **Explanation:**
    The letter 'R' is the greatest letter to appear in both lower and upper case.
    Note that 'A' and 'F' also appear in both lower and upper case, but 'R' is greater than 'F' or 'A'.
    

**Example 3:**
    
    
    **Input:** s = "AbCdEfGhIjK"
    **Output:** ""
    **Explanation:**
    There is no letter that appears in both lower and upper case.
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` consists of lowercase and uppercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2309_GreatestEnglishLetterInUpperAndLowerCase_test.py`](../../../../../../test/python/strings/lc_2309_greatest_english_letter_in_upper_and_lower_case/Solution2309_GreatestEnglishLetterInUpperAndLowerCase_test.py)

### 🐍 Python 1: 2309. Greatest English Letter in Upper and Lower Case — [`Solution2309_GreatestEnglishLetterInUpperAndLowerCase.py`](./Solution2309_GreatestEnglishLetterInUpperAndLowerCase.py)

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

_Explanation source: [original post](https://leetcode.com/problems/greatest-english-letter-in-upper-and-lower-case/solutions/6235131/)_

```python
class Solution2309_GreatestEnglishLetterInUpperAndLowerCase:
    def greatestLetter(self, s: str) -> str:
        for c in range(25, -1, -1):  # Iterate from 'Z' to 'A'
            upper = chr(c + 65)  # Uppercase letter
            lower = chr(c + 97)  # Lowercase letter
            if upper in s and lower in s:
                return upper
        return ""
```
