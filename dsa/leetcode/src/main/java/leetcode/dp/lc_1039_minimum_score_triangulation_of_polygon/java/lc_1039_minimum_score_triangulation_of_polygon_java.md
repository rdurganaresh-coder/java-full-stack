<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1039 — Minimum Score Triangulation of Polygon

### *Dynamic Programming · Array, Dynamic Programming, Triangulation, Polygons*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1039** | 🟡 Medium | Array, Dynamic Programming, Triangulation, Polygons | [`Solution1039_MinimumScoreTriangulationOfPolygon_Approach1.java`](./Solution1039_MinimumScoreTriangulationOfPolygon_Approach1.java) · [`Solution1039_MinimumScoreTriangulationOfPolygon_Approach2.java`](./Solution1039_MinimumScoreTriangulationOfPolygon_Approach2.java) · [`Solution1039_MinimumScoreTriangulationOfPolygon_Approach3.java`](./Solution1039_MinimumScoreTriangulationOfPolygon_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-score-triangulation-of-polygon/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have a convex `n`-sided polygon where each vertex has an integer value. You are given an integer array `values` where `values[i]` is the value of the `i^th` vertex in **clockwise order**.

**Polygon** **triangulation** is a process where you divide a polygon into a set of triangles and the vertices of each triangle must also be vertices of the original polygon. Note that no other shapes other than triangles are allowed in the division. This process will result in `n - 2` triangles.

You will **triangulate** the polygon. For each triangle, the _weight_ of that triangle is the product of the values at its vertices. The total score of the triangulation is the sum of these _weights_ over all `n - 2` triangles.

Return the _minimum possible score_ that you can achieve with some __**triangulation** __ of the polygon.

**Example 1:**

**![](./images/lc_1039_minimum_score_triangulation_of_polygon_img1.png)**

**Input:** values = [1,2,3]

**Output:** 6

**Explanation:** The polygon is already triangulated, and the score of the only triangle is 6.

**Example 2:**

![](./images/lc_1039_minimum_score_triangulation_of_polygon_img2.png)

**Input:** values = [3,7,4,5]

**Output:** 144

**Explanation:** There are two triangulations, with possible scores: 3*7*5 + 4*5*7 = 245, or 3*4*5 + 3*4*7 = 144.  
The minimum score is 144.

**Example 3:**

**![](./images/lc_1039_minimum_score_triangulation_of_polygon_img3.png)​​​​​​​**

**Input:** values = [1,3,1,4,1,5]

**Output:** 13

**Explanation:** The minimum score triangulation is 1*1*3 + 1*1*4 + 1*1*5 + 1*1*1 = 13.

**Constraints:**

  * `n == values.length`
  * `3 <= n <= 50`
  * `1 <= values[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1039_MinimumScoreTriangulationOfPolygon_Approach1.java`](./Solution1039_MinimumScoreTriangulationOfPolygon_Approach1.java)

```java
import java.util.*;

public class Solution1039_MinimumScoreTriangulationOfPolygon_Approach1 {

    int n;
    int[] values;
    Map<Integer, Integer> memo = new HashMap<Integer, Integer>();

    public int minScoreTriangulation(int[] values) {
        this.n = values.length;
        this.values = values;
        return dp(0, n - 1);
    }

    public int dp(int i, int j) {
        if (i + 2 > j) {
            return 0;
        }
        if (i + 2 == j) {
            return values[i] * values[i + 1] * values[j];
        }
        int key = i * n + j;
        if (!memo.containsKey(key)) {
            int minScore = Integer.MAX_VALUE;
            for (int k = i + 1; k < j; k++) {
                minScore = Math.min(
                    minScore,
                    values[i] * values[k] * values[j] + dp(i, k) + dp(k, j)
                );
            }
            memo.put(key, minScore);
        }
        return memo.get(key);
    }
}
```

### 💡 Approach 2: Dynamic Programming | Recursion | Bottom Up | Top Down | Solution Explained — [`Solution1039_MinimumScoreTriangulationOfPolygon_Approach2.java`](./Solution1039_MinimumScoreTriangulationOfPolygon_Approach2.java)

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

```java
import java.util.*;

public class Solution1039_MinimumScoreTriangulationOfPolygon_Approach2 {
    int[][] dp = new int[50][50];
    
    public int minScoreTriangulation(int[] values, int i, int j, int res) {
        if (j == 0) j = values.length - 1;
        if (dp[i][j] != 0) return dp[i][j];
        for (int k = i + 1; k < j; k++) {
            res = Math.min(res == 0 ? Integer.MAX_VALUE : res,
                minScoreTriangulation(values, i, k, 0) +
                values[i] * values[k] * values[j] +
                minScoreTriangulation(values, k, j, 0));
        }
        return dp[i][j] = res;
    }
}
```

### 💡 Approach 3: A detailed study on Brute Force to Optimized (Interval DP Flavor) | Multiple Languages ✅  — [`Solution1039_MinimumScoreTriangulationOfPolygon_Approach3.java`](./Solution1039_MinimumScoreTriangulationOfPolygon_Approach3.java)

#### 📝 Explanation

<!-- ## 🟢 Problem: Minimum Score Triangulation of Polygon -->

**What's the problem asking?**

> _Goal: You have a convex `n`-sided polygon where each vertex has an integer value. You are given an integer array `values` where `values[i]` is the value of the `ith` vertex in clockwise order. Return the minimum possible score that you can achieve with some triangulation of the polygon._

