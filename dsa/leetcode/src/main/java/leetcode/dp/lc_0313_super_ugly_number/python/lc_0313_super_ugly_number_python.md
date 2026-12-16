[← Back to Dynamic Programming](../../README.md)

# 🧩 #313 — Super Ugly Number (Python)

## 📖 Problem Statement

A **super ugly number** is a positive integer whose prime factors are in the array `primes`.

Given an integer `n` and an array of integers `primes`, return _the_ `n^th` _**super ugly number**_.

The `n^th` **super ugly number** is **guaranteed** to fit in a **32-bit** signed integer.

**Example 1:**
    
    
    **Input:** n = 12, primes = [2,7,13,19]
    **Output:** 32
    **Explanation:** [1,2,4,7,8,13,14,16,19,26,28,32] is the sequence of the first 12 super ugly numbers given primes = [2,7,13,19].
    

**Example 2:**
    
    
    **Input:** n = 1, primes = [2,3,5]
    **Output:** 1
    **Explanation:** 1 has no prime factors, therefore all of its prime factors are in the array primes = [2,3,5].
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `1 <= primes.length <= 100`
  * `2 <= primes[i] <= 1000`
  * `primes[i]` is **guaranteed** to be a prime number.
  * All the values of `primes` are **unique** and sorted in **ascending order**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0313_SuperUglyNumber_test.py`](../../../../../../test/python/dp/lc_0313_super_ugly_number/Solution0313_SuperUglyNumber_test.py)

### 🐍 Python 1: Python in 10 lines, Dijkstra — [`Solution0313_SuperUglyNumber.py`](./Solution0313_SuperUglyNumber.py)

#### 📝 Explanation

**Intuition**

Imagine all ugly numbers as a directed graph, where each number leads to several others by multiplying each of the primes. The goal is the find nth smallest node, which shares similarity with shortest distance in a graph problem.

**Approach**

Dijkstra

**Complexity**

- Time complexity:
$$O(n)$$

- Space complexity:
$$O(V)$$

_Explanation source: [original post](https://leetcode.com/problems/super-ugly-number/solutions/6346421/)_

```python
import heapq as q

class Solution0313_SuperUglyNumber:
    def nthSuperUglyNumber(self, n: int, primes: List[int]) -> int:
        queue, visited, x, i = [1], set(), None, 0
        while i < n:
            x = q.heappop(queue)
            if x in visited:
                continue
            visited.add(x)
            i += 1
            for p in primes:
                q.heappush(queue, x * p)
        return x
```
