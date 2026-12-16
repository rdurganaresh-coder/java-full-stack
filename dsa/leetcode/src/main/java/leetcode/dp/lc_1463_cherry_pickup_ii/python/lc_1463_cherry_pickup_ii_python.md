[← Back to Dynamic Programming](../../README.md)

# 🧩 #1463 — Cherry Pickup II (Python)

## 📖 Problem Statement

You are given a `rows x cols` matrix `grid` representing a field of cherries where `grid[i][j]` represents the number of cherries that you can collect from the `(i, j)` cell.

You have two robots that can collect cherries for you:

  * **Robot #1** is located at the **top-left corner** `(0, 0)`, and
  * **Robot #2** is located at the **top-right corner** `(0, cols - 1)`.



Return _the maximum number of cherries collection using both robots by following the rules below_ :

  * From a cell `(i, j)`, robots can move to cell `(i + 1, j - 1)`, `(i + 1, j)`, or `(i + 1, j + 1)`.
  * When any robot passes through a cell, it picks up all cherries, and the cell becomes an empty cell.
  * When both robots stay in the same cell, only one takes the cherries.
  * Both robots cannot move outside of the grid at any moment.
  * Both robots should reach the bottom row in `grid`.



**Example 1:**

![](../java/images/lc_1463_cherry_pickup_ii_img1.png)
    
    
    **Input:** grid = [[3,1,1],[2,5,1],[1,5,5],[2,1,1]]
    **Output:** 24
    **Explanation:** Path of robot #1 and #2 are described in color green and blue respectively.
    Cherries taken by Robot #1, (3 + 2 + 5 + 2) = 12.
    Cherries taken by Robot #2, (1 + 5 + 5 + 1) = 12.
    Total of cherries: 12 + 12 = 24.
    

**Example 2:**

![](../java/images/lc_1463_cherry_pickup_ii_img2.png)
    
    
    **Input:** grid = [[1,0,0,0,0,0,1],[2,0,0,0,0,3,0],[2,0,9,0,0,0,0],[0,3,0,5,4,0,0],[1,0,2,3,0,0,6]]
    **Output:** 28
    **Explanation:** Path of robot #1 and #2 are described in color green and blue respectively.
    Cherries taken by Robot #1, (1 + 9 + 5 + 2) = 17.
    Cherries taken by Robot #2, (1 + 3 + 4 + 3) = 11.
    Total of cherries: 17 + 11 = 28.
    

**Constraints:**

  * `rows == grid.length`
  * `cols == grid[i].length`
  * `2 <= rows, cols <= 70`
  * `0 <= grid[i][j] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1463_CherryPickupIi_test.py`](../../../../../../test/python/dp/lc_1463_cherry_pickup_ii/Solution1463_CherryPickupIi_test.py)

### 🐍 Python 1: Interview Approach - DFS Brute Force, Top Down, Bottom Up, Bottom UP Space Optimisation DP — [`Solution1463_CherryPickupIi.py`](./Solution1463_CherryPickupIi.py)

#### 📝 Explanation

**Video Solution ( In Hindi Language )**

Will be uploading soon !

Just read the blog till end, I know it's long but it will worth it.

**Approach**

`You` : Is there any cells have negative value ?
`Interviewer` : No
`You` : If both are on same place, only it would be counted once. if I am not wrong ?
`Interviewer` : Yes

So Basically they should never cross each other, when they go into next row I will traverse all 3 possible column ( j-1, j, j+1 ) and will make sure they are in boundary as well as robot don't colide with each other. ( Simple means if x is robotA position and y is robotB position then x < y always )

One more thing in diagram you can see B has come to the A and A went B, do we really need that ?
No, Because the position B is holding A itself can reach that if it is optimal without intersecting with B. ( So they is no point of crossing each other )

So Basically I will use DFS here, starting from both robot and in each iteration I will go to next row with all possible columns.

`You` : Can we code for this approach. It would be simple DFS.
`Interviewer` : Sure go head, later we can see if we can do any improvements.

Let's code

I'm excited to submit this , are you ?
Let's submit then

`You` : Oh my god ! It got TLE.
`Interviewer`: LOL !
`You` : I know you know it would get TLE ( MF )
`Interviewer` : Can you optimise it ?
`You` : Sure ( MF )

So here we can see that ( Remember that whenever you have recursion with more than 1 recursive function in it, It's always possible that some of the recursive function we are re-calculating )

Here in above diagram you can clearly see, [2,3] already calculated when I was on [1,3] and it will be calculating again from [1,4] so I will store my result in an array.

Now here we have 3 things that are changing,
1. current row
2. robotA col
3. robotB col
So we will use 3D array to store our result.

So let's code

_Explanation source: [original post](https://leetcode.com/problems/cherry-pickup-ii/solutions/4708405/)_

```python
class Solution1463_CherryPickupIi:
    def cherryPickup(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        dp = [[[-1] * n for _ in range(n)] for _ in range(m)]
        dp[0][0][n-1] = grid[0][0] + grid[0][n-1]

        for i in range(1, m):
            for j in range(n):
                for k in range(j+1, n):
                    for x in range(-1, 2):
                        for y in range(-1, 2):
                            if 0 <= j+x < n and 0 <= k+y < n:
                                prev = dp[i-1][j+x][k+y]
                                if prev != -1:
                                    dp[i][j][k] = max(dp[i][j][k], prev + grid[i][j] + (grid[i][k] if j != k else 0))

        ans = max(max(row) for row in dp[m-1])
        return ans if ans != -1 else 0
```
