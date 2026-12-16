[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1362 — Closest Divisors (Python)

## 📖 Problem Statement

Given an integer `num`, find the closest two integers in absolute difference whose product equals `num + 1` or `num + 2`.

Return the two integers in any order.

**Example 1:**
    
    
    **Input:** num = 8
    **Output:** [3,3]
    **Explanation:** For num + 1 = 9, the closest divisors are 3 & 3, for num + 2 = 10, the closest divisors are 2 & 5, hence 3 & 3 is chosen.
    

**Example 2:**
    
    
    **Input:** num = 123
    **Output:** [5,25]
    

**Example 3:**
    
    
    **Input:** num = 999
    **Output:** [40,25]
    

**Constraints:**

  * `1 <= num <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1362_ClosestDivisors_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1362_closest_divisors/Solution1362_ClosestDivisors_Approach1_test.py) · [`Solution1362_ClosestDivisors_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1362_closest_divisors/Solution1362_ClosestDivisors_Approach2_test.py)

### 🐍 Python 1: python3 — [`Solution1362_ClosestDivisors_Approach1.py`](./Solution1362_ClosestDivisors_Approach1.py)

```python
class Solution1362_ClosestDivisors_Approach1:
    def closestDivisors(self, num):
        def check(x):
            for i in range(1, int(x**0.5)+1):
                if x % i == 0:
                    j = x // i
                    if abs(i - j) < self.minDiff:
                        self.minDiff = abs(i - j)
                        self.ans = [i, j]

        self.minDiff = float('inf')
        self.ans = [0,0]
        check(num+1)
        check(num+2)
        return self.ans
```

### 🐍 Python 2: 🚀 LeetCode 1362: Closest Divisors - The Optimal Square Root Trick — [`Solution1362_ClosestDivisors_Approach2.py`](./Solution1362_ClosestDivisors_Approach2.py)

#### 📝 Explanation

**Intuition**

When tackling "Closest Divisors," many developers reach for the intuitive approach: iterate through possible divisors, calculate the difference, and keep track of the minimum. But what if we could guarantee the first pair we find is also the best?

That's where a clever mathematical optimization, rooted in the symmetry of divisors, gives us a significant edge in both runtime and memory.

**The Problem in a Nutshell**

Given an integer `num`, we need to find two integers `a` and `b` such that their product is either `num + 1` or `num + 2`, and the absolute difference `|a - b|` is as small as possible.

**The "Standard" Approach (and its limitations)**

A common way to find divisors for a number `N` is to iterate from `1` up to `sqrt(N)`. For each `d` that divides `N`, we find its pair `N/d`. We then track the pair with the smallest `|d - N/d|`.

**Why this is sub-optimal**

1. **Full Iteration:** Even if we find a perfect square early, we must continue iterating all the way to `sqrt(N)` to ensure no smaller difference exists.
2. **Tracking Overhead:** We constantly update `min_diff` and `best_pair`, adding slight overhead in each loop iteration.

**The Mathematical Optimization: Reverse Search from the Square Root**

The key insight comes from understanding the relationship between divisors:
- If `a * b = N`, then as `a` increases towards `sqrt(N)`, `b` decreases towards `sqrt(N)`.
- Crucially, the absolute difference `|a - b|` decreases monotonically as `a` approaches `sqrt(N)`.
- Therefore, the pair of divisors `(a, b)` that has the smallest difference `|a - b|` is always found when `a` is closest to `sqrt(N)`.

This leads to a powerful trick: **Instead of searching upwards from 1, search downwards from** `int(sqrt(N))`!

By doing this, the very first divisor pair we find for either `num + 1` or `num + 2` is guaranteed to be the pair with the minimal absolute difference for that target. We don't need to track `min_diff` or `best_pair`; we can just `return` immediately.

**Performance Analysis**

- **Time Complexity**: O($\sqrt{\text{num}}$). In the worst case, we iterate down from `sqrt(num + 2)` to 1. But for many inputs, we find the answer much faster, as we exit on the very first hit.
-** Space Complexity**: O(1). We use a constant amount of extra space.

_Explanation source: [original post](https://leetcode.com/problems/closest-divisors/solutions/7601112/)_

```python
class Solution1362_ClosestDivisors_Approach2:
    def closestDivisors(self, num: int) -> List[int]:
        # Start from the largest possible 'balanced' divisor
        # This is the integer square root of the largest target (num + 2)
        start = int(math.isqrt(num + 2))

        # Iterating downwards ensures the first divisor found has the 
        # minimal absolute difference (Mathematical Optimization)
        for d in range(start, 0, -1):
            # Check for divisors of (num + 1)
            if (num + 1) % d == 0:
                return [d, (num + 1) // d]

            # Check for divisors of (num + 2)
            if (num + 2) % d == 0:
                return [d, (num + 2) // d]

        return []
```
