[← Back to Dynamic Programming](../../README.md)

# 🧩 #3393 — Count Paths With the Given XOR Value (Python)

## 📖 Problem Statement

You are given a 2D integer array `grid` with size `m x n`. You are also given an integer `k`.

Your task is to calculate the number of paths you can take from the top-left cell `(0, 0)` to the bottom-right cell `(m - 1, n - 1)` satisfying the following **constraints** :

  * You can either move to the right or down. Formally, from the cell `(i, j)` you may move to the cell `(i, j + 1)` or to the cell `(i + 1, j)` if the target cell _exists_.
  * The `XOR` of all the numbers on the path must be **equal** to `k`.



Return the total number of such paths.

Since the answer can be very large, return the result **modulo** `10^9 + 7`.

**Example 1:**

**Input:** grid = [[2, 1, 5], [7, 10, 0], [12, 6, 4]], k = 11

**Output:** 3

**Explanation:**

The 3 paths are:

  * `(0, 0) → (1, 0) → (2, 0) → (2, 1) → (2, 2)`
  * `(0, 0) → (1, 0) → (1, 1) → (1, 2) → (2, 2)`
  * `(0, 0) → (0, 1) → (1, 1) → (2, 1) → (2, 2)`



**Example 2:**

**Input:** grid = [[1, 3, 3, 3], [0, 3, 3, 2], [3, 0, 1, 1]], k = 2

**Output:** 5

**Explanation:**

The 5 paths are:

  * `(0, 0) → (1, 0) → (2, 0) → (2, 1) → (2, 2) → (2, 3)`
  * `(0, 0) → (1, 0) → (1, 1) → (2, 1) → (2, 2) → (2, 3)`
  * `(0, 0) → (1, 0) → (1, 1) → (1, 2) → (1, 3) → (2, 3)`
  * `(0, 0) → (0, 1) → (1, 1) → (1, 2) → (2, 2) → (2, 3)`
  * `(0, 0) → (0, 1) → (0, 2) → (1, 2) → (2, 2) → (2, 3)`



**Example 3:**

**Input:** grid = [[1, 1, 1, 2], [3, 0, 3, 2], [3, 0, 2, 2]], k = 10

**Output:** 0

**Constraints:**

  * `1 <= m == grid.length <= 300`
  * `1 <= n == grid[r].length <= 300`
  * `0 <= grid[r][c] < 16`
  * `0 <= k < 16`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3393_CountPathsWithTheGivenXorValue_Approach1_test.py`](../../../../../../test/python/dp/lc_3393_count_paths_with_the_given_xor_value/Solution3393_CountPathsWithTheGivenXorValue_Approach1_test.py) · [`Solution3393_CountPathsWithTheGivenXorValue_Approach2_test.py`](../../../../../../test/python/dp/lc_3393_count_paths_with_the_given_xor_value/Solution3393_CountPathsWithTheGivenXorValue_Approach2_test.py) · [`Solution3393_CountPathsWithTheGivenXorValue_Approach3_test.py`](../../../../../../test/python/dp/lc_3393_count_paths_with_the_given_xor_value/Solution3393_CountPathsWithTheGivenXorValue_Approach3_test.py)

### 🐍 Python 1: DP || O(m) Space — [`Solution3393_CountPathsWithTheGivenXorValue_Approach1.py`](./Solution3393_CountPathsWithTheGivenXorValue_Approach1.py)

#### 📝 Explanation

**Approach**

- From each cell `(i, j)`, you can either move right or down to explore paths to the destination.
- `curr` tracks the XOR value accumulated so far along the path.
- At each step, XOR the current grid value with `curr`.
- If `(i, j) = (n-1, m-1)` Bottom Right cell Reached, check if the accumulated XOR (curr) equals `k`. Return 1 if it matches k (valid path), 0 otherwise.

- Calculate paths by moving:
Right: `f(i, j + 1, curr)`
Down: `f(i + 1, j, curr)`
- Sum the results from both directions to get the total number of valid paths from `(i, j)`.
- Call `f(0, 0, 0)` [valid path from (0, 0) with xor = 0]

**Complexity**

- Time complexity: $$O(n*m*16) = O(n * m) $$

- Space complexity: $$O(n*m*16) = O(n * m)$$

**Bottom Up**

**Space Optimized**

_Explanation source: [original post](https://leetcode.com/problems/count-paths-with-the-given-xor-value/solutions/6171181/)_

```python
class Solution3393_CountPathsWithTheGivenXorValue_Approach1:
    def countPathsWithXorValue(self, grid: List[List[int]], k: int) -> int:
        mod = 1_000_000_007
        n = len(grid)
        m = len(grid[0])
        dp = [[[-1 for _ in range(20)] for _ in range(m)] for _ in range(n)]

        def f(i, j, curr):
            if i >= n or j >= m:
                return 0

            curr ^= grid[i][j]

            if i == n - 1 and j == m - 1:
                return 1 if curr == k else 0

            if dp[i][j][curr] != -1:
                return dp[i][j][curr]

            right = f(i, j + 1, curr) % mod
            down = f(i + 1, j, curr) % mod

            dp[i][j][curr] = (right + down) % mod
            return dp[i][j][curr]

        return f(0, 0, 0)
