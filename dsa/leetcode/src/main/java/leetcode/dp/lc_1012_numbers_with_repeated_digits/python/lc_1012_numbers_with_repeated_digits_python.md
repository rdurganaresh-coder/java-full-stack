[← Back to Dynamic Programming](../../README.md)

# 🧩 #1012 — Numbers With Repeated Digits (Python)

## 📖 Problem Statement

Given an integer `n`, return _the number of positive integers in the range_`[1, n]`_that have**at least one** repeated digit_.

**Example 1:**
    
    
    **Input:** n = 20
    **Output:** 1
    **Explanation:** The only positive number (<= 20) with at least 1 repeated digit is 11.
    

**Example 2:**
    
    
    **Input:** n = 100
    **Output:** 10
    **Explanation:** The positive numbers (<= 100) with atleast 1 repeated digit are 11, 22, 33, 44, 55, 66, 77, 88, 99, and 100.
    

**Example 3:**
    
    
    **Input:** n = 1000
    **Output:** 262
    

**Constraints:**

  * `1 <= n <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1012_NumbersWithRepeatedDigits_test.py`](../../../../../../test/python/dp/lc_1012_numbers_with_repeated_digits/Solution1012_NumbersWithRepeatedDigits_test.py)

### 🐍 Python 1: 👍 Combinatorial more optimal than DP 👍 — [`Solution1012_NumbersWithRepeatedDigits.py`](./Solution1012_NumbersWithRepeatedDigits.py)

#### 📝 Explanation

**Complexity**

**Combinatorial**

- Time: $O(D^2)$ due to nested loops over digits
- Space: $O(1)$ extra

**Digit DP**

- Time: $O(D \times 2^D)$, where $D \le 10$, digits in $n$
- Space: $O(D \times 2^D)$ for memo

_Explanation source: [original post](https://leetcode.com/problems/numbers-with-repeated-digits/solutions/6711934/)_

```python
class Solution1012_NumbersWithRepeatedDigits:
    def numDupDigitsAtMostN(self, n: int) -> int:
        # Solution 1: Combinatorial Approach
        # permutations P(m,r)=m*(m-1)*…*(m-r+1)
        def perm(m: int, r: int) -> int:
            res = 1
            for i in range(r):
                res *= (m - i)
            return res

        s = str(n)
        k = len(s)
        count_unique = 0           # 1) count all numbers w/ unique 
        for length in range(1, k): # digits havving length < k
            count_unique += 9 * perm(9, length-1)

        seen = set()               # 2) count unique digit nums w/
        for i, ch in enumerate(s): # same length k and < n
            d = int(ch)
            for x in range(0 if i else 1, d):
                if x not in seen:
                    count_unique += perm(9 - i, k - i - 1)
            if d in seen:
                break
            seen.add(d)
        else:
            count_unique += 1

        # numbers with at least one repeated digit = total − unique
        return n - count_unique
        # Time: O(D^2) due to nested loops over digits
        # Space: O(1) extra space



        # Solution 2: # 1) Digit‐DP Approach        
        @lru_cache(None)
        def dp(pos: int, mask: int, tight: bool, started: bool) -> int:
            if pos == D:  # count of valid non-repeat nums
                return 1 if started else 0 # from pos…end
            cnt = 0
            limit = digits[pos] if tight else 9
            if not started: # skip this position (if leading zero)
                cnt += dp(pos+1, mask, tight and 0==limit, False)
                for d in range(1, limit+1): # try placing 1…limit
                    cnt += dp(pos+1, mask | (1<<d), tight and d==limit, True)
            else:
                for d in range(0, limit+1):
                    if (mask >> d) & 1: 
                        continue
                    cnt += dp(pos+1,mask|(1<<d),tight and d==limit, True)
            return cnt

        digits = list(map(int, str(n)))
        D = len(digits)
        no_repeat = dp(0, 0, True, False)
        return n - no_repeat
```
