[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2413 — Smallest Even Multiple (Python)

## 📖 Problem Statement

Given a **positive** integer `n`, return _the smallest positive integer that is a multiple of**both** _`2` _and_`n`. 

**Example 1:**
    
    
    **Input:** n = 5
    **Output:** 10
    **Explanation:** The smallest multiple of both 5 and 2 is 10.
    

**Example 2:**
    
    
    **Input:** n = 6
    **Output:** 6
    **Explanation:** The smallest multiple of both 6 and 2 is 6. Note that a number is a multiple of itself.
    

**Constraints:**

  * `1 <= n <= 150`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2413_SmallestEvenMultiple_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2413_smallest_even_multiple/Solution2413_SmallestEvenMultiple_Approach1_test.py) · [`Solution2413_SmallestEvenMultiple_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2413_smallest_even_multiple/Solution2413_SmallestEvenMultiple_Approach2_test.py) · [`Solution2413_SmallestEvenMultiple_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2413_smallest_even_multiple/Solution2413_SmallestEvenMultiple_Approach3_test.py)

### 🐍 Python 1: 2413. Smallest Even Multiple, Time complexity: O(N), Space complexity: O(1) — [`Solution2413_SmallestEvenMultiple_Approach1.py`](./Solution2413_SmallestEvenMultiple_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/smallest-even-multiple/solutions/6171799/)_

```python
import math

class Solution2413_SmallestEvenMultiple_Approach1:
    def smallestEvenMultiple(self, n: int) -> int:
        return math.lcm(2, n)
```

### 🐍 Python 2: Clean & Simple ✅ | Easy Explanation 🧠 | Beats 100% 🔥 | Efficient ⚡ — [`Solution2413_SmallestEvenMultiple_Approach2.py`](./Solution2413_SmallestEvenMultiple_Approach2.py)

#### 📝 Explanation

**Intuition**

This problem asks us to find the smallest positive integer that is both even and a multiple of n. If n is already even, then n itself is the answer since it's both even and a multiple of itself. If n is odd, we need to find the smallest even multiple, which is 2n (since multiplying an odd number by 2 gives the first even multiple).

**Approach**

We'll use a parity-based decision strategy:
1. **Parity check**: Determine if n is even or odd using modulo operation
2. **Even case**: If n is even, return n directly (it's already even and a multiple of itself)
3. **Odd case**: If n is odd, return 2n (the first even multiple of an odd number)
4. **Mathematical insight**: For odd numbers, 2n is always the smallest even multiple
5. **Efficient calculation**: No iteration needed, just conditional multiplication

This approach leverages the mathematical property that even numbers are their own smallest even multiple, while odd numbers need to be doubled.

**Complexity**

- Time complexity: $$O(1)$$
  We perform only constant-time operations: modulo check and potential multiplication.

- Space complexity: $$O(1)$$
  We use only constant extra space for the calculation.

_Explanation source: [original post](https://leetcode.com/problems/smallest-even-multiple/solutions/7227581/)_

```python
class Solution2413_SmallestEvenMultiple_Approach2(object):
    def smallestEvenMultiple(self, n):
        if n % 2 == 0:
            return n
        else:
            return n*2
```

### 🐍 Python 3: Easy beginner friendly solution🥰 — [`Solution2413_SmallestEvenMultiple_Approach3.py`](./Solution2413_SmallestEvenMultiple_Approach3.py)

```python
class Solution2413_SmallestEvenMultiple_Approach3:
    def smallestEvenMultiple(self, n: int) -> int:
        if n%2==0:
            return n
        if n%2!=0:
            return 2*n
```