```

### 🐍 Python 2: Python3 || iterative solution with Counters  ||  T/S: 71% / 84% — [`Solution3393_CountPathsWithTheGivenXorValue_Approach2.py`](./Solution3393_CountPathsWithTheGivenXorValue_Approach2.py)

#### 📝 Explanation

[https://leetcode.com/problems/count-paths-with-the-given-xor-value/submissions/1484923775/](https://leetcode.com/problems/count-paths-with-the-given-xor-value/submissions/1484923775/)

I could be wrong, but I think that time complexity (assuming the grid max is 16) is *O*(*N* * *M*) and space complexity is *O*(*N*), in which *N, M*  ~ `m, n`.

_Explanation source: [original post](https://leetcode.com/problems/count-paths-with-the-given-xor-value/solutions/6172301/)_

```python
class Solution3393_CountPathsWithTheGivenXorValue_Approach2:
    def countPathsWithXorValue(self, grid: List[List[int]], k: int) -> int:

        def xor_update(num: int, ctr: Counter)-> Counter:

            res = Counter()
            for key in ctr:
                res[key ^ num]+= ctr[key]
            return res


        m, n = len(grid), len(grid[0])

        prev = [Counter([0])] * n
        for col in range(n):
            prev[col] = xor_update(grid[0][col], prev[col - 1])

        for row in range(1, m):
            curr = [Counter([0])] * n
            curr[0] = xor_update(grid[row][0], prev[0])

            for col in range(1, n):
                ctr = prev[col] + curr[col-1]
                curr[col] = xor_update(grid[row][col], ctr)

            prev = curr

        return prev[-1][k] % (10 ** 9 +7)
```

### 🐍 Python 3: Memoization — [`Solution3393_CountPathsWithTheGivenXorValue_Approach3.py`](./Solution3393_CountPathsWithTheGivenXorValue_Approach3.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
This is similar to 2435. Paths in Matrix Whose Sum Is Divisible by K
https://leetcode.com/problems/paths-in-matrix-whose-sum-is-divisible-by-k/solutions/6171535/memoization/
**1. Problem Analysis**
- Each move is either down or right.
- The XOR operation is applied to all numbers in the path from the top-left to the bottom-right.
- We aim to count paths where the final XOR equals k.

**2. Dynamic Programming with Memoization**
- To solve this efficiently, we use a recursive function with memoization to avoid redundant computations. The recursive function solve(i, j, curr_xor) computes the number of valid paths starting from cell (i, j) with the current XOR value curr_xor.

**3. Recursive Function**
**Base Case:**
- If the current cell is the bottom-right corner:
- Check if curr_xor ^ grid[i][j] == k.
- If true, return 1, else return 0.
- Boundary Conditions:If the current cell is out of bounds, return 0.
**Recursive Steps:**
- Move down to (i + 1, j) and update curr_xor.
- Move right to (i, j + 1) and update curr_xor.
- Sum the results of both moves and take modulo

**4. Memoization**
- To optimize the solution, we store results of subproblems in a dictionary memo with the key (i, j, curr_xor). This avoids recalculating paths for the same state.

**using vectors**

**using unordered_map**

_Explanation source: [original post](https://leetcode.com/problems/count-paths-with-the-given-xor-value/solutions/6171302/)_

```python
class Solution3393_CountPathsWithTheGivenXorValue_Approach3:
    def countPathsWithXorValue(self, grid: List[List[int]], k: int) -> int:
        mod=10**9+7
        n = len(grid)
        m = len(grid[0])
        memo = {}


        def solve(i, j, curr_xor):
            if i == n - 1 and j == m - 1:
                if (grid[i][j] ^curr_xor) ==k:
                    return 1
                else:
                    return 0

            if i >= n or j >= m:
                return 0

            if (i, j, curr_xor) in memo:
                return memo[(i, j, curr_xor)]

            down = solve(i + 1, j, (curr_xor ^ grid[i][j]) )

            right = solve(i, j + 1, (curr_xor ^ grid[i][j]) )
            memo[(i, j, curr_xor)] = (down + right) % mod

            return memo[(i, j, curr_xor)]

        return solve(0, 0, 0)
```
