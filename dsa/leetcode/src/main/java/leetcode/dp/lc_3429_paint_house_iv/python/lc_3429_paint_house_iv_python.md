[← Back to Dynamic Programming](../../README.md)

# 🧩 #3429 — Paint House IV (Python)

## 📖 Problem Statement

You are given an **even** integer `n` representing the number of houses arranged in a straight line, and a 2D array `cost` of size `n x 3`, where `cost[i][j]` represents the cost of painting house `i` with color `j + 1`.

The houses will look **beautiful** if they satisfy the following conditions:

  * No **two** adjacent houses are painted the same color.
  * Houses **equidistant** from the ends of the row are **not** painted the same color. For example, if `n = 6`, houses at positions `(0, 5)`, `(1, 4)`, and `(2, 3)` are considered equidistant.



Return the **minimum** cost to paint the houses such that they look **beautiful**.

**Example 1:**

**Input:** n = 4, cost = [[3,5,7],[6,2,9],[4,8,1],[7,3,5]]

**Output:** 9

**Explanation:**

The optimal painting sequence is `[1, 2, 3, 2]` with corresponding costs `[3, 2, 1, 3]`. This satisfies the following conditions:

  * No adjacent houses have the same color.
  * Houses at positions 0 and 3 (equidistant from the ends) are not painted the same color `(1 != 2)`.
  * Houses at positions 1 and 2 (equidistant from the ends) are not painted the same color `(2 != 3)`.



The minimum cost to paint the houses so that they look beautiful is `3 + 2 + 1 + 3 = 9`.

**Example 2:**

**Input:** n = 6, cost = [[2,4,6],[5,3,8],[7,1,9],[4,6,2],[3,5,7],[8,2,4]]

**Output:** 18

**Explanation:**

The optimal painting sequence is `[1, 3, 2, 3, 1, 2]` with corresponding costs `[2, 8, 1, 2, 3, 2]`. This satisfies the following conditions:

  * No adjacent houses have the same color.
  * Houses at positions 0 and 5 (equidistant from the ends) are not painted the same color `(1 != 2)`.
  * Houses at positions 1 and 4 (equidistant from the ends) are not painted the same color `(3 != 1)`.
  * Houses at positions 2 and 3 (equidistant from the ends) are not painted the same color `(2 != 3)`.



The minimum cost to paint the houses so that they look beautiful is `2 + 8 + 1 + 2 + 3 + 2 = 18`.

**Constraints:**

  * `2 <= n <= 10^5`
  * `n` is even.
  * `cost.length == n`
  * `cost[i].length == 3`
  * `0 <= cost[i][j] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3429_PaintHouseIv_Approach1_test.py`](../../../../../../test/python/dp/lc_3429_paint_house_iv/Solution3429_PaintHouseIv_Approach1_test.py) · [`Solution3429_PaintHouseIv_Approach2_test.py`](../../../../../../test/python/dp/lc_3429_paint_house_iv/Solution3429_PaintHouseIv_Approach2_test.py) · [`Solution3429_PaintHouseIv_Approach3_test.py`](../../../../../../test/python/dp/lc_3429_paint_house_iv/Solution3429_PaintHouseIv_Approach3_test.py)

### 🐍 Python 1: ⭐️Simple DP solution ✅  with explanation || Recursive DP || Beats 100% || C++ | Java | python — [`Solution3429_PaintHouseIv_Approach1.py`](./Solution3429_PaintHouseIv_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
It is a DP problem and given the constraints of 1e5, we need a solution of time complexity of linear or logarithmic time of it or smaller then both.

**Approach**

<!-- Describe your approach to solving the problem. -->
As the colour of houses equidistant from the end points cannot be same we need to maintain the state of the house $$i$$ while coloring the house $$n-i-1$$.

So doing this will require much more memory space and time. So we just traverse from $$i=0 $$to $$i=(n/2-1)$$. And while coloring the house $$i$$, we will also color the house $$n-i-1$$(the one equidistant from end point corresponding to $$i$$th house).

So for coloring the 2 houses at a time we need 2 colors which represent the color of adjacent i.e $$i-1$$th house for $$i$$th house and $$n-i$$th house for $$(n-i-1)$$th house.

Also there are only 3 possible colors, so total possible pairs of coloring 2 houses will be $$3*3=9$$. But at max only $$6$$ valid pairs will be there.So we can memoize the colors also.

**So we need 3 states of DP**

1. The current house number.
2. The left color of the $$i$$th house (which is adjacent to it).
3. The right color of the $$n-i-1$$th house (which is adjacent to it).

While coloring we select valid pairs only to avoid same adjacent coloring and same coloring for equidistant from end houses.

**This is the dp part**

**Complexity**

- Time complexity:**$$O(9n)$$**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
We traverse only once for each house so O(9*n)=(n).

 (*9 is because we will make at most 9 pairs of coloring. From this 9 pairs at most 6 pairs will only be possible).