We are given a convex polygon with **n vertices**, each vertex has a value.

* Triangulation = splitting polygon into triangles without crossing diagonals.
* Weight of a triangle = product of its 3 vertex values.
* Score of triangulation = sum of all triangle weights.
* Goal → Find **minimum possible score**.

**For Example**

Answer = `144`

---

**Understanding and Intuition**

Imagine you have a polygon (like a pentagon or hexagon) where each corner has a number written on it. You need to divide this polygon into triangles by drawing lines between corners. Each triangle you create has a "cost" - you multiply the three numbers at its corners. Your goal? Make the total cost as small as possible.

The key insight is that **every triangulation must split the polygon into smaller polygons**, and we need to try all possible ways to do this split.

Think about it like this: if you have a polygon from vertex `i` to vertex `j`, and you want to triangulate it, you need to pick some middle vertex `k` to form a triangle with `i` and `j`. This creates:
- A triangle with vertices `(i, k, j)`
- A smaller polygon from `i` to `k` (on the left)
- Another smaller polygon from `k` to `j` (on the right)

This screams **Dynamic Programming**! We have overlapping subproblems (smaller polygons get reused) and optimal substructure (the best solution uses the best solutions of smaller parts).

To re-iterate, let's take one more example:

* Pick diagonal $(0,2)$.
* Triangle $(0,1,2)$ contributes $v[0]*v[1]*v[2]$.
* Remaining polygon $(0,2,3)$ is solved recursively.

---

**Thought process**

We want to triangulate the polygon.

* Any triangulation splits the polygon into triangles.
* Polygon is convex → any non-crossing diagonals are valid.

Key idea:

* Pick a side $(i, j)$ of the polygon.
* Choose a third vertex $k$ with $i < k < j$.
* Form triangle $(i, k, j)$ which contributes $values[i] \cdot values[j] \cdot values[k]$.
* Polygon $(i..j)$ splits into two subproblems: $(i..k)$ and $(k..j)$.

So:

<div align="center">

$$
dp[i][j] = \min_{i < k < j} \big( dp[i][k] + dp[k][j] + values[i]\cdot values[j]\cdot values[k] \big)
$$

</div>

Base case: If $j - i < 2$ → fewer than 3 vertices → no triangle → score = 0.

Target: Answer is $dp[0][n-1]$.

---

**Approaches**

**Brute Force (Recursive)**

Let's start simple. For any polygon segment from `i` to `j`, we:
1. Try every possible vertex `k` between them as the third point of a triangle
2. Recursively solve the left and right sub-polygons
3. Take the minimum

**Time Complexity:** $$O(n!)$$ - exponential! Way too slow.

**Space Complexity:** $$O(n)$$ - recursion depth

---

**Memoization (Top-Down DP)**

Same recursive idea, but we cache results. If we've already computed `solve(i, j)`, just return it!

**Time Complexity:** $$O(n^3)$$ - we have $$O(n^2)$$ states, each takes $$O(n)$$ to compute

**Space Complexity:** $$O(n^2)$$ - memo table + $$O(n)$$ recursion = $$O(n^2)$$

---

**Bottom-Up DP (Optimal)**

Instead of recursion, build up from smaller polygons to larger ones. This is what the reference solution does!

**Key Idea:** Process polygons in increasing order of their size (length).

**The Logic Flow:**

**Time Complexity:** $$O(n^3)$$ - three nested loops

**Space Complexity:** $$O(n^2)$$ - just the DP table, no recursion!

---

**Visual Example Walkthrough**

Let's trace through `values = [1,3,1,4]`:

---
**Test Cases**

**Test Case 1: Already a triangle**

**Test Case 2: Square**

**Test Case 3: Hexagon**

**Test Case 4: All same values**

<!-- ### 💻 C++ Implementation (compact human style)

 -->

---

<!-- ### ⏱️ Complexity

* States: O(n²)
* Transitions: O(n)
* Total: O(n³) → fine for n ≤ 50 -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-score-triangulation-of-polygon/solutions/7232754/)_

```java
import java.util.*;

public class Solution1039_MinimumScoreTriangulationOfPolygon_Approach3 {
    public int minScoreTriangulation(int[] v) {
        int n = v.length;
        int[][] dp = new int[n][n];
        // dp[i][j] = min score for polygon [i..j]
        for (int len=3; len<=n; len++) {
            for (int i=0; i+len-1<n; i++) {
                int j = i+len-1;
                dp[i][j] = Integer.MAX_VALUE;
                for (int k=i+1; k<j; k++) {
                    dp[i][j] = Math.min(dp[i][j],
                        dp[i][k] + dp[k][j] + v[i]*v[j]*v[k]);
                }
            }
        }
        return dp[0][n-1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1039_MinimumScoreTriangulationOfPolygon_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1039_minimum_score_triangulation_of_polygon/java/Solution1039_MinimumScoreTriangulationOfPolygon_Approach1Test.java)
- [`Solution1039_MinimumScoreTriangulationOfPolygon_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1039_minimum_score_triangulation_of_polygon/java/Solution1039_MinimumScoreTriangulationOfPolygon_Approach2Test.java)
- [`Solution1039_MinimumScoreTriangulationOfPolygon_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1039_minimum_score_triangulation_of_polygon/java/Solution1039_MinimumScoreTriangulationOfPolygon_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
