[← Back to Dynamic Programming](../../README.md)

# 🧩 #1039 — Minimum Score Triangulation of Polygon (Python)

## 📖 Problem Statement

You have a convex `n`-sided polygon where each vertex has an integer value. You are given an integer array `values` where `values[i]` is the value of the `i^th` vertex in **clockwise order**.

**Polygon** **triangulation** is a process where you divide a polygon into a set of triangles and the vertices of each triangle must also be vertices of the original polygon. Note that no other shapes other than triangles are allowed in the division. This process will result in `n - 2` triangles.

You will **triangulate** the polygon. For each triangle, the _weight_ of that triangle is the product of the values at its vertices. The total score of the triangulation is the sum of these _weights_ over all `n - 2` triangles.

Return the _minimum possible score_ that you can achieve with some __**triangulation** __ of the polygon.

**Example 1:**

**![](../java/images/lc_1039_minimum_score_triangulation_of_polygon_img1.png)**

**Input:** values = [1,2,3]

**Output:** 6

**Explanation:** The polygon is already triangulated, and the score of the only triangle is 6.

**Example 2:**

![](../java/images/lc_1039_minimum_score_triangulation_of_polygon_img2.png)

**Input:** values = [3,7,4,5]

**Output:** 144

**Explanation:** There are two triangulations, with possible scores: 3*7*5 + 4*5*7 = 245, or 3*4*5 + 3*4*7 = 144.  
The minimum score is 144.

**Example 3:**

**![](../java/images/lc_1039_minimum_score_triangulation_of_polygon_img3.png)​​​​​​​**

**Input:** values = [1,3,1,4,1,5]

**Output:** 13

**Explanation:** The minimum score triangulation is 1*1*3 + 1*1*4 + 1*1*5 + 1*1*1 = 13.

