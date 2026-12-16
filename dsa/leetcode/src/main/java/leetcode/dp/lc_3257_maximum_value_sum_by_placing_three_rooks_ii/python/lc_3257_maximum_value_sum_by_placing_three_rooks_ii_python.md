[← Back to Dynamic Programming](../../README.md)

# 🧩 #3257 — Maximum Value Sum by Placing Three Rooks II (Python)

## 📖 Problem Statement

You are given a `m x n` 2D array `board` representing a chessboard, where `board[i][j]` represents the **value** of the cell `(i, j)`.

Rooks in the **same** row or column **attack** each other. You need to place _three_ rooks on the chessboard such that the rooks **do not** **attack** each other.

Return the **maximum** sum of the cell **values** on which the rooks are placed.

**Example 1:**

**Input:** board = [[-3,1,1,1],[-3,1,-3,1],[-3,2,1,1]]

**Output:** 4

**Explanation:**

![](../java/images/lc_3257_maximum_value_sum_by_placing_three_rooks_ii_img1.png)

We can place the rooks in the cells `(0, 2)`, `(1, 3)`, and `(2, 1)` for a sum of `1 + 1 + 2 = 4`.

**Example 2:**

**Input:** board = [[1,2,3],[4,5,6],[7,8,9]]

**Output:** 15

**Explanation:**

We can place the rooks in the cells `(0, 0)`, `(1, 1)`, and `(2, 2)` for a sum of `1 + 5 + 9 = 15`.

**Example 3:**

**Input:** board = [[1,1,1],[1,1,1],[1,1,1]]

**Output:** 3

**Explanation:**

We can place the rooks in the cells `(0, 2)`, `(1, 1)`, and `(2, 0)` for a sum of `1 + 1 + 1 = 3`.

**Constraints:**

  * `3 <= m == board.length <= 500`
  * `3 <= n == board[i].length <= 500`
  * `-10^9 <= board[i][j] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3257_MaximumValueSumByPlacingThreeRooksIi_test.py`](../../../../../../test/python/dp/lc_3257_maximum_value_sum_by_placing_three_rooks_ii/Solution3257_MaximumValueSumByPlacingThreeRooksIi_test.py)

### 🐍 Python 1: Python (Simple Heap) — [`Solution3257_MaximumValueSumByPlacingThreeRooksIi.py`](./Solution3257_MaximumValueSumByPlacingThreeRooksIi.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-value-sum-by-placing-three-rooks-ii/solutions/7517363/)_

```python
class Solution3257_MaximumValueSumByPlacingThreeRooksIi:
    def maximumValueSum(self, board):
        m, n = len(board), len(board[0])

        rows, cols = [], []

        for i in range(m):
            rows += nlargest(3,[(board[i][j],i,j) for j in range(n)])

        for j in range(n):
            cols += nlargest(3,[(board[i][j],i,j) for i in range(m)])


        res = nlargest(12,set(rows) & set(cols))

        max_val = float("-inf")

        for x,y,z in combinations(res,3):
            if len({x[1],y[1],z[1]}) == 3 and len({x[2],y[2],z[2]}) == 3:
                max_val = max(max_val,x[0]+y[0]+z[0])

        return max_val
```
