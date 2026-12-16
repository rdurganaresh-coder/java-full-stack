[← Back to Dynamic Programming](../../README.md)

# 🧩 #3519 — Count Numbers with Non-Decreasing Digits (Python)

## 📖 Problem Statement

You are given two integers, `l` and `r`, represented as strings, and an integer `b`. Return the count of integers in the inclusive range `[l, r]` whose digits are in **non-decreasing** order when represented in base `b`.

An integer is considered to have **non-decreasing** digits if, when read from left to right (from the most significant digit to the least significant digit), each digit is greater than or equal to the previous one.

Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** l = "23", r = "28", b = 8

**Output:** 3

**Explanation:**

  * The numbers from 23 to 28 in base 8 are: 27, 30, 31, 32, 33, and 34.
  * Out of these, 27, 33, and 34 have non-decreasing digits. Hence, the output is 3.



**Example 2:**

**Input:** l = "2", r = "7", b = 2

**Output:** 2

**Explanation:**

  * The numbers from 2 to 7 in base 2 are: 10, 11, 100, 101, 110, and 111.
  * Out of these, 11 and 111 have non-decreasing digits. Hence, the output is 2.



**Constraints:**

  * `1 <= l.length <= r.length <= 100`
  * `2 <= b <= 10`
  * `l` and `r` consist only of digits.
  * The value represented by `l` is less than or equal to the value represented by `r`.
  * `l` and `r` do not contain leading zeros.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3519_CountNumbersWithNonDecreasingDigits_Approach1_test.py`](../../../../../../test/python/dp/lc_3519_count_numbers_with_non_decreasing_digits/Solution3519_CountNumbersWithNonDecreasingDigits_Approach1_test.py) · [`Solution3519_CountNumbersWithNonDecreasingDigits_Approach2_test.py`](../../../../../../test/python/dp/lc_3519_count_numbers_with_non_decreasing_digits/Solution3519_CountNumbersWithNonDecreasingDigits_Approach2_test.py) · [`Solution3519_CountNumbersWithNonDecreasingDigits_Approach3_test.py`](../../../../../../test/python/dp/lc_3519_count_numbers_with_non_decreasing_digits/Solution3519_CountNumbersWithNonDecreasingDigits_Approach3_test.py)

### 🐍 Python 1: Python Easiest Solution — [`Solution3519_CountNumbersWithNonDecreasingDigits_Approach1.py`](./Solution3519_CountNumbersWithNonDecreasingDigits_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

Convert the number in of base b
Do the the simple Digit DP with prev num state

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-numbers-with-non-decreasing-digits/solutions/6644846/)_

```python
class Solution3519_CountNumbersWithNonDecreasingDigits_Approach1:
    def countNumbers(self, l: str, r: str, b: int) -> int:

        def convert(num, base):
            num = int(num)
            if num == 0:
                return '0'

            result = ""
            while num > 0:
                result = str(num % base) + result
                num //= base

            return result
        l =str(int(l)-1)
        l = convert(l,b)
        r = convert(r,b)
        @cache
        def dp(index,num,tight,limit,lowest):

            if index==len(num):

                return 1

            else:

                l = (int(num[index])+1) if tight else limit

                ans = 0 
                for x in range(lowest,l):

                    ans+=dp(index+1,num,tight and int(num[index])==x,limit,x)
                return ans 
        return (dp(0,r,True,b,0)-dp(0,l,True,b,0))%(10**9+7)
