[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2351 — First Letter to Appear Twice (Python)

## 📖 Problem Statement

Given a string `s` consisting of lowercase English letters, return _the first letter to appear**twice**_.

**Note** :

  * A letter `a` appears twice before another letter `b` if the **second** occurrence of `a` is before the **second** occurrence of `b`.
  * `s` will contain at least one letter that appears twice.



**Example 1:**
    
    
    **Input:** s = "abccbaacz"
    **Output:** "c"
    **Explanation:**
    The letter 'a' appears on the indexes 0, 5 and 6.
    The letter 'b' appears on the indexes 1 and 4.
    The letter 'c' appears on the indexes 2, 3 and 7.
    The letter 'z' appears on the index 8.
    The letter 'c' is the first letter to appear twice, because out of all the letters the index of its second occurrence is the smallest.
    

**Example 2:**
    
    
    **Input:** s = "abcdd"
    **Output:** "d"
    **Explanation:**
    The only letter that appears twice is 'd' so we return 'd'.
    

**Constraints:**

  * `2 <= s.length <= 100`
  * `s` consists of lowercase English letters.
  * `s` has at least one repeated letter.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2351_FirstLetterToAppearTwice_test.py`](../../../../../../test/python/math_bits/lc_2351_first_letter_to_appear_twice/Solution2351_FirstLetterToAppearTwice_test.py)

### 🐍 Python 1: Very Simple 100ms Solution !!!! — [`Solution2351_FirstLetterToAppearTwice.py`](./Solution2351_FirstLetterToAppearTwice.py)

#### 📝 Explanation

**Approach**

We add the charecters which appeared for the first time in set if we meet the charecter which is already in set that means it appeared second time and we immediately return it without continuing to loop.

**Complexity**

- Time complexity:
We only loop once through the string → O(n)
Set lookup (in sett) and adding are constant time → O(1)
Total: O(n)
- Space complexity:
We store at most all characters of the string in the set → O(n)

**Please Upvote** :(**

_Explanation source: [original post](https://leetcode.com/problems/first-letter-to-appear-twice/solutions/7147694/)_

```python
class Solution2351_FirstLetterToAppearTwice:
    def repeatedCharacter(self, s: str) -> str:
        sett = set()
        for i in s:
            if i not in sett:
                sett.add(i)
            else:
                return i
```
