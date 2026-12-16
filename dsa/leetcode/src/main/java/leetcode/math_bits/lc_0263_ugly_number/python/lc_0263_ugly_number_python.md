[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #263 — Ugly Number (Python)

## 📖 Problem Statement

An **ugly number** is a _positive_ integer which does not have a prime factor other than 2, 3, and 5.

Given an integer `n`, return `true` _if_ `n` _is an**ugly number**_.

**Example 1:**
    
    
    **Input:** n = 6
    **Output:** true
    **Explanation:** 6 = 2 × 3
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** true
    **Explanation:** 1 has no prime factors.
    

**Example 3:**
    
    
    **Input:** n = 14
    **Output:** false
    **Explanation:** 14 is not ugly since it includes the prime factor 7.
    

**Constraints:**

  * `-2^31 <= n <= 2^31 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0263_UglyNumber_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0263_ugly_number/Solution0263_UglyNumber_Approach1_test.py) · [`Solution0263_UglyNumber_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0263_ugly_number/Solution0263_UglyNumber_Approach2_test.py)

### 🐍 Python 1: Ugly Number||Python Easy Solution — [`Solution0263_UglyNumber_Approach1.py`](./Solution0263_UglyNumber_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(logn)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/ugly-number/solutions/6313713/)_

```python
class Solution0263_UglyNumber_Approach1:
    def isUgly(self, n: int) -> bool:
        if n<=0:
            return False
        while n>0:
            if n%2==0:
                n//=2
            elif n%3==0:
                n//=3
            elif n%5==0:
                n//=5
            else:
                break
        return n==1
```

### 🐍 Python 2: NeetCode Python — [`Solution0263_UglyNumber_Approach2.py`](./Solution0263_UglyNumber_Approach2.py)

```python
class Solution0263_UglyNumber_Approach2:
    def isUgly(self, n: int) -> bool:
        if n <= 0:
            return False
        
        for p in [2, 3, 5]:
            while n % p == 0:
                n = n // p
        return n == 1
```
