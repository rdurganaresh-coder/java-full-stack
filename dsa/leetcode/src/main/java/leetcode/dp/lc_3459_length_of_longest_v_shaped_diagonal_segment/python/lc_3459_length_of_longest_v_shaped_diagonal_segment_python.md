[← Back to Dynamic Programming](../../README.md)

# 🧩 #3459 — Length of Longest V-Shaped Diagonal Segment (Python)

## 📖 Problem Statement

You are given a 2D integer matrix `grid` of size `n x m`, where each element is either `0`, `1`, or `2`.

A **V-shaped diagonal segment** is defined as:

  * The segment starts with `1`.
  * The subsequent elements follow this infinite sequence: `2, 0, 2, 0, ...`.
  * The segment: 
    * Starts **along** a diagonal direction (top-left to bottom-right, bottom-right to top-left, top-right to bottom-left, or bottom-left to top-right).
    * Continues the**sequence** in the same diagonal direction.
    * Makes**at most one clockwise 90-degree****turn** to another diagonal direction while **maintaining** the sequence.



Return the **length** of the **longest** **V-shaped diagonal segment**. If no valid segment _exists_ , return 0.

**Example 1:**

**Input:** grid = [[2,2,1,2,2],[2,0,2,2,0],[2,0,1,1,0],[1,0,2,2,2],[2,0,0,2,2]]

**Output:** 5

**Explanation:**

![](../java/images/lc_3459_length_of_longest_v_shaped_diagonal_segment_img1.jpg)

The longest V-shaped diagonal segment has a length of 5 and follows these coordinates: `(0,2) → (1,3) → (2,4)`, takes a **90-degree clockwise turn** at `(2,4)`, and continues as `(3,3) → (4,2)`.

**Example 2:**

**Input:** grid = [[2,2,2,2,2],[2,0,2,2,0],[2,0,1,1,0],[1,0,2,2,2],[2,0,0,2,2]]

**Output:** 4

**Explanation:**

**![](../java/images/lc_3459_length_of_longest_v_shaped_diagonal_segment_img2.jpg)**

The longest V-shaped diagonal segment has a length of 4 and follows these coordinates: `(2,3) → (3,2)`, takes a **90-degree clockwise turn** at `(3,2)`, and continues as `(2,1) → (1,0)`.

**Example 3:**

**Input:** grid = [[1,2,2,2,2],[2,2,2,2,0],[2,0,0,0,0],[0,0,2,2,2],[2,0,0,2,0]]

**Output:** 5

**Explanation:**

**![](../java/images/lc_3459_length_of_longest_v_shaped_diagonal_segment_img3.jpg)**

The longest V-shaped diagonal segment has a length of 5 and follows these coordinates: `(0,0) → (1,1) → (2,2) → (3,3) → (4,4)`.

**Example 4:**

**Input:** grid = [[1]]

**Output:** 1

**Explanation:**

The longest V-shaped diagonal segment has a length of 1 and follows these coordinates: `(0,0)`.

**Constraints:**

  * `n == grid.length`
  * `m == grid[i].length`
  * `1 <= n, m <= 500`
  * `grid[i][j]` is either `0`, `1` or `2`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach1_test.py`](../../../../../../test/python/dp/lc_3459_length_of_longest_v_shaped_diagonal_segment/Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach1_test.py) · [`Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach2_test.py`](../../../../../../test/python/dp/lc_3459_length_of_longest_v_shaped_diagonal_segment/Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach2_test.py) · [`Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach3_test.py`](../../../../../../test/python/dp/lc_3459_length_of_longest_v_shaped_diagonal_segment/Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach1.py`](./Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach1.py)

