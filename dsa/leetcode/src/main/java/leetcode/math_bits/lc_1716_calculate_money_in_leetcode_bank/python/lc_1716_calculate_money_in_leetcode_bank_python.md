[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1716 — Calculate Money in Leetcode Bank (Python)

## 📖 Problem Statement

Hercy wants to save money for his first car. He puts money in the Leetcode bank **every day**.

He starts by putting in `$1` on Monday, the first day. Every day from Tuesday to Sunday, he will put in `$1` more than the day before. On every subsequent Monday, he will put in `$1` more than the **previous Monday**.

Given `n`, return _the total amount of money he will have in the Leetcode bank at the end of the_`n^th` _day._

**Example 1:**
    
    
    **Input:** n = 4
    **Output:** 10
    **Explanation:** After the 4^th day, the total is 1 + 2 + 3 + 4 = 10.
    

**Example 2:**
    
    
    **Input:** n = 10
    **Output:** 37
    **Explanation:** After the 10^th day, the total is (1 + 2 + 3 + 4 + 5 + 6 + 7) + (2 + 3 + 4) = 37. Notice that on the 2^nd Monday, Hercy only puts in $2.
    

**Example 3:**
    
    
    **Input:** n = 20
    **Output:** 96
    **Explanation:** After the 20^th day, the total is (1 + 2 + 3 + 4 + 5 + 6 + 7) + (2 + 3 + 4 + 5 + 6 + 7 + 8) + (3 + 4 + 5 + 6 + 7 + 8) = 96.
    

**Constraints:**

  * `1 <= n <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1716_CalculateMoneyInLeetcodeBank_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1716_calculate_money_in_leetcode_bank/Solution1716_CalculateMoneyInLeetcodeBank_Approach1_test.py) · [`Solution1716_CalculateMoneyInLeetcodeBank_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1716_calculate_money_in_leetcode_bank/Solution1716_CalculateMoneyInLeetcodeBank_Approach2_test.py) · [`Solution1716_CalculateMoneyInLeetcodeBank_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1716_calculate_money_in_leetcode_bank/Solution1716_CalculateMoneyInLeetcodeBank_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1716_CalculateMoneyInLeetcodeBank_Approach1.py`](./Solution1716_CalculateMoneyInLeetcodeBank_Approach1.py)

```python
class Solution1716_CalculateMoneyInLeetcodeBank_Approach1:
    def totalMoney(self, n: int) -> int:
        ans = 0
        monday = 1

        while n > 0:
            for day in range(min(n, 7)):
                ans += monday + day

            n -= 7
            monday += 1

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1716_CalculateMoneyInLeetcodeBank_Approach2.py`](./Solution1716_CalculateMoneyInLeetcodeBank_Approach2.py)

```python
class Solution1716_CalculateMoneyInLeetcodeBank_Approach2:
    def totalMoney(self, n: int) -> int:
        k = n // 7
        F = 28
        L = 28 + (k - 1) * 7
        arithmetic_sum = k * (F + L) // 2

        monday = 1 + k
        final_week = 0
        for day in range(n % 7):
            final_week += monday + day

        return arithmetic_sum + final_week
```

### 🐍 Python 3: Arithmetic Progression O(1)|don't downvote intentionally — [`Solution1716_CalculateMoneyInLeetcodeBank_Approach3.py`](./Solution1716_CalculateMoneyInLeetcodeBank_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Heavy downvotes from the beginning. Several posts on the top disappear if under "top". It seems the downvote-attack to happen.
===
Arithmetic Progression done before.
Consider the arithmetic progression
$$
a, a+d, a+2d,\cdots, e=a+(r-1)d
$$
The sum is $\frac{(a+e)r}{2}$.
Add a Python 1-liner. C, Rust & Java codes are made.
**Approach**

[Please turn on English subtitles if necessary]

The 2nd version defines a function computing the sum for arithmetic progression

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
**Code |0ms**

**Python 1-liner|0ms**

**2nd C++ Version with function arithmeticProgression runs in 0ms & beats 100%**

_Explanation source: [original post](https://leetcode.com/problems/calculate-money-in-leetcode-bank/solutions/7298375/)_

```python
class Solution1716_CalculateMoneyInLeetcodeBank_Approach3:
    def totalMoney(self, n: int) -> int:
        q, r= divmod(n, 7)
        return 28*q+7*q*(q-1)//2+(2*q+r+1)*r//2
```
