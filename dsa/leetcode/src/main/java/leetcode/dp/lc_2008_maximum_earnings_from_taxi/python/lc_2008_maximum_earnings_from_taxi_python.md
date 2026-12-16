[← Back to Dynamic Programming](../../README.md)

# 🧩 #2008 — Maximum Earnings From Taxi (Python)

## 📖 Problem Statement

There are `n` points on a road you are driving your taxi on. The `n` points on the road are labeled from `1` to `n` in the direction you are going, and you want to drive from point `1` to point `n` to make money by picking up passengers. You cannot change the direction of the taxi.

The passengers are represented by a **0-indexed** 2D integer array `rides`, where `rides[i] = [start_i, end_i, tip_i]` denotes the `i^th` passenger requesting a ride from point `start_i` to point `end_i` who is willing to give a `tip_i` dollar tip.

For**each** passenger `i` you pick up, you **earn** `end_i - start_i + tip_i` dollars. You may only drive **at most one** passenger at a time.

Given `n` and `rides`, return _the**maximum** number of dollars you can earn by picking up the passengers optimally._

**Note:** You may drop off a passenger and pick up a different passenger at the same point.

**Example 1:**
    
    
    **Input:** n = 5, rides = [_[2,5,4]_ ,[1,5,1]]
    **Output:** 7
    **Explanation:** We can pick up passenger 0 to earn 5 - 2 + 4 = 7 dollars.
    

**Example 2:**
    
    
    **Input:** n = 20, rides = [[1,6,1],_[3,10,2]_ ,_[10,12,3]_ ,[11,12,2],[12,15,2],_[13,18,1]_]
    **Output:** 20
    **Explanation:** We will pick up the following passengers:
    - Drive passenger 1 from point 3 to point 10 for a profit of 10 - 3 + 2 = 9 dollars.
    - Drive passenger 2 from point 10 to point 12 for a profit of 12 - 10 + 3 = 5 dollars.
    - Drive passenger 5 from point 13 to point 18 for a profit of 18 - 13 + 1 = 6 dollars.
    We earn 9 + 5 + 6 = 20 dollars in total.

**Constraints:**

  * `1 <= n <= 10^5`
  * `1 <= rides.length <= 3 * 10^4`
  * `rides[i].length == 3`
  * `1 <= start_i < end_i <= n`
  * `1 <= tip_i <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2008_MaximumEarningsFromTaxi_Approach1_test.py`](../../../../../../test/python/dp/lc_2008_maximum_earnings_from_taxi/Solution2008_MaximumEarningsFromTaxi_Approach1_test.py) · [`Solution2008_MaximumEarningsFromTaxi_Approach2_test.py`](../../../../../../test/python/dp/lc_2008_maximum_earnings_from_taxi/Solution2008_MaximumEarningsFromTaxi_Approach2_test.py)

### 🐍 Python 1: Python - Longest Path in DAG, Simple Solution — [`Solution2008_MaximumEarningsFromTaxi_Approach1.py`](./Solution2008_MaximumEarningsFromTaxi_Approach1.py)

#### 📝 Explanation

My approach is slower than others, but intuitive. Our goal is to set the problem as a graph question. The graph will be a DAG, and as a result we can efficiently calculate the longest weighted path. When visiting a point, we update its neighbors to have the maximum possible earnings upon reaching that point.

The only caveat to the problem is that we can accumulate our earnings even without a direct path. For instance, we can keep our earnings from point 12 to point 13, even if there is no ride marking an edge between the two. We can account for this by keeping track of the largest earnings we have seen before our current point, and adding those earnings to the current point if greater.

_Explanation source: [original post](https://leetcode.com/problems/maximum-earnings-from-taxi/solutions/5569970/)_

```python
class Solution2008_MaximumEarningsFromTaxi_Approach1:
    def maxTaxiEarnings(self, n: int, rides: List[List[int]]) -> int:
        g = defaultdict(list)
        for start, end, tip in rides:
            g[start].append((end, end - start + tip))
        profit = defaultdict(int)
        prev_best = 0
        for u in range(1, n + 1):
            prev_best = max(prev_best, profit[u])
            profit[u] = prev_best
            for v, w in g[u]:
                profit[v] = max(profit[v], profit[u] + w)
        return prev_best
```

### 🐍 Python 2: Simple Python Solution - Beats 100% — [`Solution2008_MaximumEarningsFromTaxi_Approach2.py`](./Solution2008_MaximumEarningsFromTaxi_Approach2.py)

```python
from bisect import bisect_right

class Solution2008_MaximumEarningsFromTaxi_Approach2:
    def maxTaxiEarnings(self, n: int, rides: list[list[int]]) -> int:
        rides.sort(key=lambda x: x[1])
        ends = []
        dp = []
        for start, end, tip in rides:
            earn = end - start + tip
            idx = bisect_right(ends, start) - 1
            if idx >= 0:
                earn += dp[idx]
            if dp:
                dp.append(max(dp[-1], earn))
            else:
                dp.append(earn)
            ends.append(end)
        return dp[-1] if dp else 0
```
