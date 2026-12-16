[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #476 — Number Complement (Python)

## 📖 Problem Statement

The **complement** of an integer is the integer you get when you flip all the `0`'s to `1`'s and all the `1`'s to `0`'s in its binary representation.

  * For example, The integer `5` is `"101"` in binary and its **complement** is `"010"` which is the integer `2`.



Given an integer `num`, return _its complement_.

**Example 1:**
    
    
    **Input:** num = 5
    **Output:** 2
    **Explanation:** The binary representation of 5 is 101 (no leading zero bits), and its complement is 010. So you need to output 2.
    

**Example 2:**
    
    
    **Input:** num = 1
    **Output:** 0
    **Explanation:** The binary representation of 1 is 1 (no leading zero bits), and its complement is 0. So you need to output 0.
    

**Constraints:**

  * `1 <= num < 2^31`



**Note:** This question is the same as 1009: <https://leetcode.com/problems/complement-of-base-10-integer/>

---

## 🐍 Python Solutions

**Python tests:** [`Solution0476_NumberComplement_test.py`](../../../../../../test/python/math_bits/lc_0476_number_complement/Solution0476_NumberComplement_test.py)

### 🐍 Python 1: ✅ One Line Solution — [`Solution0476_NumberComplement.py`](./Solution0476_NumberComplement.py)

#### 📝 Explanation

Time complexity <= $$O(log(n))$$. Space complexity <= $$O(log(n))$$.

**Code #1.1**

**Code #1.2**

[Ref](https://leetcode.com/problems/number-complement/solutions/96026/python-4-ways)

<!--
**Code #2**

[Ref](https://leetcode.com/problems/number-complement/solutions/3896397/Python.-One-line-solution./comments/2586149)
-->

**Code #2**

**Code #3.1**

**Code #3.2**

**Code #3.3**

_Explanation source: [original post](https://leetcode.com/problems/number-complement/solutions/5673565/)_

```python
class Solution0476_NumberComplement:
    def findComplement(self, v: int) -> int:
        return 2**v.bit_length()-1^v
```