```python
class Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach1:
    def lenOfVDiagonal(self, grid: List[List[int]]) -> int:
        DIRS = [(1, 1), (1, -1), (-1, -1), (-1, 1)]
        m, n = len(grid), len(grid[0])

        @cache
        def dfs(cx, cy, direction, turn, target):
            nx, ny = cx + DIRS[direction][0], cy + DIRS[direction][1]
            # If it goes beyond the boundary or the next node's value is not the target value, then return
            if nx < 0 or ny < 0 or nx >= m or ny >= n or grid[nx][ny] != target:
                return 0
            turn_int = 1 if turn else 0
            # Continue walking in the original direction.
            max_step = dfs(nx, ny, direction, turn, 2 - target)
            if turn:
                # Clockwise rotate 90 degrees turn
                max_step = max(
                    max_step,
                    dfs(nx, ny, (direction + 1) % 4, False, 2 - target),
                )
            return max_step + 1

        res = 0
        for i in range(m):
            for j in range(n):
                if grid[i][j] == 1:
                    for direction in range(4):
                        res = max(res, dfs(i, j, direction, True, 2) + 1)
        return res
```

### 🐍 Python 2: Longest V-Shaped Diagonal Path in Segment | Most Efficient | Beat 100% | Java | Python | C++ | Rust — [`Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach2.py`](./Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We want to find the longest "V-shaped" diagonal path in a grid.

- A valid path alternates between 1 and 2.

- It must move diagonally (↘️, ↙️, ↖️, ↗️).

- At most one turn is allowed (making the “V” shape).

- The goal is to maximize the path length.

**Problem Explanation**

We are given an n × m grid filled with numbers 0, 1, or 2.
We want to find the longest V-shaped diagonal path that:

1. Starts with 1.

2. Follows the repeating sequence:

  > 1 → 2 → 0 → 2 → 0 → ...

3. Moves along a diagonal direction:

- ↘ (down-right)

- ↙ (down-left)

- ↖ (up-left)

- ↗ (up-right)

4. Can make at most one 90° clockwise turn into another diagonal direction.
(That’s what creates the V shape).
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Start from each cell (i, j) that has value 1.

2. Try all 4 diagonal directions as starting directions.

- ↘️, ↙️, ↖️, ↗️

3. Use DFS with memoization:

- Move to the next cell in the current diagonal direction.

- Alternate between 1 → 2 → 1 → 2 ....

- If a turn is available (canTurn = 1), allow exactly one change of direction.

4. Store results in memo[i][j][mask] where:

- i, j → position

- mask = (direction << 1) | canTurn (compressed state)

5. Track the maximum path length.
**Complexity**

