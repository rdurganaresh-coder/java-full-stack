<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3417 — Zigzag Grid Traversal With Skip

### *Matrices & Grids · Array, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3417** | 🟢 Easy | Array, Matrix, Simulation | [`Solution3417_ZigzagGridTraversalWithSkip_Approach1.java`](./Solution3417_ZigzagGridTraversalWithSkip_Approach1.java) · [`Solution3417_ZigzagGridTraversalWithSkip_Approach2.java`](./Solution3417_ZigzagGridTraversalWithSkip_Approach2.java) · [`Solution3417_ZigzagGridTraversalWithSkip_Approach3.java`](./Solution3417_ZigzagGridTraversalWithSkip_Approach3.java) | [Open Problem](https://leetcode.com/problems/zigzag-grid-traversal-with-skip/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` 2D array `grid` of **positive** integers.

Your task is to traverse `grid` in a **zigzag** pattern while skipping every **alternate** cell.

Zigzag pattern traversal is defined as following the below actions:

  * Start at the top-left cell `(0, 0)`.
  * Move _right_ within a row until the end of the row is reached.
  * Drop down to the next row, then traverse _left_ until the beginning of the row is reached.
  * Continue **alternating** between right and left traversal until every row has been traversed.



**Note** that you **must skip** every _alternate_ cell during the traversal.

Return an array of integers `result` containing, **in order** , the value of the cells visited during the zigzag traversal with skips.

**Example 1:**

**Input:** grid = [[1,2],[3,4]]

**Output:** [1,4]

**Explanation:**

**![](./images/lc_3417_zigzag_grid_traversal_with_skip_img1.png)**

**Example 2:**

**Input:** grid = [[2,1],[2,1],[2,1]]

**Output:** [2,1,2]

**Explanation:**

![](./images/lc_3417_zigzag_grid_traversal_with_skip_img2.png)

**Example 3:**

**Input:** grid = [[1,2,3],[4,5,6],[7,8,9]]

**Output:** [1,3,5,7,9]

**Explanation:**

![](./images/lc_3417_zigzag_grid_traversal_with_skip_img3.png)

**Constraints:**

  * `2 <= n == grid.length <= 50`
  * `2 <= m == grid[i].length <= 50`
  * `1 <= grid[i][j] <= 2500`

---

## ☕ Java Solutions

### 💡 Approach 1: Python3 || 2 lines, reverse, chain  || T/S: 99% / 84% — [`Solution3417_ZigzagGridTraversalWithSkip_Approach1.java`](./Solution3417_ZigzagGridTraversalWithSkip_Approach1.java)

#### 📝 Explanation

We use Example 3 to illustrate.

Here's the plan:

1. We reverse (in place) the odd rows of *grid*:

2. We use *chain* to flatten *grid*:

3. We return the even-indexed elements of the flattened *grid*:

___

Here's the code

