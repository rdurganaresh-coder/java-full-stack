[← Back to Binary Search](../../README.md)

# 🧩 #3413 — Maximum Coins From K Consecutive Bags (Python)

## 📖 Problem Statement

There are an infinite amount of bags on a number line, one bag for each coordinate. Some of these bags contain coins.

You are given a 2D array `coins`, where `coins[i] = [l_i, r_i, c_i]` denotes that every bag from `l_i` to `r_i` contains `c_i` coins.

The segments that `coins` contain are non-overlapping.

You are also given an integer `k`.

Return the **maximum** amount of coins you can obtain by collecting `k` consecutive bags.

**Example 1:**

**Input:** coins = [[8,10,1],[1,3,2],[5,6,4]], k = 4

**Output:** 10

**Explanation:**

Selecting bags at positions `[3, 4, 5, 6]` gives the maximum number of coins: `2 + 0 + 4 + 4 = 10`.

**Example 2:**

**Input:** coins = [[1,10,3]], k = 2

**Output:** 6

**Explanation:**

Selecting bags at positions `[1, 2]` gives the maximum number of coins: `3 + 3 = 6`.

**Constraints:**

  * `1 <= coins.length <= 10^5`
  * `1 <= k <= 10^9`
  * `coins[i] == [l_i, r_i, c_i]`
  * `1 <= l_i <= r_i <= 10^9`
  * `1 <= c_i <= 1000`
  * The given segments are non-overlapping.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3413_MaximumCoinsFromKConsecutiveBags_Approach1_test.py`](../../../../../../test/python/binary_search/lc_3413_maximum_coins_from_k_consecutive_bags/Solution3413_MaximumCoinsFromKConsecutiveBags_Approach1_test.py) · [`Solution3413_MaximumCoinsFromKConsecutiveBags_Approach2_test.py`](../../../../../../test/python/binary_search/lc_3413_maximum_coins_from_k_consecutive_bags/Solution3413_MaximumCoinsFromKConsecutiveBags_Approach2_test.py) · [`Solution3413_MaximumCoinsFromKConsecutiveBags_Approach3_test.py`](../../../../../../test/python/binary_search/lc_3413_maximum_coins_from_k_consecutive_bags/Solution3413_MaximumCoinsFromKConsecutiveBags_Approach3_test.py)

### 🐍 Python 1: [Python3] binary search  — [`Solution3413_MaximumCoinsFromKConsecutiveBags_Approach1.py`](./Solution3413_MaximumCoinsFromKConsecutiveBags_Approach1.py)

#### 📝 Explanation

**Intuition**

This is essentially a line sweep problem. However, due to the large values, one cannot calcualte the numbers naively. Instead, we could leverage on prefix sum and binary search to make the calculations more efficiently.

**Approach**

We first sort `coins` and calculate the prefix sum of coins. Due to the nature that the coins are constant in a given interval, it is guaranteed that the desired interval of size `k` will have the entire left-most interval or right-most interval unless `k` is not enough to cover an entire interval. As a result, we can collect the right point of the candidate interval. Given an interval `[l, r]`, the points to be considered are `l+k-1` and `r`. The first corresponds to the interval being the left-most one and the second correcsponds to the interval being the right-most one.

In addition, we need a function to calculate the total number of points before a given point (say `x`). Using the prefix sum, this can be calculated in `log(N)` time. See the code for more detail.

**Complexity**

- Time complexity: `O(NlogN)`
- Space complexity: `O(N)`

_Explanation source: [original post](https://leetcode.com/problems/maximum-coins-from-k-consecutive-bags/solutions/6232062/)_

```python
class Solution3413_MaximumCoinsFromKConsecutiveBags_Approach1:
    def maximumCoins(self, coins: List[List[int]], k: int) -> int:
        coins.sort()
        ans = 0
        prefix = [0]
        vals = []
        for l, r, c in coins: 
            prefix.append(prefix[-1] + c*(r-l+1))
            vals.extend([l+k-1, r])

        def fn(x): 
            """Return """
            i = bisect_right(coins, x, key=lambda x: x[0])-1
            if i < 0: return 0 
            return prefix[i] + (min(x, coins[i][1]) - coins[i][0] + 1)*coins[i][2]

        return max(fn(r) - fn(r-k) for r in sorted(vals))
