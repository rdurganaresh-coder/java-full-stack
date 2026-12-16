[← Back to Strings](../../README.md)

# 🧩 #2315 — Count Asterisks (Python)

## 📖 Problem Statement

You are given a string `s`, where every **two** consecutive vertical bars `'|'` are grouped into a **pair**. In other words, the 1^st and 2^nd `'|'` make a pair, the 3^rd and 4^th `'|'` make a pair, and so forth.

Return _the number of_`'*'`_in_`s` _,**excluding** the _`'*'`_between each pair of_`'|'`.

**Note** that each `'|'` will belong to **exactly** one pair.

**Example 1:**
    
    
    **Input:** s = "l|*e*et|c**o|*de|"
    **Output:** 2
    **Explanation:** The considered characters are underlined: "_l_ |*e*et|_c**o_ |*de|".
    The characters between the first and second '|' are excluded from the answer.
    Also, the characters between the third and fourth '|' are excluded from the answer.
    There are 2 asterisks considered. Therefore, we return 2.

**Example 2:**
    
    
    **Input:** s = "iamprogrammer"
    **Output:** 0
    **Explanation:** In this example, there are no asterisks in s. Therefore, we return 0.
    

**Example 3:**
    
    
    **Input:** s = "yo|uar|e**|b|e***au|tifu|l"
    **Output:** 5
    **Explanation:** The considered characters are underlined: "_yo_ |uar|_e**_ |b|_e***au_ |tifu|_l_ ". There are 5 asterisks considered. Therefore, we return 5.

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` consists of lowercase English letters, vertical bars `'|'`, and asterisks `'*'`.
  * `s` contains an **even** number of vertical bars `'|'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2315_CountAsterisks_test.py`](../../../../../../test/python/strings/lc_2315_count_asterisks/Solution2315_CountAsterisks_test.py)

### 🐍 Python 1: Easy approach || Pipe Line solutions with Python ||  — [`Solution2315_CountAsterisks.py`](./Solution2315_CountAsterisks.py)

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

_Explanation source: [original post](https://leetcode.com/problems/count-asterisks/solutions/7494805/)_

```python
class Solution2315_CountAsterisks:
    def countAsterisks(self, s: str) -> int:
        count=0
        pip_count=0

        for i in range(len(s)):
            if s[i] =='*' and pip_count%2==0:
                count+=1
            if s[i] =='|':
                pip_count+=1
        return count
```
