[← Back to Strings](../../README.md)

# 🧩 #1556 — Thousand Separator (Python)

## 📖 Problem Statement

Given an integer `n`, add a dot (".") as the thousands separator and return it in string format.

**Example 1:**
    
    
    **Input:** n = 987
    **Output:** "987"
    

**Example 2:**
    
    
    **Input:** n = 1234
    **Output:** "1.234"
    

**Constraints:**

  * `0 <= n <= 2^31 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1556_ThousandSeparator_test.py`](../../../../../../test/python/strings/lc_1556_thousand_separator/Solution1556_ThousandSeparator_test.py)

### 🐍 Python 1: 1556. Thousand Separator, Time complexity: O(N), Space complexity: O(N) — [`Solution1556_ThousandSeparator.py`](./Solution1556_ThousandSeparator.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/thousand-separator/solutions/6162474/)_

```python
class Solution1556_ThousandSeparator:
    def thousandSeparator(self, num):
        num_str = str(num)
        len_num_str = len(num_str)

        ret_val = ''

        i = len(num_str) - 1
        while (i >= 0):
            c = num_str[i]
            if ((len_num_str-i) % 3 != 0):
                ret_val = c + ret_val
            else:
                ret_val = '.' + c + ret_val

            i -= 1

        if (not ret_val.startswith('.')):
            return ret_val
        else:
            return ret_val[1:]
```
