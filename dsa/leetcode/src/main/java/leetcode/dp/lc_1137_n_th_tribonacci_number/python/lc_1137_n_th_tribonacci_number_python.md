[← Back to Dynamic Programming](../../README.md)

# 🧩 #1137 — N-th Tribonacci Number (Python)

## 📖 Problem Statement

The Tribonacci sequence T_n is defined as follows: 

T_0 = 0, T_1 = 1, T_2 = 1, and T_n+3 = T_n + T_n+1 + T_n+2 for n >= 0.

Given `n`, return the value of T_n.

**Example 1:**
    
    
    **Input:** n = 4
    **Output:** 4
    **Explanation:**
    T_3 = 0 + 1 + 1 = 2
    T_4 = 1 + 1 + 2 = 4
    

**Example 2:**
    
    
    **Input:** n = 25
    **Output:** 1389537
    

**Constraints:**

  * `0 <= n <= 37`
  * The answer is guaranteed to fit within a 32-bit integer, ie. `answer <= 2^31 - 1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1137_NThTribonacciNumber_test.py`](../../../../../../test/python/dp/lc_1137_n_th_tribonacci_number/Solution1137_NThTribonacciNumber_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution1137_NThTribonacciNumber.py`](./Solution1137_NThTribonacciNumber.py)

```python
class Solution1137_NThTribonacciNumber:
    Memo = {}

    def tribonacci(self, n: int):
        if n in self.Memo:
            return self.Memo[n]
        if n == 0:
            return 0
        if n == 1:
            return 1
        if n == 2:
            return 1
        self.Memo[n] = (
            self.tribonacci(n - 1) + self.tribonacci(n - 2) + self.tribonacci(n - 3)
        )
        return self.Memo[n]
```