**Constraints:**

  * `n == values.length`
  * `3 <= n <= 50`
  * `1 <= values[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1039_MinimumScoreTriangulationOfPolygon_Approach1_test.py`](../../../../../../test/python/dp/lc_1039_minimum_score_triangulation_of_polygon/Solution1039_MinimumScoreTriangulationOfPolygon_Approach1_test.py) · [`Solution1039_MinimumScoreTriangulationOfPolygon_Approach2_test.py`](../../../../../../test/python/dp/lc_1039_minimum_score_triangulation_of_polygon/Solution1039_MinimumScoreTriangulationOfPolygon_Approach2_test.py) · [`Solution1039_MinimumScoreTriangulationOfPolygon_Approach3_test.py`](../../../../../../test/python/dp/lc_1039_minimum_score_triangulation_of_polygon/Solution1039_MinimumScoreTriangulationOfPolygon_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1039_MinimumScoreTriangulationOfPolygon_Approach1.py`](./Solution1039_MinimumScoreTriangulationOfPolygon_Approach1.py)

```python
class Solution1039_MinimumScoreTriangulationOfPolygon_Approach1:
    def minScoreTriangulation(self, values: List[int]) -> int:
        @lru_cache(None)
        def dp(i, j):
            if i + 2 > j:
                return 0
            if i + 2 == j:
                return values[i] * values[i + 1] * values[j]
            return min(
                (values[i] * values[k] * values[j] + dp(i, k) + dp(k, j))
                for k in range(i + 1, j)
            )

        return dp(0, len(values) - 1)
```

### 🐍 Python 2: Dynamic Programming | Recursion | Bottom Up | Top Down | Solution Explained — [`Solution1039_MinimumScoreTriangulationOfPolygon_Approach2.py`](./Solution1039_MinimumScoreTriangulationOfPolygon_Approach2.py)

#### 📝 Explanation

The image below shows different ways to triangulate a polygon:

Each green triangle represents one possible choice of vertices $(i, k, j)$, and the colored regions show how the polygon gets divided into sub-problems.

---

When we triangulate a polygon, we need to choose which triangles to form. For any polygon defined by vertices from index $i$ to $j$, we can:

- Fix two vertices $i$ and $j$ as part of a triangle
- Choose a third vertex $k$ where:
$$
\begin{aligned}
i < k < j
\end{aligned}
$$
- Form a triangle with vertices:
$$
\begin{aligned}
(i, k, j)
\end{aligned}
$$
- Recursively solve the two sub-polygons: $(i, k)$ and $(k, j)$

---
The recurrence relation for this problem is:

$$
\begin{aligned}
\text{dp}[i][j] = \min_{i < k < j} \{\text{dp}[i][k] + \text{values}[i] \times \text{values}[k] \times \text{values}[j] + \text{dp}[k][j]\}
\end{aligned}
$$

Where:
- $\text{dp}[i][j]$ represents the minimum score to triangulate the sub-polygon from vertex $i$ to vertex $j$
- $\text{values}[i] \times \text{values}[k] \times \text{values}[j]$ is the score of triangle $(i,k,j)$
- $\text{dp}[i][k]$ is the minimum score for the left sub-polygon
- $\text{dp}[k][j]$ is the minimum score for the right sub-polygon

---

We can solve this problem using two dynamic programming approaches:

**Top-Down Approach**

---

The recursive approach with memoization works as follows:

- Base case:
    If $i + 1 = j$
    $~~$Return $0$.

- Memoization check:
$~~$Return the cached result.

- Try all possible middle vertices:
$~$Process sub-polygons of increasing length from length 3 to $n$.

- For each starting position $i$:
$~$Calculate the minimum score where:
$$
\begin{aligned}
i < k < j
\end{aligned}
$$

---

Bottom-up approach processed $i$ in reverse order (from $n-1$ to $0$).

This ensures that when we compute $\text{dp}[i][j]$, the values $\text{dp}[i][k]$ and $\text{dp}[k][j]$ have already been computed.

---

$\textbf{Time Complexity}: \mathcal{O}(n^3)$
- We have $O(n^2)$ subproblems (all pairs $(i,j)$)
- For each subproblem, we try $O(n)$ possible middle vertices $k$
- Total: $O(n^2 \times n) = O(n^3)$

$\textbf{Space Complexity}: \mathcal{O}(n^2)$
- We use a 2D DP table of size $n \times n$ to store results
- For the recursive approach, we also use $O(n)$ space for the call stack

---
**please upvote ⬆️⬆️⬆️**

_Explanation source: [original post](https://leetcode.com/problems/minimum-score-triangulation-of-polygon/solutions/7232401/)_

```python
class Solution1039_MinimumScoreTriangulationOfPolygon_Approach2:
    def __init__(self):
        self.dp = [[0] * 50 for _ in range(50)]

    def minScoreTriangulation(self, values, i=0, j=0, res=0):
        if j == 0:
            j = len(values) - 1
        if self.dp[i][j] != 0:
            return self.dp[i][j]
        for k in range(i + 1, j):
            res = min(res if res != 0 else float('inf'),
                self.minScoreTriangulation(values, i, k) +
                values[i] * values[k] * values[j] +
                self.minScoreTriangulation(values, k, j))
        self.dp[i][j] = res
        return self.dp[i][j]
```

### 🐍 Python 3: Divide & Conquer/DP recursion->iteration||beats 100% — [`Solution1039_MinimumScoreTriangulationOfPolygon_Approach3.py`](./Solution1039_MinimumScoreTriangulationOfPolygon_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Use Divide & Conquer to solve this question which can be written a top-down design.

The iterative way is also based on the same recurrence implemented.
[This film explains how to implement Python code in the iterative way, please turn on the English subtitles]
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let the state matrix be given `dp[i][j]`=min weight for convex polygon `v[i..j]`
2. Let's first consider the recursive function `int f(int i, int j, vector<int>& v)` as follows

3. In `minScoreTriangulation(vector<int>& v)` deals with the special case when n=3 to return `v[0]*v[1]*v[2]`
4. Fill with`dp` with -1
5. return `f(0, n-1, v)`
6. The iterative one uses 2 loops
7. first loop computes the areas of  all triangles formed by 3 consective vertiices `v[i], v[i+1], v[i+2]`
8. The 2nd loop is a triple loop in the following:

9. Add Python code
10. Add Rust code

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n^3)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n^2)$
**Code|iterative DP |0ms**

**Code| recursion+memo|0ms**

**Python |Rust 0ms**

_Explanation source: [original post](https://leetcode.com/problems/minimum-score-triangulation-of-polygon/solutions/7232385/)_

```python
# dp[i][j]=min weight for convex v[i..j]
class Solution1039_MinimumScoreTriangulationOfPolygon_Approach3:
    def minScoreTriangulation(self, v: List[int]) -> int:
        n=len(v)
        if n==3: return v[0]*v[1]*v[2]
        dp=[[0]*n for _ in range(n-1)]

        for d in range(2, n):
            for i in range(n-d):
                j=i+d
                w, e=1<<32, v[i]*v[j]
                for k in range(i+1, j):
                    w=min(w, e*v[k]+dp[i][k]+dp[k][j])
                dp[i][j]=w
        return dp[0][-1]
```