- Time complexity: O(m * n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(m * n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/length-of-longest-v-shaped-diagonal-segment/solutions/7126195/)_

```python
class Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach2:
    DIRS = [(1, 1), (1, -1), (-1, -1), (-1, 1)]

    def lenOfVDiagonal(self, grid):
        m, n = len(grid), len(grid[0])
        memo = [[[0] * (1 << 3) for _ in range(n)] for _ in range(m)]
        ans = 0

        for i in range(m):
            for j in range(n):
                if grid[i][j] != 1:
                    continue
                maxs = [m - i, j + 1, i + 1, n - j]
                for k in range(4):
                    if maxs[k] > ans:
                        ans = max(ans, self.dfs(i, j, k, 1, 2, grid, memo) + 1)
        return ans

    def dfs(self, i, j, k, canTurn, target, grid, memo):
        m, n = len(grid), len(grid[0])
        i += self.DIRS[k][0]
        j += self.DIRS[k][1]
        if i < 0 or i >= m or j < 0 or j >= n or grid[i][j] != target:
            return 0

        mask = (k << 1) | canTurn
        if memo[i][j][mask] > 0:
            return memo[i][j][mask]

        res = self.dfs(i, j, k, canTurn, 2 - target, grid, memo)
        if canTurn == 1:
            maxs = [m - i - 1, j, i, n - j - 1]
            nk = (k + 1) % 4
            if maxs[nk] > res:
                res = max(res, self.dfs(i, j, nk, 0, 2 - target, grid, memo))
        memo[i][j][mask] = res + 1
        return memo[i][j][mask]
```

### 🐍 Python 3: DP+ recursive DFS or iteration||Beats 100% — [`Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach3.py`](./Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Provide 2 approaches, 1 is top-down design, other is bottom-up design.
C++ & Py3 are made; C code has the elapsed time 49ms beating 100%
[Explaining the iterative approach, please turn on English subtitles if necessary]
The V-shaped path can define the V-shaped distance ( not considering  the condition on 1,2,0,2,0...)as
$ \max(|a-i|,|b-j|)$ where $(a, b) & (i, j)$ are 2 cells with $a+b\equiv i+j \pmod{2}$.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare global variable `int d[5] = {1, 1, -1, -1, 1}` which can be used to standard for directions `(1,1),(1,-1),(-1, -1),(-1, 1)` by the cyclic moves.
2. For the recursive DP, declare `dp[500][500][4][2]` where `dp[i][j][dir][turn]` denotes the max length of V-path for position `(i, j)` in direction `dir` & `turn=0` denotes this path has no turn, `turn=1` has turned 90 degree clockwise somewhere.
3. define `bool isOutSide(int i, int j)` to check whether `(i, j)` is outside of the grid
4. define the recursive function `int dfs(int i, int j, int dir, bool turn, int nxt, vector<vector<int>>& grid)` to compute the value `dp[i][j][dir][turn]` as follows

5. in `lenOfVDiagonal` let `n=grid.size(), m=grid[0].size()`
6. fill `dp` with -1
7. Use a loop to finish the job to give `ans`

8. 2nd approach is the iterative one where 3D state matrix `dp[i][j][dir]` denote the max V-shaped dist to `(i, j)` with direction `dir`
9. Proceed 4 passes to compute  `dp[n][m][4]`
10. for each `(i,j)` with `grid[i][j]==1` to proceed the following procedure:

11. Add a python version for the iterative approach.
12. C code uses iterative implementation; the GCC complier for C has better performance than the one for C++.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(nm)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(nm)$
**Code|DFS |C++ 109ms Beats 95.72%**

**bottom-up iteration|C 49ms beats 100%|C++63ms Beats 97.33%**

_Explanation source: [original post](https://leetcode.com/problems/length-of-longest-v-shaped-diagonal-segment/solutions/7126168/)_

```python
class Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach3:
    def lenOfVDiagonal(self, grid: List[List[int]]) -> int:
        d=(1,1,-1,-1,1) #tuple is faster
        n, m=len(grid), len(grid[0])
        def isOutSide(i, j):
            return i<0 or i>=n or j<0 or j>=m
        zero=[0]*4
        dp=[[zero[:] for _ in range(m)] for _ in range(n)]
        for i in range(n-2, -1, -1):
            for j in range(m-2, -1, -1):
                if (grid[i+1][j+1]^2)==grid[i][j]:
                    dp[i][j][0]=1+dp[i+1][j+1][0]
            for j in range(1, m):
                if (grid[i+1][j-1]^2)==grid[i][j]:
                    dp[i][j][1]=1+dp[i+1][j-1][1]

        for i in range(1, n):
            for j in range(1, m):
                if (grid[i-1][j-1]^2)==grid[i][j]:
                    dp[i][j][2]=1+dp[i-1][j-1][2]
            for j in range(m-2, -1, -1):
                if (grid[i-1][j+1]^2)==grid[i][j]:
                    dp[i][j][3]=1+dp[i-1][j+1][3]
        ans=0
        for i, row in enumerate(grid):
            for j, x in enumerate(row):
                if grid[i][j]==1:
                    ans=max(ans, 1)
                    for dir in range(4):
                        s=i+d[dir]
                        t=j+d[dir+1]
                        if isOutSide(s, t) or grid[s][t]!=2:
                            continue
                        newDir=(dir+1)&3
                        cnt=1
                        while not isOutSide(s, t) and grid[s][t]==((cnt&1)<<1):
                            ans=max(ans,cnt+dp[s][t][newDir]+1)
                            cnt+=1
                            s+=d[dir]
                            t+=d[dir+1]
        return ans
```