- Space complexity:**$$O(16*n)$$**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
**$$O(n*4*4)=O(16*n)$$**

_Explanation source: [original post](https://leetcode.com/problems/paint-house-iv/solutions/6300947/)_

```python
class Solution3429_PaintHouseIv_Approach1:
    def __init__(self):
        self.dp = None

    def solve(self, c, l, r, i):
        n = len(c)
        if i >= n // 2:
            return 0

        if self.dp[i][l][r] != -1:
            return self.dp[i][l][r]

        left_choices = [j for j in range(3) if j != l]
        right_choices = [j for j in range(3) if j != r]

        ans = float('inf')

        for h in left_choices:
            for j in right_choices:
                if h == j:
                    continue
                cl = c[i][h]
                cr = c[n - i - 1][j]
                ans = min(ans, cl + cr + self.solve(c, h, j, i + 1))

        self.dp[i][l][r] = ans
        return ans

    def minCost(self, n, c):
        self.dp = [[[-1] * 4 for _ in range(4)] for _ in range(n // 2 + 1)]
        return self.solve(c, 3, 3, 0)
```

### 🐍 Python 2: Python | Beat 100% | Clean and Fast Code with Comments | Bottom-Up Dynamic Programming — [`Solution3429_PaintHouseIv_Approach2.py`](./Solution3429_PaintHouseIv_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Start to paint from the two ends, and paint toward the middle. We then can observe that this can be split into subproblems, so use dynamic programming.

**Approach**

<!-- Describe your approach to solving the problem. -->
`dp[i][j][k]`
* The minimum cost to paint both ends from 0 to i and from n - 1 to n - 1 - i.
* The i-th house is painted color j.
* The (n - 1 - i)-th house is painted color k.

We can simply enumerate all possible color combination of the current pair and the previous pair as there are only 3 colors.
The answer of the original problem would be the minimum value in `dp[n // 2]`.

**Complexity**

- Time complexity: $O(81 \times n / 2) = O(n)$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
    - Original: $O(9 \times n / 2) = O(n)$
    - Optimized: $O(9 \times 2) = O(1)$. (as we only need the previous pair's result to calculate the current pair)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Original Code**

**Space Optimized**

**Without Comments**

_Explanation source: [original post](https://leetcode.com/problems/paint-house-iv/solutions/6306079/)_

```python
class Solution3429_PaintHouseIv_Approach2:
    def minCost(self, n: int, cost: List[List[int]]) -> int:
        # dp[i][j][k]: 
        # The minimum cost to paint both ends from 0 to i and from n - 1 to n - 1 - i. 
        # The i-th house is painted color j.
        # The (n - 1 - i)-th house is painted color k.
        dp = [
            [[float("inf") for k in range(3)] for j in range(3)] for i in range(n // 2)
        ]

        # Paint from both ends toward middle.
        for i in range(n // 2):

            # Enumerate all possible color combinations
            for j in range(3):
                for k in range(3):

                    # Equidistant houses from the ends should have different color.
                    if j == k:
                        continue

                    dp[i][j][k] = cost[i][j] + cost[n - 1 - i][k]
                    if i != 0:
                        # Enumerate all possible color combination of previous pair,
                        # but adjacent houses should have different color.
                        dp[i][j][k] += min(
                            dp[i - 1][l][m]
                            for l in range(3)
                            for m in range(3)
                            if l != m and l != j and m != k
                        )

        return min(min(v) for v in dp[n // 2 - 1])
```

### 🐍 Python 3: Fold Cost in half + DP | Python — [`Solution3429_PaintHouseIv_Approach3.py`](./Solution3429_PaintHouseIv_Approach3.py)

#### 📝 Explanation

**Intuition**

Just fold the array in half to keep track of the houses that are equidistant from each other.

At each position `i` of this new cost array, where we now have two houses(equidistant), we pick color `x` for the first house and `y` for the second house such that:
- `x != y` : different colors for equidistant houses.
- `x != a` : where a is the color of the adjacent house to the first house
- `y != b` : where b is the color of the adjacent house to the second house.

_Explanation source: [original post](https://leetcode.com/problems/paint-house-iv/solutions/6301141/)_

```python
class Solution3429_PaintHouseIv_Approach3:
    def minCost(self, n: int, cost: List[List[int]]) -> int:
        n = len(cost)
        ncost = []
        for i in range(n // 2):
            ncost.append([cost[i], cost[n - i - 1]])
        cost = ncost

        n = n // 2

        @cache
        def recur(i, a, b):
            if i == n:
                return 0

            ans = 999999999999
            for x in range(3):
                for y in range(3):
                    if x != a and y != b and x != y:
                        ans = min(ans, cost[i][0][x] + cost[i][1][y] + recur(i + 1, x, y))
            return ans

        return recur(0, -1, -1)
```