```

### 🐍 Python 2: Nothing fancy, just Digit DP general implementation — [`Solution3519_CountNumbersWithNonDecreasingDigits_Approach2.py`](./Solution3519_CountNumbersWithNonDecreasingDigits_Approach2.py)

#### 📝 Explanation

**Intuition**

Digit DP general implementation, compare it with my other solutions:
1. https://leetcode.com/problems/count-symmetric-integers/solutions/6642319/over-engineered-time-consumed-but-good-for-understanding-digit-dp-solution
2. https://leetcode.com/problems/count-the-number-of-powerful-integers/solutions/6646518/general-template-for-digit-dp-by-roadyto-3ccq
3. https://leetcode.com/problems/count-the-number-of-powerful-integers/solutions/6646521/nothing-fancy-just-general-digit-dp-by-r-7wrw

_Explanation source: [original post](https://leetcode.com/problems/count-numbers-with-non-decreasing-digits/solutions/6646522/)_

```python
class Solution3519_CountNumbersWithNonDecreasingDigits_Approach2:
    def countNumbers(self, l: str, r: str, b: int) -> int:
        self.MOD = int(1e9 + 7)
        l = self.to_base(int(l) - 1, b)
        r = self.to_base(int(r), b)
        return (self.count_upto_num(r, b) - self.count_upto_num(l, b) + self.MOD) % self.MOD

    def count_upto_num(self, num_arr, base):
        memo = [[[-1] * 2 for _ in range(10)] for _ in range(len(num_arr))]

        def digit_dp(idx, prev_digit, tight):
            if idx == len(num_arr):
                return 1
            if memo[idx][prev_digit][tight] != -1:
                return memo[idx][prev_digit][tight]
            min_digit = prev_digit
            max_digit = num_arr[idx] if tight else base - 1
            count = 0
            for digit in range(min_digit, max_digit + 1):
                count = (count + digit_dp(idx + 1, digit, tight and digit == max_digit)) % self.MOD
            memo[idx][prev_digit][tight] = count
            return count

        return digit_dp(0, 0, True)

    def to_base(self, num, base):
        if num == 0:
            return [0]
        num = int(num)
        result = deque()
        while num > 0:
            result.appendleft(num % base)
            num //= base
        return list(result)
```

### 🐍 Python 3: 2 DPs — [`Solution3519_CountNumbersWithNonDecreasingDigits_Approach3.py`](./Solution3519_CountNumbersWithNonDecreasingDigits_Approach3.py)

#### 📝 Explanation

**Intuition**

Rough explanation is we can count the answer with dp[r] - dp[l - 1] where dp[i] is the # of non-decreasing numbers for in the range [1,i]
**Complexity**

- Time complexity: $$O(n*n * b)$$ where n == r.length
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-numbers-with-non-decreasing-digits/solutions/7000927/)_

```python
MOD = 10**9 + 7

class Solution3519_CountNumbersWithNonDecreasingDigits_Approach3:
    def countNumbers(self, l: str, r: str, b: int) -> int:
        def base_b(x):
            res = ''

            while x:
                c = x % b
                x //= b
                res += str(c)

            return res[::-1]

        @cache
        def rec(idx, suf, pre, ws):
            if idx < 0:
                return 0

            ans = 0
            ceil = int(S[idx])
            if idx == 0:
                if suf:
                    ans += min(ceil, pre)
                else:
                    ans += min(ceil - 1, pre)

                return ans

            if suf:
                # continue on suf
                for i in range(1, min(pre, ceil) + 1):
                    ans += rec(idx - 1, True, i, ws) + 1

                # go off suf
                for i in range(ceil + 1, pre + 1):
                    ans += rec(idx - 1, i < ceil, i, ws) + 1

            else:
                # try all digits
                for i in range(1, pre + 1):
                    ans += rec(idx - 1, i < ceil, i, ws) + 1

            return ans % MOD

        l = base_b(int(l) - 1)
        r = base_b(int(r))

        def _format(s):
            if not s:
                return ''

            res = [s[0]]
            for i in range(1, len(s)):
                if res[-1] > s[i]:
                    nxt = s[i]
                    while res and res[-1] >= nxt:
                        nxt = res.pop()

                    idx = len(res)
                    c = int(s[idx]) - 1
                    if c:
                        res.append(str(c))
                    res.extend([str(b - 1) for _ in range(len(s) - idx - 1)])
                    break
                else:
                    res.append(s[i])

            return ''.join(res)

        S = _format(l)
        n = len(S)
        ans1 = rec(n - 1, True, b - 1, 1)

        S = _format(r)
        n = len(S)
        ans2 = rec(n - 1, True, b - 1, 2)

        return (ans2 - ans1) % MOD
```