[https://leetcode.com/problems/zigzag-grid-traversal-with-skip/submissions/1506347548/](https://leetcode.com/problems/zigzag-grid-traversal-with-skip/submissions/1506347548/)

I could be wrong, but I think that time complexity is *O*(*MN*) and space complexity is *O*(*MN*), in which *M* ~ `len(grid)` and *N* ~ `len(grid[0])`.

_Explanation source: [original post](https://leetcode.com/problems/zigzag-grid-traversal-with-skip/solutions/6269982/)_

```java
import java.util.*;

public class Solution3417_ZigzagGridTraversalWithSkip_Approach1 {
    public List<Integer> zigzagTraversal(int[][] grid) {
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < grid.length; i++) {
            if (i % 2 != 0) {

                for (int left = 0, right = grid[i].length - 1; left < right; left++, right--) {
                    int temp = grid[i][left];
                    grid[i][left] = grid[i][right];
                    grid[i][right] = temp;  } } }

        boolean take = true;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (take) {
                    result.add(grid[i][j]);}
                take = !take; } }

        return result; } }
```

### 💡 Approach 2: Easy and Straightforward Approach | Beats 💯 — [`Solution3417_ZigzagGridTraversalWithSkip_Approach2.java`](./Solution3417_ZigzagGridTraversalWithSkip_Approach2.java)

#### 📝 Explanation

**Tip**

<!-- Describe your first thoughts on how to solve this problem. -->
Look at example cases to get a clear idea of what to do.

**Approach**

<!-- Describe your approach to solving the problem. -->
-   Declare an $$ans$$  list.
-   Loop over the rows of the grid.
-   If the row index is **even**
    -   We go **left to right**
    -   And only **insert** values at **even indexes** into $$ans$$.
-   if the row index is **odd**
    -   we go **right to left**
    -   An only **insert**  values at **odd indexes** into $$ans$$.
- Return $$ans$$.

**Time complexity:** $$O(n.m)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/zigzag-grid-traversal-with-skip/solutions/6268099/)_

```java
import java.util.*;

public class Solution3417_ZigzagGridTraversalWithSkip_Approach2 {
    public List<Integer> zigzagTraversal(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        var ans=new ArrayList<Integer>();
        for(int i=0;i<n;i++){
            if(i%2==0){
                for(int j=0;j<m;j++){
                    if(j%2==0)
                        ans.add(grid[i][j]);
                }
            }else{
                for(int j=m-1;j>=0;j--){
                    if(j%2==1)
                        ans.add(grid[i][j]);
                }
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: Beats 💯% 🔥🔥— 1ms Java | Clean Zigzag Traversal  — [`Solution3417_ZigzagGridTraversalWithSkip_Approach3.java`](./Solution3417_ZigzagGridTraversalWithSkip_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem requires selecting elements in a zigzag fashion but only from even column indices.

On even rows (0-based), we traverse columns left → right skipping by 2.

On odd rows, we traverse columns right → left skipping by 2.

Only half the grid cells (rounded up) must be included, so we stop early once the required count is reached.

This alternating directional scan while stepping by 2 gives us the zigzag pattern efficiently.

**Approach**

1) We only need to pick half of the grid elements (rounded up).
So the required number of elements is:
limit = (rows * cols + 1) / 2.

2) We must determine the largest valid even column index.

    - If the last column index is even, then k = cols - 1.

    - Otherwise, k = cols - 2.

    This gives us the rightmost even column to use when moving right-to-left.

3) We maintain two variables:

    - cnt → the current row number

    - dir → the current direction (0 means left-to-right, 1 means right-to-left)

4) While the answer list contains fewer than limit elements:

    - If dir == 0, traverse the current row from column 0 to column (cols - 1), but only take even column indices (i += 2).

    - Otherwise (dir == 1), traverse from column k down to 0,
again stepping by 2 in reverse (j -= 2).

5) After processing a row:

    - Increase cnt to move to the next row

    - Flip the direction (dir = 1 - dir)

6) Once we reach the required number of elements, return the result list.

**Complexity**

- Time Complexity:
We only visit half of the grid cells (rounded up).
So the time complexity is:

    O( (rows * cols) / 2 ) which simplifies to O(rows * cols)

- Space Complexity:
The output list stores exactly limit = (rows * cols + 1) / 2 elements.
So the auxiliary space used is:

    O( (rows * cols) / 2 ) which simplifies to O(rows * cols)

_Explanation source: [original post](https://leetcode.com/problems/zigzag-grid-traversal-with-skip/solutions/7393577/)_

```java
import java.util.*;

public class Solution3417_ZigzagGridTraversalWithSkip_Approach3 {
    public List<Integer> zigzagTraversal(int[][] grid) {
        List<Integer> l=new ArrayList<>();
        int r=grid.length;
        int c=grid[0].length;
        int k=0;
        if(c%2==0){
            k=c-1;
        }
        else{
            k=c-2;
        }
        int limit=(r*c+1)/2;
        int dir=0;
        int cnt=0;
        while(l.size()<limit){
            if(dir==0){
                for(int i=0;i<c;i+=2){
                    l.add(grid[cnt][i]);
                }
                cnt++;
                dir=1;
            }
            else{
                for(int j=k;j>=0;j-=2){
                    l.add(grid[cnt][j]);
                }
                cnt++;
                dir=0;
            }           
        }
        return l;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3417_ZigzagGridTraversalWithSkip_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_3417_zigzag_grid_traversal_with_skip/java/Solution3417_ZigzagGridTraversalWithSkip_Approach1Test.java)
- [`Solution3417_ZigzagGridTraversalWithSkip_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_3417_zigzag_grid_traversal_with_skip/java/Solution3417_ZigzagGridTraversalWithSkip_Approach2Test.java)
- [`Solution3417_ZigzagGridTraversalWithSkip_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_3417_zigzag_grid_traversal_with_skip/java/Solution3417_ZigzagGridTraversalWithSkip_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
