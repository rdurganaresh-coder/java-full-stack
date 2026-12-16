[← Back to Dynamic Programming](../../README.md)

# 🧩 #3490 — Count Beautiful Numbers (Python)

## 📖 Problem Statement

You are given two positive integers, `l` and `r`. A positive integer is called **beautiful** if the product of its digits is divisible by the sum of its digits.

Return the count of **beautiful** numbers between `l` and `r`, inclusive.

**Example 1:**

**Input:** l = 10, r = 20

**Output:** 2

**Explanation:**

The beautiful numbers in the range are 10 and 20.

**Example 2:**

**Input:** l = 1, r = 15

**Output:** 10

**Explanation:**

The beautiful numbers in the range are 1, 2, 3, 4, 5, 6, 7, 8, 9, and 10.

**Constraints:**

  * `1 <= l <= r < 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3490_CountBeautifulNumbers_Approach1_test.py`](../../../../../../test/python/dp/lc_3490_count_beautiful_numbers/Solution3490_CountBeautifulNumbers_Approach1_test.py) · [`Solution3490_CountBeautifulNumbers_Approach2_test.py`](../../../../../../test/python/dp/lc_3490_count_beautiful_numbers/Solution3490_CountBeautifulNumbers_Approach2_test.py) · [`Solution3490_CountBeautifulNumbers_Approach3_test.py`](../../../../../../test/python/dp/lc_3490_count_beautiful_numbers/Solution3490_CountBeautifulNumbers_Approach3_test.py)

### 🐍 Python 1: Digit DP - Detailed Explanation - Easy to Understand - Python/Java/C++ — [`Solution3490_CountBeautifulNumbers_Approach1.py`](./Solution3490_CountBeautifulNumbers_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

**Breaking Down the Number**

A number is represented as a sequence of digits. We process these digits from the most significant (left) to the least significant (right).

**Maintaining State**

For each position in the number, we maintain a state that includes:

- **pos:** The current position in the digit list.
- **tight:** A flag that indicates if the number we are building is still "tight" with the prefix of the upper bound $x$. (If `tight` is `True`, then the digit we choose can only go up to the corresponding digit in $x$; otherwise, we can choose any digit 0–9.)
- **started:** A flag to indicate whether we have started placing nonzero digits (to handle leading zeros correctly).
- **has_zero:** A flag indicating whether we have already placed a 0. If true, the product will be 0, and then the condition $0 \mod \text{sum} = 0$ will automatically hold.
- **s:** The sum of the digits chosen so far.
- **p:** The product of the digits chosen so far (if a zero has been placed, $p$ becomes 0).

**Base Case**

Once all positions have been processed (i.e. when `pos = n`, the length of the number), we check:

- If no digit has been chosen (i.e., still in leading zeros), the number is not valid.
- If a zero has been encountered, we count the number as beautiful (since $0 \mod s = 0$ for any $s > 0$).
- Otherwise, we check if the product $p$ is divisible by the sum $s$.

**Transition**

For each digit $d$ that we can place at position `pos`:

- **Update `tight`:** It remains true if $d$ is exactly equal to the limit digit (and the current state was `tight`).
- **Update `started`:** If $d$ is nonzero and we haven’t started, then we mark it as started.
- **Update `has_zero`:** If we choose $d = 0$ after starting, then set `has_zero` to true.
- **Update `s` and `p`:** If $d$ is nonzero, add it to the sum and multiply it to the product.

**Memoization (Caching)**

Since many states can be reached repeatedly, the DP function is decorated with `@lru_cache(maxsize=None)` to save and reuse computed results. This is essential to keep the solution efficient.

**Shortcut Optimization**

If the number has already started and we have encountered a zero and we’re no longer tight, then all completions for the remaining positions are valid (each choice is free, so there are $10^{(n-pos)}$ ways). We return that directly.

**Complexity**

- Time complexity: $O(n^29^n)$ (I think so)
The DP function’s state is defined by:

- **pos:** the current digit position (there are at most $ n $ positions, where $ n $ is the number of digits in $ x $).
- **tight:** 2 possible values.
- **started:** 2 possible values.
- **has_zero:** 2 possible values.
- **s:** the sum of digits so far, which can range from 0 to at most $ 9 \times n $.
- **p:** the product of digits so far. In the worst case (when no zero appears), $ p $ can be as high as $ 9^n $.

Thus, in the worst-case scenario the number of distinct states could be roughly:

$$
O\Big(n \times 2 \times 2 \times 2 \times (9 \times n) \times (9^n)\Big)
= O\Big(n \times 8 \times (9 \times n) \times (9^n)\Big)
$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-beautiful-numbers/solutions/6541432/)_

