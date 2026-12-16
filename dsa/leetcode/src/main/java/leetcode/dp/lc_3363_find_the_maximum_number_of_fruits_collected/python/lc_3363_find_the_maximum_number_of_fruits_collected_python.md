[← Back to Dynamic Programming](../../README.md)

# 🧩 #3363 — Find the Maximum Number of Fruits Collected (Python)

## 📖 Problem Statement

There is a game dungeon comprised of `n x n` rooms arranged in a grid.

You are given a 2D array `fruits` of size `n x n`, where `fruits[i][j]` represents the number of fruits in the room `(i, j)`. Three children will play in the game dungeon, with **initial** positions at the corner rooms `(0, 0)`, `(0, n - 1)`, and `(n - 1, 0)`.

The children will make **exactly** `n - 1` moves according to the following rules to reach the room `(n - 1, n - 1)`:

  * The child starting from `(0, 0)` must move from their current room `(i, j)` to one of the rooms `(i + 1, j + 1)`, `(i + 1, j)`, and `(i, j + 1)` if the target room exists.
  * The child starting from `(0, n - 1)` must move from their current room `(i, j)` to one of the rooms `(i + 1, j - 1)`, `(i + 1, j)`, and `(i + 1, j + 1)` if the target room exists.
  * The child starting from `(n - 1, 0)` must move from their current room `(i, j)` to one of the rooms `(i - 1, j + 1)`, `(i, j + 1)`, and `(i + 1, j + 1)` if the target room exists.



When a child enters a room, they will collect all the fruits there. If two or more children enter the same room, only one child will collect the fruits, and the room will be emptied after they leave.

Return the **maximum** number of fruits the children can collect from the dungeon.

**Example 1:**

**Input:** fruits = [[1,2,3,4],[5,6,8,7],[9,10,11,12],[13,14,15,16]]

**Output:** 100

**Explanation:**

![](../java/images/lc_3363_find_the_maximum_number_of_fruits_collected_img1.gif)

In this example:

  * The 1^st child (green) moves on the path `(0,0) -> (1,1) -> (2,2) -> (3, 3)`.
  * The 2^nd child (red) moves on the path `(0,3) -> (1,2) -> (2,3) -> (3, 3)`.
  * The 3^rd child (blue) moves on the path `(3,0) -> (3,1) -> (3,2) -> (3, 3)`.



In total they collect `1 + 6 + 11 + 16 + 4 + 8 + 12 + 13 + 14 + 15 = 100` fruits.

**Example 2:**

**Input:** fruits = [[1,1],[1,1]]

**Output:** 4

**Explanation:**

In this example:

  * The 1^st child moves on the path `(0,0) -> (1,1)`.
  * The 2^nd child moves on the path `(0,1) -> (1,1)`.
  * The 3^rd child moves on the path `(1,0) -> (1,1)`.



In total they collect `1 + 1 + 1 + 1 = 4` fruits.

