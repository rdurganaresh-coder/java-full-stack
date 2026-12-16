[← Back to Binary Search](../../README.md)

# 🧩 #878 — Nth Magical Number (Python)

## 📖 Problem Statement

A positive integer is _magical_ if it is divisible by either `a` or `b`.

Given the three integers `n`, `a`, and `b`, return the `n^th` magical number. Since the answer may be very large, **return it modulo**`10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 1, a = 2, b = 3
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** n = 4, a = 2, b = 3
    **Output:** 6
    

**Constraints:**

  * `1 <= n <= 10^9`
  * `2 <= a, b <= 4 * 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0878_NthMagicalNumber_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0878_nth_magical_number/Solution0878_NthMagicalNumber_Approach1_test.py) · [`Solution0878_NthMagicalNumber_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0878_nth_magical_number/Solution0878_NthMagicalNumber_Approach2_test.py)

### 🐍 Python 1: inclusion exclusion easy python soln — [`Solution0878_NthMagicalNumber_Approach1.py`](./Solution0878_NthMagicalNumber_Approach1.py)

```python
class Solution0878_NthMagicalNumber_Approach1:
    def nthMagicalNumber(self, n, a, b):
        mod = 10**9 + 7

        lcm = math.lcm(a, b)
        l = min(a, b)
        r = n * min(a, b)


        while l < r:

            m = l + r >> 1

            aa = m//a
            bb = m//b
            ab = m//lcm


            if n <= (aa + bb - ab): # a U b = a + b - ab   inclusion exclusion
                r = m
            else:
                l = m + 1

        return l % mod
```

### 🐍 Python 2: Binary Search +Inclusion-Exclusion Principle || Most Optimal — [`Solution0878_NthMagicalNumber_Approach2.py`](./Solution0878_NthMagicalNumber_Approach2.py)

#### 📝 Explanation

**Intuition**

1️⃣ We need the nth "magical number" → a number divisible by either a or b.
2️⃣ To count how many magical numbers ≤ X, we use inclusion-exclusion:
   count = (X/a) + (X/b) - (X/lcm(a,b)).
3️⃣ Using binary search, we find the smallest number such that count ≥ n.
4️⃣ That number is the nth magical number.
5️⃣ Finally, return it modulo 1e9+7.

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

1️⃣ Define gcd and lcm functions to handle multiples of a and b.
2️⃣ Define helper function noOfMultiples(val, a, b) → counts magical numbers ≤ val.
3️⃣ Use binary search between 1 and 1e18:
    Compute mid.
    If count(mid) ≥ n → store mid, move left.
    Else → move right.
4️⃣ After binary search, nthMagicNum is found.
5️⃣ Return nthMagicNum % (1e9+7).

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(log(max(a, b) * n)) → Binary search range.

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1) → Constant extra space.

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/nth-magical-number/solutions/8445861/)_

```python
class Solution0878_NthMagicalNumber_Approach2:
    def gcd(self, a: int, b: int) -> int:
        return a if b == 0 else self.gcd(b, a % b)

    def lcm(self, a: int, b: int) -> int:
        return (a // self.gcd(a, b)) * b

    def noOfMultiples(self, val: int, a: int, b: int) -> int:
        lcmAB = self.lcm(a, b)
        return val // a + val // b - val // lcmAB

    def nthMagicalNumber(self, n: int, a: int, b: int) -> int:
        M = 10**9 + 7
        start, end = 1, 10**18
        nthMagicNum = 0
        while start <= end:
            mid = start + (end - start) // 2
            if self.noOfMultiples(mid, a, b) >= n:
                nthMagicNum = mid
                end = mid - 1
            else:
                start = mid + 1
        return nthMagicNum % M
```
