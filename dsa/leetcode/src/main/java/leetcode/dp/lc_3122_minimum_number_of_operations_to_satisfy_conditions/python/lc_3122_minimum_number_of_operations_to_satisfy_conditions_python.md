[← Back to Dynamic Programming](../../README.md)

# 🧩 #3122 — Minimum Number of Operations to Satisfy Conditions (Python)

## 📖 Problem Statement

You are given a 2D matrix `grid` of size `m x n`. In one **operation** , you can change the value of **any** cell to **any** non-negative number. You need to perform some **operations** such that each cell `grid[i][j]` is:

  * Equal to the cell below it, i.e. `grid[i][j] == grid[i + 1][j]` (if it exists).
  * Different from the cell to its right, i.e. `grid[i][j] != grid[i][j + 1]` (if it exists).



Return the **minimum** number of operations needed.

**Example 1:**

**Input:** grid = [[1,0,2],[1,0,2]]

**Output:** 0

**Explanation:**

**![](../java/images/lc_3122_minimum_number_of_operations_to_satisfy_conditions_img1.png)**

All the cells in the matrix already satisfy the properties.

**Example 2:**

**Input:** grid = [[1,1,1],[0,0,0]]

**Output:** 3

**Explanation:**

**![](../java/images/lc_3122_minimum_number_of_operations_to_satisfy_conditions_img2.png)**

The matrix becomes `[[1,0,1],[1,0,1]]` which satisfies the properties, by doing these 3 operations:

  * Change `grid[1][0]` to 1.
  * Change `grid[0][1]` to 0.
  * Change `grid[1][2]` to 1.



**Example 3:**

**Input:** grid = [[1],[2],[3]]

**Output:** 2

**Explanation:**

![](../java/images/lc_3122_minimum_number_of_operations_to_satisfy_conditions_img3.png)

There is a single column. We can change the value to 1 in each cell using 2 operations.

**Constraints:**

  * `1 <= n, m <= 1000`
  * `0 <= grid[i][j] <= 9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3122_MinimumNumberOfOperationsToSatisfyConditions_test.py`](../../../../../../test/python/dp/lc_3122_minimum_number_of_operations_to_satisfy_conditions/Solution3122_MinimumNumberOfOperationsToSatisfyConditions_test.py)

### 🐍 Python 1: Easy Pre-Process + Top-Down Memo | Matrix DP  — [`Solution3122_MinimumNumberOfOperationsToSatisfyConditions.py`](./Solution3122_MinimumNumberOfOperationsToSatisfyConditions.py)

#### 📝 Explanation

**Intuition**

The question want to make each column uniform (all cells in a column have the same value) while ensuring adjacent columns have different values. This transforms the problem into:
1. Column uniformity: For each column, we need to pick one value (0-9) and change all other cells to match it
2. Adjacent difference: No two adjacent columns can have the same chosen value

**Insights and Thinking Process**

- Notice that every row will be the same
- Think of this as a dynamic programming problem where we decide what value to assign to each column.
- For each column, calculate the cost of making all cells equal to each possible value (0-9)
- Use memoization to avoid recalculating the same subproblems

**Approach**

1. Preprocess costs: For each column and each possible value (0-9), calculate how many operations are needed to make all cells in that column equal to that value.
    - This is what the cost is doing
    - cost is a matrix where its dimention means cols x operations to make this cell this value
    - Example cost[2][5] means for column 2, the number of operation it takes to make every value 5
    - This should be the main difficuly of the question

2. Dynamic Programming: Use DP with memoization where:
    - dp(idx, prev) returns the minimum operations needed starting from column idx where the previous column was assigned value prev
    - For each column, try all possible values (0-9) except the previous column's value
    - Take the minimum cost among all valid choices

3. Base case: When we've processed all columns, return 0

4. Recurrence: dp(idx, prev) = min(dp(idx+1, number) + cost[idx][number]) for all valid numbers

**Complexity**

- Time complexity: $$O(rows * cols)$$
Time taken to construct the cost: $$O(rows * cols)$$
Time taken for the dp: $$O(10^2 * cols)$$
Since constrain say rows and cols takes a maximum value of 1000, so the time complexity will generally be dominated by the cost calculation
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(2 * 10 * cols)$$
Both cost and memo take this memory space
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-satisfy-conditions/solutions/6770998/)_

```python
class Solution3122_MinimumNumberOfOperationsToSatisfyConditions:
    def minimumOperations(self, grid: List[List[int]]) -> int:
        rows = len(grid)
        cols = len(grid[0])

        cost = [[rows] * 10 for _ in range(cols)]
        for r in range(rows):
            for c in range(cols):
                num = grid[r][c]
                cost[c][num] -= 1

        memo = {}
        def dp(idx, prev):
            key = (idx, prev)
            if idx >= len(cost):
                return 0
            if key in memo:
                return memo[key]

            res = float('inf')
            for number, count in enumerate(cost[idx]):
                if number == prev: continue
                res = min(res, dp(idx + 1, number) + count)

            memo[key] = res
            return res

        return dp(0, 10)
```
