[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #504 — Base 7 (Python)

## 📖 Problem Statement

Given an integer `num`, return _a string of its**base 7** representation_.

**Example 1:**
    
    
    **Input:** num = 100
    **Output:** "202"
    

**Example 2:**
    
    
    **Input:** num = -7
    **Output:** "-10"
    

**Constraints:**

  * `-10^7 <= num <= 10^7`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0504_Base7_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0504_base_7/Solution0504_Base7_Approach1_test.py) · [`Solution0504_Base7_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0504_base_7/Solution0504_Base7_Approach2_test.py)

### 🐍 Python 1: Python 3   ||   7 lines,  modular arithmetic   ||   T/S: 99% / 99% — [`Solution0504_Base7_Approach1.py`](./Solution0504_Base7_Approach1.py)

#### 📝 Explanation

[https://leetcode.com/problems/base-7/submissions/1725902330/](https://leetcode.com/problems/base-7/submissions/1725902330/)

I could be wrong, but I think that time complexity is *O*(log*N*) and space complexity is *O*(log*N*), in which *N* ~`int(num)`.

_Explanation source: [original post](https://leetcode.com/problems/base-7/solutions/3645829/)_

```python
class Solution0504_Base7_Approach1:
    def convertToBase7(self, num: int) -> str:

        if num == 0: return '0'

        ans, n = '', abs(num)

        while n:
            n, m = divmod(n,7)
            ans+=str(m)

        if num < 0: ans+= '-'

        return ans[::-1]
```

### 🐍 Python 2: 🔢 Convert to Base 7 | Beats 100% in all Languages 🚀 — [`Solution0504_Base7_Approach2.py`](./Solution0504_Base7_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The simplest way to convert a number to base 7 is by leveraging built-in conversion functions. Many languages have direct methods to convert a number to a different base.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Use a built-in function (if available) to convert `num` to a `base 7` string.

2. If not available, manually implement base conversion by repeatedly dividing the number by `7` and collecting remainders.

**Complexity**

- Time complexity: `O(log n)`
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Since the number is divided by 7 in each step

- Space complexity: `O(1)`
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Constant space usage

_Explanation source: [original post](https://leetcode.com/problems/base-7/solutions/6577260/)_

```python
import numpy as np

class Solution0504_Base7_Approach2:
    def convertToBase7(self, num: int) -> str:
        return '-' + np.base_repr(-num, 7) if num < 0 else np.base_repr(num, 7)
```
