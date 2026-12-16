[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #693 — Binary Number with Alternating Bits (Python)

## 📖 Problem Statement

Given a positive integer, check whether it has alternating bits: namely, if two adjacent bits will always have different values.

**Example 1:**
    
    
    **Input:** n = 5
    **Output:** true
    **Explanation:** The binary representation of 5 is: 101
    

**Example 2:**
    
    
    **Input:** n = 7
    **Output:** false
    **Explanation:** The binary representation of 7 is: 111.

**Example 3:**
    
    
    **Input:** n = 11
    **Output:** false
    **Explanation:** The binary representation of 11 is: 1011.

**Constraints:**

  * `1 <= n <= 2^31 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0693_BinaryNumberWithAlternatingBits_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0693_binary_number_with_alternating_bits/Solution0693_BinaryNumberWithAlternatingBits_Approach1_test.py) · [`Solution0693_BinaryNumberWithAlternatingBits_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0693_binary_number_with_alternating_bits/Solution0693_BinaryNumberWithAlternatingBits_Approach2_test.py) · [`Solution0693_BinaryNumberWithAlternatingBits_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0693_binary_number_with_alternating_bits/Solution0693_BinaryNumberWithAlternatingBits_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0693_BinaryNumberWithAlternatingBits_Approach1.py`](./Solution0693_BinaryNumberWithAlternatingBits_Approach1.py)

```python
class Solution0693_BinaryNumberWithAlternatingBits_Approach1(object):
    def hasAlternatingBits(self, n):
        bits = bin(n)
        return all(bits[i] != bits[i+1]
                   for i in range(len(bits) - 1))
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0693_BinaryNumberWithAlternatingBits_Approach2.py`](./Solution0693_BinaryNumberWithAlternatingBits_Approach2.py)

```python
class Solution0693_BinaryNumberWithAlternatingBits_Approach2(object):
    def hasAlternatingBits(self, n):
        n, cur = divmod(n, 2)
        while n:
            if cur == n % 2: return False
            n, cur = divmod(n, 2)
        return True
```

### 🐍 Python 3: Bit Manipulation (XOR Trick) — [`Solution0693_BinaryNumberWithAlternatingBits_Approach3.py`](./Solution0693_BinaryNumberWithAlternatingBits_Approach3.py)

#### 📝 Explanation

**Intuition**

If a number has alternating bits (like 101010...), then shifting it right by 1 bit will create an opposite pattern.

When we XOR the number with its right-shifted version:

If the bits were perfectly alternating, the result will be a sequence of all 1s (e.g., 11111...).

A number that is all 1s has a special property:

This works because adding 1 to a sequence of all 1s produces a power of two, and ANDing them gives 0.

---

**Approach**

1. Compute x = n ^ (n >> 1)
2. Check whether x is of the form 111...111 using:
   (x & (x + 1)) == 0
3. If true → n has alternating bits.
4. Otherwise → it does not.

This avoids looping and works in constant time.

---

**Dry Run**

**Example 1: n = 5**

Binary representation:

XOR operation:

Now check:

Result: true

---
**Example 3: n = 11**

Binary representation:

XOR operation:

Now check:

Result: false

---

**Complexity**

* Time complexity: O(1)
* Space complexity: O(1)

---

_Explanation source: [original post](https://leetcode.com/problems/binary-number-with-alternating-bits/solutions/7587549/)_

```python
class Solution0693_BinaryNumberWithAlternatingBits_Approach3:
    def hasAlternatingBits(self, n: int) -> bool:
        x = n ^ (n >> 1)
        return (x & (x + 1)) == 0
```
