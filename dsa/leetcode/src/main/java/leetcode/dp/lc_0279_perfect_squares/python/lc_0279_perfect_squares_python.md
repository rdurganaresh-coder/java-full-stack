[← Back to Dynamic Programming](../../README.md)

# 🧩 #279 — Perfect Squares (Python)

## 📖 Problem Statement

Given an integer `n`, return _the least number of perfect square numbers that sum to_ `n`.

A **perfect square** is an integer that is the square of an integer; in other words, it is the product of some integer with itself. For example, `1`, `4`, `9`, and `16` are perfect squares while `3` and `11` are not.

**Example 1:**
    
    
    **Input:** n = 12
    **Output:** 3
    **Explanation:** 12 = 4 + 4 + 4.
    

**Example 2:**
    
    
    **Input:** n = 13
    **Output:** 2
    **Explanation:** 13 = 4 + 9.
    

**Constraints:**

  * `1 <= n <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0279_PerfectSquares_Approach1_test.py`](../../../../../../test/python/dp/lc_0279_perfect_squares/Solution0279_PerfectSquares_Approach1_test.py) · [`Solution0279_PerfectSquares_Approach2_test.py`](../../../../../../test/python/dp/lc_0279_perfect_squares/Solution0279_PerfectSquares_Approach2_test.py)

### 🐍 Python 1: Python 3   ||   no dp, just mathematics, w/ brief explanation   ||   T/S: 99% / 90% — [`Solution0279_PerfectSquares_Approach1.py`](./Solution0279_PerfectSquares_Approach1.py)

#### 📝 Explanation

The following theorems allow a straight-forward path to the solution for any positive integer:
*  k = 1:     *Spaulding's One-Square Theorem*
*  k = 2: *Fermat's Two-Square Theorem*
*   k = 3: *Legendre's Three-Square Theorem*
*    k = 4: *Lagrange's Four-Square Theorem*

(Many explanations of three of these theorems are available online.)

[https://leetcode.com/problems/perfect-squares/submissions/1749405541/](https://leetcode.com/problems/perfect-squares/submissions/1749405541/)

I could be wrong, but I think that time complexity is *O*(*sqrtN*) and space complexity is *O*(1), where *N* ~ `n`.

_Explanation source: [original post](https://leetcode.com/problems/perfect-squares/solutions/2837639/)_

```python
class Solution0279_PerfectSquares_Approach1:
    def numSquares(self, n: int) -> int:

        def CheckTwo(c):                       
            while c%2==0: c//= 2
            while c%5==0: c//= 5
            while c%9==0: c//= 9

            if c%3==0: return False

            if c in (0,1,13,17): return True

            i, j = 0, isqrt(c)

            while i <= j:
                if i*i + j*j == c: return True
                if i*i + j*j < c: i += 1
                if i*i + j*j > c: j -= 1

            return  False


        if n == isqrt(n)**2:return 1                # case k = 1       

        if CheckTwo(n): return 2                    # case k = 2

        while n%4 ==0: n//=4                        # case k = 3  
        if n%8 != 7: return 3 

        return 4                                    # case k = 4
```

### 🐍 Python 2: No Dp, BFS, Math Trick That Feels Illegal Very Easy Trust Me⚡ — [`Solution0279_PerfectSquares_Approach2.py`](./Solution0279_PerfectSquares_Approach2.py)

#### 📝 Explanation

**Intuition**

Ngl, this problem looks like DP at first, but math makes it way cleaner.

Big fact 1 (Lagrange): every positive integer is sum of at most 4 squares. So answer is only in `{1,2,3,4}`.

Big fact 2 (Legendre): after removing all factors of 4, if remaining number is of form `8m + 7`, then it **cannot** be made with 3 squares. That forces answer to be `4`.

So the whole plan becomes: check 1, then 4, then 2, else 3.

Also, you may have a doubt why check till `sqrt(n)` while solving for answer 2:
- For `n = a^2 + b^2`, at least one of `a` or `b` must be `<= sqrt(n)`.
- If both were `> sqrt(n)`, then `a^2 > n` and `b^2 > n`, so `a^2 + b^2 > 2n` (impossible).
- So looping `i` from `1` to `sqrt(n)` is enough.

**Approach**

1. If `n` is a perfect square, return `1`.
2. Repeatedly divide `n` by `4` while possible.
- This checks the `4^k` part in `4^k(8m+7)`.
3. If reduced `n % 8 == 7`, return `4`.
- This is exactly the `8m+7` part.
4. Check if `n` can be written as sum of two squares:
- Try `i` from `1` to `sqrt(n)`.
- If `n - i*i` is perfect square, return `2`.
5. If none matched, return `3`.

How to understand the `4^k(8m+7)` check in code:
- `while n % 4 == 0: n /= 4` strips all powers of 4.
- Then only inspect reduced number modulo 8.
- If that is `7`, theorem says 3-square representation is impossible, so answer is 4.

**Complexity**

- **Time complexity**: `O(√n)` — only the two-square loop dominates.
- **Space complexity**: `O(1)` — constant extra space.

- Why this beats DP for large input:
- DP usually takes `O(n√n)` time and `O(n)` space.
- This math approach uses constant space and much less time.
- Small implementation tip:

_Explanation source: [original post](https://leetcode.com/problems/perfect-squares/solutions/7837947/)_

```python
class Solution0279_PerfectSquares_Approach2:
    def numSquares(self, n: int) -> int:
        def is_square(x: int) -> bool:
            r = int(x ** 0.5)
            return r * r == x

        # Case 1: already a perfect square
        if is_square(n):
            return 1

        # Case 2: Legendre form => must be 4
        # Remove all factors of 4 first.
        while n % 4 == 0:
            n //= 4

        # If reduced n is 7 mod 8, answer is forced to be 4.
        if n % 8 == 7:
            return 4

        # Case 3: check if n = a^2 + b^2
        # Only need a up to sqrt(n).
        i = 1
        while i * i <= n:
            if is_square(n - i * i):
                return 2
            i += 1

        # Case 4: if not 1,2,4 then it must be 3
        return 3
```
