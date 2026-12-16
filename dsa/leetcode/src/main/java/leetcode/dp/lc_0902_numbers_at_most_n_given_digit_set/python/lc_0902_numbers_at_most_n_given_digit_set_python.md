[← Back to Dynamic Programming](../../README.md)

# 🧩 #902 — Numbers At Most N Given Digit Set (Python)

## 📖 Problem Statement

Given an array of `digits` which is sorted in **non-decreasing** order. You can write numbers using each `digits[i]` as many times as we want. For example, if `digits = ['1','3','5']`, we may write numbers such as `'13'`, `'551'`, and `'1351315'`.

Return _the number of positive integers that can be generated_ that are less than or equal to a given integer `n`.

**Example 1:**
    
    
    **Input:** digits = ["1","3","5","7"], n = 100
    **Output:** 20
    **Explanation:**
    The 20 numbers that can be written are:
    1, 3, 5, 7, 11, 13, 15, 17, 31, 33, 35, 37, 51, 53, 55, 57, 71, 73, 75, 77.
    

**Example 2:**
    
    
    **Input:** digits = ["1","4","9"], n = 1000000000
    **Output:** 29523
    **Explanation:**
    We can write 3 one digit numbers, 9 two digit numbers, 27 three digit numbers,
    81 four digit numbers, 243 five digit numbers, 729 six digit numbers,
    2187 seven digit numbers, 6561 eight digit numbers, and 19683 nine digit numbers.
    In total, this is 29523 integers that can be written using the digits array.
    

**Example 3:**
    
    
    **Input:** digits = ["7"], n = 8
    **Output:** 1
    

**Constraints:**

  * `1 <= digits.length <= 9`
  * `digits[i].length == 1`
  * `digits[i]` is a digit from `'1'` to `'9'`.
  * All the values in `digits` are **unique**.
  * `digits` is sorted in **non-decreasing** order.
  * `1 <= n <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0902_NumbersAtMostNGivenDigitSet_Approach1_test.py`](../../../../../../test/python/dp/lc_0902_numbers_at_most_n_given_digit_set/Solution0902_NumbersAtMostNGivenDigitSet_Approach1_test.py) · [`Solution0902_NumbersAtMostNGivenDigitSet_Approach2_test.py`](../../../../../../test/python/dp/lc_0902_numbers_at_most_n_given_digit_set/Solution0902_NumbersAtMostNGivenDigitSet_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0902_NumbersAtMostNGivenDigitSet_Approach1.py`](./Solution0902_NumbersAtMostNGivenDigitSet_Approach1.py)

```python
class Solution0902_NumbersAtMostNGivenDigitSet_Approach1:
    def atMostNGivenDigitSet(self, D, N):
        S = str(N)
        K = len(S)
        dp = [0] * K + [1]
        # dp[i] = total number of valid integers if N was "N[i:]"

        for i in xrange(K-1, -1, -1):
            # Compute dp[i]

            for d in D:
                if d < S[i]:
                    dp[i] += len(D) ** (K-i-1)
                elif d == S[i]:
                    dp[i] += dp[i+1]

        return dp[0] + sum(len(D) ** i for i in xrange(1, K))
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0902_NumbersAtMostNGivenDigitSet_Approach2.py`](./Solution0902_NumbersAtMostNGivenDigitSet_Approach2.py)

```python
class Solution0902_NumbersAtMostNGivenDigitSet_Approach2(object):
    def atMostNGivenDigitSet(self, D, N):
        B = len(D) # bijective-base B
        S = str(N)
        K = len(S)
        A = []  #  The largest valid number in bijective-base-B.

        for c in S:
            if c in D:
                A.append(D.index(c) + 1)
            else:
                i = bisect.bisect(D, c)
                A.append(i)
                # i = 1 + (largest index j with c >= D[j], or -1 if impossible)
                if i == 0:
                    # subtract 1
                    for j in xrange(len(A) - 1, 0, -1):
                        if A[j]: break
                        A[j] += B
                        A[j-1] -= 1

                A.extend([B] * (K - len(A)))
                break

        ans = 0
        for x in A:
            ans = ans * B + x
        return ans
```
