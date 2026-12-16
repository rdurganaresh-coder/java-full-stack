[← Back to Dynamic Programming](../../README.md)

# 🧩 #2110 — Number of Smooth Descent Periods of a Stock (Python)

## 📖 Problem Statement

You are given an integer array `prices` representing the daily price history of a stock, where `prices[i]` is the stock price on the `i^th` day.

A **smooth descent period** of a stock consists of **one or more contiguous** days such that the price on each day is **lower** than the price on the **preceding day** by **exactly** `1`. The first day of the period is exempted from this rule.

Return _the number of**smooth descent periods**_.

**Example 1:**
    
    
    **Input:** prices = [3,2,1,4]
    **Output:** 7
    **Explanation:** There are 7 smooth descent periods:
    [3], [2], [1], [4], [3,2], [2,1], and [3,2,1]
    Note that a period with one day is a smooth descent period by the definition.
    

**Example 2:**
    
    
    **Input:** prices = [8,6,7,7]
    **Output:** 4
    **Explanation:** There are 4 smooth descent periods: [8], [6], [7], and [7]
    Note that [8,6] is not a smooth descent period as 8 - 6 ≠ 1.
    

**Example 3:**
    
    
    **Input:** prices = [1]
    **Output:** 1
    **Explanation:** There is 1 smooth descent period: [1]
    

**Constraints:**

  * `1 <= prices.length <= 10^5`
  * `1 <= prices[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach1_test.py`](../../../../../../test/python/dp/lc_2110_number_of_smooth_descent_periods_of_a_stock/Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach1_test.py) · [`Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach2_test.py`](../../../../../../test/python/dp/lc_2110_number_of_smooth_descent_periods_of_a_stock/Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach2_test.py) · [`Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach3_test.py`](../../../../../../test/python/dp/lc_2110_number_of_smooth_descent_periods_of_a_stock/Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach1.py`](./Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach1.py)

```python
class Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach1:
    def getDescentPeriods(self, prices: List[int]) -> int:
        n = len(prices)
        res = 1  # total number of smooth descending periods, initial value is dp[0]
        prev = 1  # total number of smooth descending periods ending with the previous element, initial value is dp[0]
        # traverse the array starting from 1, and update prev and the total res according to the recurrence relation
        for i in range(1, n):
            if prices[i] == prices[i - 1] - 1:
                prev += 1
            else:
                prev = 1
            res += prev
        return res
```

### 🐍 Python 2: 3 kinds of  branchless codes|beats 100% — [`Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach2.py`](./Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Fairly easy. 3 branchless solutions in different languages.
As Gauss was a school boy, he knew the arithmetic progression $\sum_i^ni=\frac{n(n+1)}{2}$. Applying this fact to implement 3rd C++.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Let `n=|prices|`
2. let `sum=1, des=1` be declared as long long
3. Proceed the loop

4. Use -1 mask to write a variant.
5. Add Py3
6. Add C code.
7. Add A Java code with tenary
8. Add a C++ by using Gauss' famous formula $\sum_i^ni=\frac{n(n+1)}{2}$
9. Add a Rust code
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Extra: $O(1)$
**Code|branchless C++ 0ms**

**-1 mask |C, C++ 0ms**

**Java|1ms beats 100%**

**using formula n(n+1)/2|C++ Rust 0ms**

**How to use -1 mask to achieve branchless code**

[The following video shows converting to a branchless code from an ordinary code with if-branches which solves [1513. Number of Substrings With Only 1s](https://leetcode.com/problems/number-of-substrings-with-only-1s/solutions/7351052/single-loopbeats-100-by-anwendeng-a9u4/). Please turn on the english subtitles if necessary]

_Explanation source: [original post](https://leetcode.com/problems/number-of-smooth-descent-periods-of-a-stock/solutions/7414321/)_

```python
class Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach2:
    def getDescentPeriods(self, prices: List[int]) -> int:
        sum, des, prev=0, 0, -1
        for x in prices:
            des=(-((x+1)==prev) & des)+1
            sum+=des
            prev=x
        return sum
```

### 🐍 Python 3: Python3 || Triangle numbers   || T/S: 85% / 90% — [`Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach3.py`](./Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach3.py)

#### 📝 Explanation

This problem is equivalent to:

*Given a list of integers, find the length n of each complete sequence in the list that is of consecutive, decreasing integers.* (For example 8,7,6,5 is such a sequence, and its length is 4.) *Return the sum of the nth Triangle numbers such sequences of length n for the list.* (For example, the 4th Triangle number is 1 + 2+ 3+ 4 = 4 * (4 + 1)//2 = 10.)

The details are left to the interested and capable reader.

[https://leetcode.com/problems/number-of-smooth-descent-periods-of-a-stock/submissions/1855802476/](https://leetcode.com/problems/number-of-smooth-descent-periods-of-a-stock/submissions/1855802476/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~ `len(prices)`.

_Explanation source: [original post](https://leetcode.com/problems/number-of-smooth-descent-periods-of-a-stock/solutions/7414324/)_

```python
class Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach3:
    def getDescentPeriods(self, prices: List[int]) -> int:

        tally, ans = 1, 0
        triangle = lambda x: x * (x + 1)//2

        for p1, p2 in pairwise(prices):
            if p1 - p2 == 1:
                tally+= 1
            else:
                ans+= triangle(tally)
                tally = 1

        ans+= triangle(tally)

        return  ans
```
