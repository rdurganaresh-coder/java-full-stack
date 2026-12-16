[← Back to Dynamic Programming](../../README.md)

# 🧩 #3332 — Maximum Points Tourist Can Earn (Python)

## 📖 Problem Statement

You are given two integers, `n` and `k`, along with two 2D integer arrays, `stayScore` and `travelScore`.

A tourist is visiting a country with `n` cities, where each city is **directly** connected to every other city. The tourist's journey consists of **exactly** `k` **0-indexed** days, and they can choose **any** city as their starting point.

Each day, the tourist has two choices:

  * **Stay in the current city** : If the tourist stays in their current city `curr` during day `i`, they will earn `stayScore[i][curr]` points.
  * **Move to another city** : If the tourist moves from their current city `curr` to city `dest`, they will earn `travelScore[curr][dest]` points.



Return the **maximum** possible points the tourist can earn.

**Example 1:**

**Input:** n = 2, k = 1, stayScore = [[2,3]], travelScore = [[0,2],[1,0]]

**Output:** 3

**Explanation:**

The tourist earns the maximum number of points by starting in city 1 and staying in that city.

**Example 2:**

**Input:** n = 3, k = 2, stayScore = [[3,4,2],[2,1,2]], travelScore = [[0,2,1],[2,0,4],[3,2,0]]

**Output:** 8

**Explanation:**

The tourist earns the maximum number of points by starting in city 1, staying in that city on day 0, and traveling to city 2 on day 1.

**Constraints:**

  * `1 <= n <= 200`
  * `1 <= k <= 200`
  * `n == travelScore.length == travelScore[i].length == stayScore[i].length`
  * `k == stayScore.length`
  * `1 <= stayScore[i][j] <= 100`
  * `0 <= travelScore[i][j] <= 100`
  * `travelScore[i][i] == 0`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3332_MaximumPointsTouristCanEarn_Approach1_test.py`](../../../../../../test/python/dp/lc_3332_maximum_points_tourist_can_earn/Solution3332_MaximumPointsTouristCanEarn_Approach1_test.py) · [`Solution3332_MaximumPointsTouristCanEarn_Approach2_test.py`](../../../../../../test/python/dp/lc_3332_maximum_points_tourist_can_earn/Solution3332_MaximumPointsTouristCanEarn_Approach2_test.py) · [`Solution3332_MaximumPointsTouristCanEarn_Approach3_test.py`](../../../../../../test/python/dp/lc_3332_maximum_points_tourist_can_earn/Solution3332_MaximumPointsTouristCanEarn_Approach3_test.py)

### 🐍 Python 1: Python3 || 8 lines, dp  || T/S: 99% / 84% — [`Solution3332_MaximumPointsTouristCanEarn_Approach1.py`](./Solution3332_MaximumPointsTouristCanEarn_Approach1.py)

#### 📝 Explanation

Here's the intuition:

We iterate backwards through time with a pseudo 2D dp. Because the potential states of *day* - 1 depend only upon the the states of *day*, we only need two 1D arrays to execute the dp, which we reuse for each iteration.

From there, the logic just follows the problem description.

[https://leetcode.com/problems/maximum-points-tourist-can-earn/submissions/1457657830/](https://leetcode.com/problems/maximum-points-tourist-can-earn/submissions/1457657830/)

I could be wrong, but I think that time complexity is *O*(*K* * *N* ^2) and space complexity is *O*(*N*), in which *N* ~ `n` and *K* ~ `k`.

_Explanation source: [original post](https://leetcode.com/problems/maximum-points-tourist-can-earn/solutions/6063692/)_

```python
class Solution3332_MaximumPointsTouristCanEarn_Approach1:
    def maxScore(self, n: int, k: int, stayScore  : List[List[int]], 
                                       travelScore: List[List[int]]) -> int:

        curr, prev = [0] * n, [0] * n

        for day in range(k-1, -1, -1):

            for city in range(n):
                move = max(map(sum, zip(prev, travelScore[city])))
                stay = max(curr[city], prev[city] + stayScore[day][city])

                curr[city] = max(move, stay)

            prev, curr = curr, prev

        return max(prev)
```

### 🐍 Python 2: Easy Python Explanation + Video 🔥🔥🔥🔥🔥🔥🔥 — [`Solution3332_MaximumPointsTouristCanEarn_Approach2.py`](./Solution3332_MaximumPointsTouristCanEarn_Approach2.py)

```python
class Solution3332_MaximumPointsTouristCanEarn_Approach2:
    def maxScore(self, n: int, k: int, stayScore: List[List[int]], travelScore: List[List[int]]) -> int:
        # dp[i][j] => maximum score you can get if you are in city i, and it's the jth day
        # We will start with the last day.
        dp: list[list[int]] = [[0 for _ in range(k)] for _ in range(n)]

        # Initialization
        for i in range(n):
            # Staying
            dp[i][k-1] = max(
                dp[i][k-1],
                stayScore[k-1][i]
            )
            for other_city in range(n):
                # Travelling
                if i != other_city:
                    dp[i][k-1] = max(
                        dp[i][k-1],
                        travelScore[i][other_city]
                    )

        # Transitions
        for j in range(k-2, -1, -1):
            for i in range(n):
                # Staying
                dp[i][j] = max(
                    dp[i][j],
                    stayScore[j][i] + dp[i][j+1]
                )
                for other_city in range(n):
                    # Travelling
                    if i != other_city:
                        dp[i][j] = max(
                            dp[i][j],
                            travelScore[i][other_city] + dp[other_city][j+1]
                        )

        return max(dp[i][0] for i in range(n))
```

### 🐍 Python 3: Easy,Small,Well Explained, Beginner Friendly Solution , Recursive (memoization) , Top-down DP — [`Solution3332_MaximumPointsTouristCanEarn_Approach3.py`](./Solution3332_MaximumPointsTouristCanEarn_Approach3.py)

#### 📝 Explanation

**Approach**

---
**LET'S BECOME DORA THE EXPLORER - TOGETHER** 🎒🏕

---

Let's divide the problem into multiple parts:

1. As mentioned we can start from any position means our start can be any node:

2. **Our DP logic** : In normal english **Either I will stay or I will travel.**

**Complexity**

- Time complexity: $$O(n*k)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n*k)$$

_Explanation source: [original post](https://leetcode.com/problems/maximum-points-tourist-can-earn/solutions/6285764/)_

```python
import sys
sys.setrecursionlimit(10**8)

class Solution3332_MaximumPointsTouristCanEarn_Approach3:
    def maxScore(self, n: int, k: int, stayScore: List[List[int]], travelScore: List[List[int]]) -> int:
        @lru_cache(maxsize=None)
        def dpAns(currK,currN):
            if(currK == k):
                return 0
            #stay
            ans = stayScore[currK][currN]+dpAns(currK+1,currN) 
            # move
            for j in range(n):
                if(j != currN):
                    ans = max(ans, travelScore[currN][j]+dpAns(currK+1,j))
            return ans

        ans = 0
        dp = {}
        for i in range(n):
            ans = max(ans, dpAns(0,i))
        return ans
```