```

### 🐍 Python 2: [Python] Sliding Window — [`Solution3413_MaximumCoinsFromKConsecutiveBags_Approach2.py`](./Solution3413_MaximumCoinsFromKConsecutiveBags_Approach2.py)

#### 📝 Explanation

Let the intervals be $[l_i, r_i, w_i]$.

The final interval $\bold{I}$ must have $\bold{I}_\text{left} = l_i$ or $\bold{I}_\text{right} = r_i$.  We can deduce this by imagining we are sliding the interval left or right.  Only the intersection of $\bold{I}$ with the first or last intervals in $A$ will be affected.

To solve for $\bold{I}_\text{left} = l_i$, we can use a sliding window.  $\text{window}$ will be the sum of all $A[i:j]$.

To handle the $\bold{I}_\text{right} = r_i$ case, reflect everything and do it again.

_Explanation source: [original post](https://leetcode.com/problems/maximum-coins-from-k-consecutive-bags/solutions/6232234/)_

```python
class Solution3413_MaximumCoinsFromKConsecutiveBags_Approach2:
    def maximumCoins(self, A: List[List[int]], K: int) -> int:
        N = len(A)

        # Solve for all I with I.left = A[i].left
        def solve(A):
            A.sort()
            ans = window = j = 0

            # We are considering interval I = [l..l+K-1]
            for i, (l, r, c) in enumerate(A):
                # A[j] is fully in I
                while j + 1 < N and A[j + 1][0] < l + K:
                    lj, rj, cj = A[j]
                    window += (rj - lj + 1) * cj
                    j += 1

                # A[j] may be partially in I
                extra = 0
                if j < N and A[j][0] < l + K:
                    rightmost = min(l + K - 1, A[j][1])
                    length = rightmost - A[j][0] + 1
                    extra = length * A[j][2]

                ans = max(ans, window + extra)
                window -= (r - l + 1) * c

            return ans

        ans = solve(A)
        for i, (l, r, c) in enumerate(A):
            A[i] = [-r, -l, c]
        ans = max(ans, solve(A))
        return ans
```

### 🐍 Python 3: Python3 ||  iteration w/ helper       || T/S: 83% / 98% — [`Solution3413_MaximumCoinsFromKConsecutiveBags_Approach3.py`](./Solution3413_MaximumCoinsFromKConsecutiveBags_Approach3.py)

#### 📝 Explanation

[https://leetcode.com/problems/maximum-coins-from-k-consecutive-bags/submissions/1655080590/](https://leetcode.com/problems/maximum-coins-from-k-consecutive-bags/submissions/1655080590/)

I could be wrong, but I think that time complexity is *O*(*N* ^2) and space complexity is *O*(1), in which *N* ~ `len(coins)`.

_Explanation source: [original post](https://leetcode.com/problems/maximum-coins-from-k-consecutive-bags/solutions/6814936/)_

```python
class Solution3413_MaximumCoinsFromKConsecutiveBags_Approach3:
    def maximumCoins(self, coins: List[List[int]], k: int) -> int:

        def helper(left, rght, amnt):
            return max((rght - left + 1) * amnt, 0)


        coins.sort(key = lambda x: x[0])

        i, coinCnt, ans, n = 0, 0, 0, len(coins)
        iLeft, iRght, iAmnt = coins[0]


        for j, (jLeft, jRght, jAmnt) in enumerate(coins):

            while i < n and helper(coins[i][0], jRght, 1) >= k:    
                iLeft, iRght, iAmnt = coins[i]

                iPartial = max(0, helper(jLeft, iLeft + k-1, jAmnt))
                ans = max(coinCnt + iPartial,  ans) 

                coinCnt -= helper(*coins[i])
                i += 1


            coinCnt += helper(*coins[j])

            if i < n and coins[i][0] != iLeft:
                jPartial = max(0, helper(jRght, iRght + k-1, iAmnt))
                ans = max(coinCnt + jPartial, ans) 

        return max(ans, coinCnt)
```