**Constraints:**

  * `2 <= n == fruits.length == fruits[i].length <= 1000`
  * `0 <= fruits[i][j] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach1_test.py`](../../../../../../test/python/dp/lc_3363_find_the_maximum_number_of_fruits_collected/Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach1_test.py) · [`Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach2_test.py`](../../../../../../test/python/dp/lc_3363_find_the_maximum_number_of_fruits_collected/Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach2_test.py) · [`Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach3_test.py`](../../../../../../test/python/dp/lc_3363_find_the_maximum_number_of_fruits_collected/Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach1.py`](./Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach1.py)

```python
class Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach1:
    def maxCollectedFruits(self, fruits):
        n = len(fruits)
        ans = sum(fruits[i][i] for i in range(n))

        def dp():
            prev = [float("-inf")] * n
            curr = [float("-inf")] * n
            prev[n - 1] = fruits[0][n - 1]
            for i in range(1, n - 1):
                for j in range(max(n - 1 - i, i + 1), n):
                    best = prev[j]
                    if j - 1 >= 0:
                        best = max(best, prev[j - 1])
                    if j + 1 < n:
                        best = max(best, prev[j + 1])
                    curr[j] = best + fruits[i][j]
                prev, curr = curr, prev
            return prev[n - 1]

        ans += dp()

        for i in range(n):
            for j in range(i):
                fruits[i][j], fruits[j][i] = fruits[j][i], fruits[i][j]

        ans += dp()
        return ans
```

### 🐍 Python 2: Recursion To Memoisation Smooth Transition, NO GPT + Diagram Matrix Explained || Easy Code — [`Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach2.py`](./Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach2.py)

#### 📝 Explanation

**Video Explanation**

[ Video Language is Hindi, But English Audio Available in setting in few Hours ]

**Lecture Notes & Thinking Analogy**

> This notes are hand prepared, They are long but ensures you grasp the concept and approach to solve this problem
This Might have illustration, dry run, concept approaches, etc...

<details>
<summary><b>Observation : Region where child can move</b> (click)</summary>

>

> Why Recursion ?

</details>

>
<details>
<summary><b>Observation : Recursion Condition</b> (click)</summary>

</details>

>

> Time complexity: $$O( 3^N  )$$ Space complexity: $$O( 1 )$$ Stack Space : $$O( N )$$

> Time complexity: $$O( N^2 )$$ Space complexity: $$O( N^2 )$$

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-number-of-fruits-collected/solutions/7053008/)_

```python
class Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach2:
    def maxCollectedFruits(self, mat: List[List[int]]) -> int:
        self.n = len(mat)

        # row = i, col = j
        def dfs3(row, col):
            if row < 0 or col < 0 or row >= self.n or col >= self.n:
                return 0

            val = mat[row][col]
            res = 0

            if row == col:
                res = max(res, dfs3(row + 1, col + 1))
            elif row - 1 == col:
                res = max(res, dfs3(row + 1, col + 1))
                res = max(res, dfs3(row, col + 1))
            else:
                res = max(res, dfs3(row + 1, col + 1))
                res = max(res, dfs3(row, col + 1))
                res = max(res, dfs3(row - 1, col + 1))

            return val + res

        def dfs2(row, col):
            if row < 0 or col < 0 or row >= self.n or col >= self.n:
                return 0

            val = mat[row][col]
            res = 0

            if row == col:
                res = max(res, dfs2(row + 1, col + 1))
            elif row == col - 1:
                res = max(res, dfs2(row + 1, col + 1))
                res = max(res, dfs2(row + 1, col))
            else:
                res = max(res, dfs2(row + 1, col + 1))
                res = max(res, dfs2(row + 1, col))
                res = max(res, dfs2(row + 1, col - 1))

            return val + res

        total = 0

        # child - 1
        # he will eat all diagonal fruits, so set them to 0 
        for i in range(self.n):
            total += mat[i][i]
            mat[i][i] = 0

        # child - 2
        total += dfs3(self.n - 1, 0)
        # child - 3
        total += dfs2(0, self.n - 1)

        return total
```

### 🐍 Python 3: No fruits collected in i+j<n-1 for child 2, 3||0ms Beats 100% — [`Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach3.py`](./Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
2 kinds of solutions are provided.
- Recursion with memo
- bottom up design
the 1st child has the only path, i.e. he goes diagonally. the 2nd child starts from the north-eastern corner; the 3rd child from the south-western corner; 3 children can intersect only at the end. The key point is that **No fruits collected in i+j<n-1 for child 2, 3**
Let dp[i][j] denote the max fruits the child 2 or child 3 can collect entering the grid at (i, j).

Add a Python which has no branches. A branchless C++ code is also made.
Thanks to comments of @Sergei; using symmetry to achieve a 0ms code.
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn on the English subtitles if necessary]
1. It's to mention, all is following the matrix convention, not the Cartesian coordinate system. (i, j) denotes the position for the item on the i-th row & j-th col
2. the recursion for the 2nd child is `f2(i, j)=fruits[i][j]+max(f2(i-1, j-1), max(f2(i-1, j), f2(i-1, j+1)))`. Let `dp` be the state matrix for the both child 2 & child 3, because the paths of them will not intersect each other before entering the end, due to the steps & starting positions.
3. The recursion with memo is the setting up with `init` function fill with 0 for the upper left triangle region, other with -1
4. the part for 2nd child is as follows whose path is entirely in the region east.

5. the part for 3rd child is just swap i & j in the part for the 2nd child in the region south
6. The answer is `diag+dp[n-1][n-2]+dp[n-2][n-1]`
7. Use the same recursive relations are used; the loops go forward for the iterative version & reuse `fruits` as the state matrix
8. No need to fill with 0 for the whole region i+j<n-1 but only the lines i+j=n-2 & i+j=n-3 which can affect the collection of fruits on the boundary of east & south regions. The benefit is to reduce the branches caused by ifs or ternary to reduce the time penalties for the mis-predictions.
9. Proceed the triangle east for child 2 as follows

10. similar way for the 3rd child & just swap i & j in the part for child 2

11. Thanks to @Sergei's mentioning combining 2 loops into 1, due to the symmetry the steps for child 2  & child 3; this trick can play & achieve a 0ms code
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n^2)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
recursion: $O(10^6)$
iterative: $O(1)$
**Code || recursion 27ms beats 92.86%**

**Code || iterative DP|5ms-> no branches 3ms**

**Python code**

**C++ using symmetry of child1 &  child2||0ms**

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-number-of-fruits-collected/solutions/7052876/)_

```python
class Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach3:
    def maxCollectedFruits(self, fruits: List[List[int]]) -> int:
        n=len(fruits)
        diag=0
        for i, row in enumerate(fruits):
            diag+=row[i]
        for i in range(n-2):
            fruits[i][n-2-i]=fruits[i][n-3-i]=0
        fruits[n-2][0]=0

        for i in range(1, n-1):
            for j in range(max(i+1, n-i-1), n-1):
                fruits[i][j]+=max(fruits[i-1][j-1], fruits[i-1][j], fruits[i-1][j+1])
            fruits[i][-1]+=max(fruits[i-1][-2], fruits[i-1][-1])

        for j in range(1, n-1):
            for i in range(max(j+1, n-j-1), n-1):
                fruits[i][j]+=max(fruits[i-1][j-1], fruits[i][j-1], fruits[i+1][j-1])
            fruits[-1][j]+=max(fruits[-2][j-1], fruits[-1][j-1])

        return diag+fruits[n-2][n-1]+fruits[n-1][n-2]
```
