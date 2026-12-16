[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1878 — Get Biggest Three Rhombus Sums in a Grid (Python)

## 📖 Problem Statement

You are given an `m x n` integer matrix `grid`​​​.

A **rhombus sum** is the sum of the elements that form **the** **border** of a regular rhombus shape in `grid`​​​. The rhombus must have the shape of a square rotated 45 degrees with each of the corners centered in a grid cell. Below is an image of four valid rhombus shapes with the corresponding colored cells that should be included in each **rhombus sum** :

![](../java/images/lc_1878_get_biggest_three_rhombus_sums_in_a_grid_img1.png)

Note that the rhombus can have an area of 0, which is depicted by the purple rhombus in the bottom right corner.

Return _the biggest three**distinct rhombus sums** in the _`grid` _in**descending order**_ _. If there are less than three distinct values, return all of them_.

**Example 1:**

![](../java/images/lc_1878_get_biggest_three_rhombus_sums_in_a_grid_img2.png)
    
    
    **Input:** grid = [[3,4,5,1,3],[3,3,4,2,3],[20,30,200,40,10],[1,5,5,4,1],[4,3,2,2,5]]
    **Output:** [228,216,211]
    **Explanation:** The rhombus shapes for the three biggest distinct rhombus sums are depicted above.
    - Blue: 20 + 3 + 200 + 5 = 228
    - Red: 200 + 2 + 10 + 4 = 216
    - Green: 5 + 200 + 4 + 2 = 211
    

**Example 2:**

![](../java/images/lc_1878_get_biggest_three_rhombus_sums_in_a_grid_img3.png)
    
    
    **Input:** grid = [[1,2,3],[4,5,6],[7,8,9]]
    **Output:** [20,9,8]
    **Explanation:** The rhombus shapes for the three biggest distinct rhombus sums are depicted above.
    - Blue: 4 + 2 + 6 + 8 = 20
    - Red: 9 (area 0 rhombus in the bottom right corner)
    - Green: 8 (area 0 rhombus in the bottom middle)
    

**Example 3:**
    
    
    **Input:** grid = [[7,7,7]]
    **Output:** [7]
    **Explanation:** All three possible rhombus sums are the same, so return [7].
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 50`
  * `1 <= grid[i][j] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach1_test.py`](../../../../../../test/python/heaps/lc_1878_get_biggest_three_rhombus_sums_in_a_grid/Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach1_test.py) · [`Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2_test.py`](../../../../../../test/python/heaps/lc_1878_get_biggest_three_rhombus_sums_in_a_grid/Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2_test.py) · [`Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach3_test.py`](../../../../../../test/python/heaps/lc_1878_get_biggest_three_rhombus_sums_in_a_grid/Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach1.py`](./Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach1.py)

```python
class Answer:
    def __init__(self):
        self.ans = [0, 0, 0]

    def put(self, x: int):
        _ans = self.ans

        if x > _ans[0]:
            _ans[0], _ans[1], _ans[2] = x, _ans[0], _ans[1]
        elif x != _ans[0] and x > _ans[1]:
            _ans[1], _ans[2] = x, _ans[1]
        elif x != _ans[0] and x != _ans[1] and x > _ans[2]:
            _ans[2] = x

    def get(self) -> List[int]:
        _ans = self.ans

        return [num for num in _ans if num != 0]


class Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach1:
    def getBiggestThree(self, grid: List[List[int]]) -> List[int]:
        m, n = len(grid), len(grid[0])
        sum1 = [[0] * (n + 2) for _ in range(m + 1)]
        sum2 = [[0] * (n + 2) for _ in range(m + 1)]

        for i in range(1, m + 1):
            for j in range(1, n + 1):
                sum1[i][j] = sum1[i - 1][j - 1] + grid[i - 1][j - 1]
                sum2[i][j] = sum2[i - 1][j + 1] + grid[i - 1][j - 1]

        ans = Answer()
        for i in range(m):
            for j in range(n):
                # a single cell is also a rhombus
                ans.put(grid[i][j])
                for k in range(i + 2, m, 2):
                    ux, uy = i, j
                    dx, dy = k, j
                    lx, ly = (i + k) // 2, j - (k - i) // 2
                    rx, ry = (i + k) // 2, j + (k - i) // 2

                    if ly < 0 or ry >= n:
                        break

                    ans.put(
                        (sum2[lx + 1][ly + 1] - sum2[ux][uy + 2])
                        + (sum1[rx + 1][ry + 1] - sum1[ux][uy])
                        + (sum1[dx + 1][dy + 1] - sum1[lx][ly])
                        + (sum2[dx + 1][dy + 1] - sum2[rx][ry + 2])
                        - (
                            grid[ux][uy]
                            + grid[dx][dy]
                            + grid[lx][ly]
                            + grid[rx][ry]
                        )
                    )

        return ans.get()
```

### 🐍 Python 2: Prefix Sums for diag, antidiag|beats 100% — [`Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2.py`](./Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
It can be done by using brute force.
But it would be better by using prefix sums to reduce the time complexity

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Define the global variables `diag`, `antid`

2. define the function `int rhombusSum(int i, int j, int d, vector<vector<int>>& grid)` which compute the sum of rhombus centered at (i, j) with distance d to 4 corners:

