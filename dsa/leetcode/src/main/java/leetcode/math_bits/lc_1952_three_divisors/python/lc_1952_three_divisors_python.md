[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1952 — Three Divisors (Python)

## 📖 Problem Statement

Given an integer `n`, return `true` _if_`n` _has**exactly three positive divisors**. Otherwise, return _`false`.

An integer `m` is a **divisor** of `n` if there exists an integer `k` such that `n = k * m`.

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** false
    **Explantion:** 2 has only two divisors: 1 and 2.
    

**Example 2:**
    
    
    **Input:** n = 4
    **Output:** true
    **Explantion:** 4 has three divisors: 1, 2, and 4.
    

**Constraints:**

  * `1 <= n <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1952_ThreeDivisors_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1952_three_divisors/Solution1952_ThreeDivisors_Approach1_test.py) · [`Solution1952_ThreeDivisors_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1952_three_divisors/Solution1952_ThreeDivisors_Approach2_test.py)

### 🐍 Python 1: Three Divisors | Simple Counting Approach (Python) — [`Solution1952_ThreeDivisors_Approach1.py`](./Solution1952_ThreeDivisors_Approach1.py)

#### 📝 Explanation

**Intuition**

A number has exactly three divisors if it is the square of a prime number.
But here, we directly count how many divisors the number has.

**Approach**

1. Start with a = 2:
    - Because every number has at least 2 divisors → 1 and n
1. Loop from 2 to n-1:
    - Check if n % i == 0
    - If yes → increase divisor count a += 1
1. After checking all values:
    - If a == 3 → return True
    - Else → return False

**Complexity**

- Time complexity:
O(n) → checking all numbers

- Space complexity:
O(1) → no extra space

**Example**

Input:
n = 4

Steps:

- Divisors of 4 → 1, 2, 4
- Total = 3

Output: True

**Small Tip**

This works, but can be optimized by checking if n is a perfect square of a prime number.

_Explanation source: [original post](https://leetcode.com/problems/three-divisors/solutions/7975924/)_

```python
class Solution1952_ThreeDivisors_Approach1:
    def isThree(self, n: int) -> bool:
        a=2
        for i in range(2,n,1):
            if n%i==0:
                a+=1
        return a==3
```

### 🐍 Python 2: Easy Simple SOlution Iterate from 1 to n//2  — [`Solution1952_ThreeDivisors_Approach2.py`](./Solution1952_ThreeDivisors_Approach2.py)

```python
class Solution1952_ThreeDivisors_Approach2:
    def isThree(self, n: int) -> bool:
        count=1
        x=n//2+1
        for i in range(1,x):
            if n%i==0:
                count+=1

        if count==3:
            return True
        else:
            return False
```
