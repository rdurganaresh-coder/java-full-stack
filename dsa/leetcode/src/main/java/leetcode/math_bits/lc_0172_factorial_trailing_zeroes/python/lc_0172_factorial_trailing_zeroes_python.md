[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #172 — Factorial Trailing Zeroes (Python)

## 📖 Problem Statement

Given an integer `n`, return _the number of trailing zeroes in_`n!`.

Note that `n! = n * (n - 1) * (n - 2) * ... * 3 * 2 * 1`.

**Example 1:**
    
    
    **Input:** n = 3
    **Output:** 0
    **Explanation:** 3! = 6, no trailing zero.
    

**Example 2:**
    
    
    **Input:** n = 5
    **Output:** 1
    **Explanation:** 5! = 120, one trailing zero.
    

**Example 3:**
    
    
    **Input:** n = 0
    **Output:** 0
    

**Constraints:**

  * `0 <= n <= 10^4`



**Follow up:** Could you write a solution that works in logarithmic time complexity?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0172_FactorialTrailingZeroes_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0172_factorial_trailing_zeroes/Solution0172_FactorialTrailingZeroes_Approach1_test.py) · [`Solution0172_FactorialTrailingZeroes_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0172_factorial_trailing_zeroes/Solution0172_FactorialTrailingZeroes_Approach2_test.py)

### 🐍 Python 1: ⌛3-LINES🍨| ✅SUPER SIMPLE SOLUTION🗝️| BEATS 💯 (C++/Java/Python/Javascript) — [`Solution0172_FactorialTrailingZeroes_Approach1.py`](./Solution0172_FactorialTrailingZeroes_Approach1.py)

#### 📝 Explanation

**Intuition**

Trailing zeroes in a number are created by factors of 10, which are the product of factors 2 and 5.
Since there are always more factors of 2 than 5 in \( n! \), the number of trailing zeroes is determined by the number of factors of 5.
To count the factors of 5, we divide \( n \) by powers of 5 and sum the results.

**Approach**

1. Initialize `res` to 0. This will store the count of trailing zeroes.
2. While \( n > 0 \):
   - Divide \( n \) by 5.
   - Add the result of the division to `res`.
3. Once \( n = 0 \), return the value of `res`.

**Complexity**

- **Time Complexity**: $$O(\log_5 n)$$, as \( n \) is divided by 5 in each step.
- **Space Complexity**: $$O(1)$$, as only a few variables (`res` and `n`) are used.

_Explanation source: [original post](https://leetcode.com/problems/factorial-trailing-zeroes/solutions/6272730/)_

```python
class Solution0172_FactorialTrailingZeroes_Approach1:
    def trailingZeroes(self, n: int) -> int:
        res = 0
        while n > 0:
            n //= 5
            res += n
        return res
```

### 🐍 Python 2: Python3 ||  log for-loop  || T/S: 99% / 99% — [`Solution0172_FactorialTrailingZeroes_Approach2.py`](./Solution0172_FactorialTrailingZeroes_Approach2.py)

#### 📝 Explanation

We compute *log*5(*n*) so we can use a *for-loop*.

[https://leetcode.com/problems/factorial-trailing-zeroes/submissions/1869787677/](https://leetcode.com/problems/factorial-trailing-zeroes/submissions/1869787677/)

I could be wrong, but I think that time complexity is *O*(log *N*) and space complexity is *O*(1), in which *N* ~ `n`.

_Explanation source: [original post](https://leetcode.com/problems/factorial-trailing-zeroes/solutions/7451999/)_

```python
class Solution0172_FactorialTrailingZeroes_Approach2:
    def trailingZeroes(self, n: int) -> int:

        if n < 5: return 0
        fives, ans = 5, 0
        k = int(log(n, 5))

        for _ in range(k):
            cnt = n // fives
            ans+= cnt
            fives*= 5
        return ans
```