3. In `vector<int> getBiggestThree(vector<vector<int>>& grid)` let `m=|grid|` `n=|grid[0]|`
4. No need to reset the buffer for `diag`, ` antid`.
5. Trasverse the whole grid as follows:

6. Proceed the process to find the largest distinct  3 ones, say `x[0]>x[1]>x[2]`:

7. Proceed the correct format for the answer:

8. Add a Python code in the similar way.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(\min(m, n)mn)$ the major contribution is the triple loop for the process to find the largest distinct 3 ones
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(100\times 51)$
**Code|C++ 0ms beats 100%**

**Python|263ms Beats 95.19%**

_Explanation source: [original post](https://leetcode.com/problems/get-biggest-three-rhombus-sums-in-a-grid/solutions/7650960/)_

```python
diag=[[0]*51 for _ in range(100)]
antid=[[0]*51 for _ in range(100)]
OFFSET=50
class Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2:
    def getBiggestThree(self, grid: List[List[int]]) -> List[int]:
        def rhombusSum(i, j, d):
            if d==0: return grid[i][j]
            l, r, u, b=j-d, j+d, i-d, i+d
            i0, i1=u-j+OFFSET, i-l+OFFSET
            Sum=diag[i0][r+1]-diag[i0][j]
            Sum+=diag[i1][j+1]-diag[i1][l]

            j0, j1=u+j, b+j
            Sum+=antid[j0][i]-antid[j0][u+1]
            Sum+=antid[j1][b]-antid[j1][i+1]
            return Sum

        m, n=len(grid), len(grid[0])
        for i, row in enumerate(grid):
            for j, x in enumerate(row):
                i0, j0=i-j+OFFSET, i+j
                diag[i0][j+1]=diag[i0][j]+x
                antid[j0][i+1]=antid[j0][i]+x

        dM=min(m, n)>>1
        x=[-1]*3
        for d in range(dM+1):
            for i in range(d, m-d):
                for j in range(d, n-d):
                    y=rhombusSum(i, j, d)
                    if y==x[0] or y==x[1] or y==x[2]: continue
                    if y>x[0]:
                        x[2]=x[1]
                        x[1]=x[0]
                        x[0]=y
                    elif y>x[0]:
                        x[2]=x[1]
                        x[1]=x[0]
                        x[0]=y
                    elif y>x[1]:
                        x[2]=x[1]
                        x[1]=y
                    elif y>x[2]:
                        x[2]=y

        for i in range(2, -1, -1):
            if x[i]==-1: x.pop()

        return x
```

### 🐍 Python 3: Enumerate All Rhombus Borders with Diagonal Traversal — [`Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach3.py`](./Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach3.py)

#### 📝 Explanation

**Intuition**

A rhombus in the grid can be defined by a center cell and a radius k. The four corners of the rhombus are at distance k in the vertical and horizontal directions from the center. When k = 0, the rhombus is simply a single cell.

To compute rhombus sums, we iterate over every possible center in the grid and expand the radius as long as the rhombus stays inside the grid. For each valid rhombus, we sum only the border elements by traversing the four diagonal edges of the rhombus.

To keep only distinct sums and easily extract the largest values, we store all rhombus sums in a set. Finally, we take the largest three values from the set.

**Approach**

1. Let m and n be the number of rows and columns.
2. Use a set to store distinct rhombus sums.
3. Iterate through every cell (i, j) as the center of the rhombus.
4. Insert the radius 0 rhombus (single cell).
5. Expand radius k from 1 until the rhombus goes out of bounds.
6. For each radius:

   * Traverse the four borders:

     * Top to right
     * Right to bottom
     * Bottom to left
     * Left to top
   * Add the border elements to compute the rhombus sum.
7. Insert the sum into the set.
8. After processing all rhombuses, extract the largest three distinct values from the set.

**Complexity**

Time complexity:
O(m * n * min(m,n)^2)

Space complexity:
O(K) where K is the number of distinct rhombus sums stored in the set.

**Dry Run**

Example:

grid =

1 2 3
4 5 6
7 8 9

Center = (1,1)
Radius = 1

Cells on border:
Top = (0,1) -> 2
Right = (1,2) -> 6
Bottom = (2,1) -> 8
Left = (1,0) -> 4

Rhombus Sum =

2 + 6 + 8 + 4 = 20

All radius 0 rhombuses:

1,2,3,4,5,6,7,8,9

Distinct sums collected:

{1,2,3,4,5,6,7,8,9,20}

Largest three:

[20, 9, 8]

_Explanation source: [original post](https://leetcode.com/problems/get-biggest-three-rhombus-sums-in-a-grid/solutions/7650974/)_

```python
class Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach3:
    def getBiggestThree(self, grid):
        m, n = len(grid), len(grid[0])
        s = set()

        for i in range(m):
            for j in range(n):
                s.add(grid[i][j])

                k = 1
                while True:
                    if i-k<0 or i+k>=m or j-k<0 or j+k>=n:
                        break

                    total = 0

                    r, c = i-k, j
                    for t in range(k):
                        total += grid[r+t][c+t]

                    r, c = i, j+k
                    for t in range(k):
                        total += grid[r+t][c-t]

                    r, c = i+k, j
                    for t in range(k):
                        total += grid[r-t][c-t]

                    r, c = i, j-k
                    for t in range(k):
                        total += grid[r-t][c+t]

                    s.add(total)
                    k += 1

        return sorted(s, reverse=True)[:3]
```