```python
class Solution3490_CountBeautifulNumbers_Approach1:
    def beautifulNumbers(self, l: int, r: int) -> int:
        def count(x):
            if x < 1:
                return 0
            digits = [int(ch) for ch in str(x)]
            n = len(digits)

            @lru_cache(maxsize=None)
            def dp(pos, tight, started, has_zero, s, p):
                if pos == n:
                    if not started:
                        return 0
                    if has_zero:
                        return 1
                    return 1 if (p % s == 0) else 0

                ans = 0
                limit = digits[pos] if tight else 9

                if started and has_zero and not tight:
                    return 10 ** (n - pos)

                for d in range(0, limit + 1):
                    new_tight = tight and (d == limit)
                    if not started:
                        if d == 0:
                            ans += dp(pos + 1, new_tight, False, False, 0, 1)
                        else:
                            ans += dp(pos + 1, new_tight, True, False, d, d)
                    else:
                        if has_zero:
                            ans += dp(pos + 1, new_tight, True, True, s + d, 0)
                        else:
                            if d == 0:
                                ans += dp(pos + 1, new_tight, True, True, s, 0)
                            else:
                                ans += dp(pos + 1, new_tight, True, False, s + d, p * d)
                return ans

            return dp(0, True, False, False, 0, 1)

        return count(r) - count(l - 1)
```

### 🐍 Python 2: DP. Complexity analysis is tricky. — [`Solution3490_CountBeautifulNumbers_Approach2.py`](./Solution3490_CountBeautifulNumbers_Approach2.py)

#### 📝 Explanation

**Intuition**

The algorithm is fairly simple. Given an upper-bound `r`, try to form each digit to get a number `<= r`. At DP state is the current position of the last-formed digit, the digit-prod so far, and the digit-sum so far.
Transition:

Note: for step2, the possible digits can go up to '9' if there's already a previous digit smaller than what's in `r`. Otherwise, it can only go up to `r[pos]`. So add another boolean `tight` to the recurssion.

**Complexity**

- Time complexity:

This is a bit tricky to analyze. A loose bound:
1. the range of digit-prod is between `0` and `9^9=3.9e8`
2. the range of digit-sum is between `1` and `9x9=81`
3. position is bounded by `9`
4. transition takes `O(9)`

So total is `O(3.9e8 x 81 x 9 x 9) = O(10^12)`

However, we are over-estimating the number of unique `(digit-prod, digit-sum)` pairs, which should be way smaller than `3.9e8 x 81`.

Without loss of generality, consider all digit combinations with no `0` digit. The digit prod can be written as `p=2^e1 x 3^e2 x 4^e3 x ... x 9^e8`. Since digits `4, 6, 8, 9` can be further factorized, we can simplify `p` as `p= 2^a1 x 3^a2 x 5^a3 x 7^a4`. Each combination of `(a1, a2, a3, a4)` corresponds to a `(digit-prod, digit-sum)` pair, so total we just need to estimate how many such quadraplets there are, such that `p <= 3.9e8`.

This quantity is smaller than the number of combinations of `(a1, a2, a3, a4)` to make `p' <= 4e8`, where `p'=2^(a1+a2+a3+a4)`. In other words, the upper bound is the number of combinations of `(a1, a2, a3, a4)` such that `a1+a2+a3+a4 < log2(3.9e8)<29`. We can treat this as a [stars-and-bars](https://en.wikipedia.org/wiki/Stars_and_bars_(combinatorics)) problem: how many ways to put `29` balls into `5` bins (note `5` bins rather than `4`, because `a1+a2+a3+a4` can be smaller than `29`, the extra bin holds the remaining). This number is `Choose(29+5-1, 5-1) = 4x10^4`. So total complexity is `O(4x10^4 x 9 x 9) = O(3x10^6)`, which should pass leetcode time limit.

_Explanation source: [original post](https://leetcode.com/problems/count-beautiful-numbers/solutions/6544563/)_

```python
class Solution3490_CountBeautifulNumbers_Approach2:
    def beautifulNumbers(self, l: int, r: int) -> int:
        def count_up_to(x):
            num = str(x)

            @cache
            def dfs(pos, tight, sum_digits, prod_digits):
                if pos == len(num):
                    return 1 if sum_digits and prod_digits % sum_digits == 0 else 0

                up = int(num[pos]) if tight else 9
                count = 0

                for digit in range(up + 1):
                    new_sum = sum_digits + digit
                    new_prod = 1 if new_sum == 0 else prod_digits * digit # don't set prod=0 if we are in leading 0s.
                    count += dfs(pos + 1, tight and digit == up, new_sum, new_prod)

                return count
            return dfs(0, True, 0, 1)

        return count_up_to(r) - count_up_to(l - 1)
```

### 🐍 Python 3: Digit DP || Python3 — [`Solution3490_CountBeautifulNumbers_Approach3.py`](./Solution3490_CountBeautifulNumbers_Approach3.py)

```python
class Solution3490_CountBeautifulNumbers_Approach3:
    def beautifulNumbers(self, l: int, r: int) -> int:
        def count(num):
            num = str(num)
            n = len(num)
            @cache
            def rec(i, tight, p, s, started):
                if i >= n:
                    if not started or p % s != 0:
                        return 0
                    return 1
                limit = int(num[i]) if tight else 9
                ans = 0
                for d in range(limit + 1):
                    newTight = tight and (d == int(num[i]))
                    newStarted = True
                    newP = p * d
                    if not started and d == 0:
                        newStarted = False
                        newP = 1
                    ans += rec(i+1, newTight, newP, s+d, newStarted)
                return ans
            return rec(0, True, 1, 0, False)
        return count(r) - count(l-1)
```
