<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1139 — Largest 1-Bordered Square

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1139** | 🟡 Medium | Array, Dynamic Programming, Matrix | [`Solution1139_Largest1BorderedSquare_Approach1.java`](./Solution1139_Largest1BorderedSquare_Approach1.java) · [`Solution1139_Largest1BorderedSquare_Approach2.java`](./Solution1139_Largest1BorderedSquare_Approach2.java) · [`Solution1139_Largest1BorderedSquare_Approach3.java`](./Solution1139_Largest1BorderedSquare_Approach3.java) | [Open Problem](https://leetcode.com/problems/largest-1-bordered-square/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a 2D `grid` of `0`s and `1`s, return the number of elements in the largest **square** subgrid that has all `1`s on its **border** , or `0` if such a subgrid doesn't exist in the `grid`.

**Example 1:**
    
    
    **Input:** grid = [[1,1,1],[1,0,1],[1,1,1]]
    **Output:** 9
    

**Example 2:**
    
    
    **Input:** grid = [[1,1,0,0]]
    **Output:** 1
    

**Constraints:**

  * `1 <= grid.length <= 100`
  * `1 <= grid[0].length <= 100`
  * `grid[i][j]` is `0` or `1`

---

## ☕ Java Solutions

### 💡 Approach 1: O(n * m * min(n,m)) Time || Prefix DP || Simple & Intuitive Explanation || Clean Code — [`Solution1139_Largest1BorderedSquare_Approach1.java`](./Solution1139_Largest1BorderedSquare_Approach1.java)

#### 📝 Explanation

**Intuition & Approach**

1. Use two **2D prefix arrays**:
   - `rowPrefix[i][j]` -> number of consecutive `1`s ending at `(i, j)` in the current row.
   - `colPrefix[i][j]` -> number of consecutive `1`s ending at `(i, j)` in the current column.
2. Treat `(i, j)` as the **bottom-right corner** of the square. The maximum possible side length is:

3. For a square of side `k`, check its other two borders:
   - `rowPrefix[i-k+1][j] >= k` -> top border is all `1`s.
   - `colPrefix[i][j-k+1] >= k` -> left border is all `1`s.
4. If both conditions are satisfied, all four borders contain `1`s, so update `maxSide`.
5. We only check while `k > maxSide`, avoiding unnecessary checks for squares that cannot improve the answer.
6. Finally, return `maxSide * maxSide`.

**Complexity**

- ***Time Complexity:*** $$O(n * m * min(n, m))$$
- ***Space Complexity:*** $$O(n * m)$$

**Related Problems & Thinking Progression**

- ## [221. Maximal Square](https://leetcode.com/problems/maximal-square/solutions/8461551/on-m-time-on-m-space-2d-dp-simple-intuit-36s6)
- ## [1277. Count Square Submatrices with All Ones](https://leetcode.com/problems/count-square-submatrices-with-all-ones/solutions/8461570/on-m-time-on-m-space-2d-dp-simple-intuit-z2ps)
- ## [764. Largest Plus Sign](https://leetcode.com/problems/largest-plus-sign/solutions/8461592/4-direction-dp-simple-intuitive-explanat-sb3q)
- ## [4016. Maximum Area of Two Non-Overlapping Square Submatrices](https://leetcode.com/problems/maximum-area-of-two-non-overlapping-square-submatrices/solutions/8456932/omn-time-space-dp-simple-intuitive-expla-x1pl)

---

_Explanation source: [original post](https://leetcode.com/problems/largest-1-bordered-square/solutions/8461547/)_

```java
import java.util.*;

public class Solution1139_Largest1BorderedSquare_Approach1 {
    public int largest1BorderedSquare(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int rowPrefix[][] = new int[n][m];
        int colPrefix[][] = new int[n][m];
        for(int i=0; i<n; ++i) {
            for(int j=0; j<m; ++j) {
                if(grid[i][j] == 1) {
                    rowPrefix[i][j] = 1 + (j>0 ? rowPrefix[i][j-1] : 0);
                    colPrefix[i][j] = 1 + (i>0 ? colPrefix[i-1][j] : 0);
                }
            }
        }

        int maxSide = 0;
        for(int i=0; i<n; ++i) {
            for(int j=0; j<m; ++j) {
                int bottom = rowPrefix[i][j];
                int right = colPrefix[i][j];
                int k = Math.min(bottom, right);
                while(k > maxSide) {
                    int top = rowPrefix[i-k+1][j];
                    int left = colPrefix[i][j-k+1];
                    if(top >= k && left >= k) {
                        maxSide = k;
                        break;
                    }
                    --k;
                }
            }
        }
        int maxArea = maxSide * maxSide;

        return maxArea;
    }
}
```

### 💡 Approach 2: Easiest Java Solution!!! — [`Solution1139_Largest1BorderedSquare_Approach2.java`](./Solution1139_Largest1BorderedSquare_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/largest-1-bordered-square/solutions/8429060/)_

```java
import java.util.*;

public class Solution1139_Largest1BorderedSquare_Approach2 {
    public int largest1BorderedSquare(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int ans=0;
        for(int i=0;i<m;i++)
            {
                for(int j=0;j<n;j++)
                    {
                        for(int k=1;k<=m;k++)
                            {
                                if(i+k <= m && j+k <= n)
                                {
                                boolean res = solve(grid,m,n,i,j,k);
                                  if(res)
                                     ans=Math.max(ans,k*k);
                                }
                            }
                    }
            }
        return ans;
    }
    public boolean solve(int grid[][],int m,int n,int r,int c,int k)
    {
        for(int i=r;i<r+k;i++)
            {
                for(int j=c;j<c+k;j++)
                    {
                        if(i==r || i==r+k-1 || j==c || j==c+k-1)
                        {
                            if(grid[i][j]==0)return false;
                        }
                    }
            }
        return true;
    }
}
```

### 💡 Approach 3: DP: DPs for Directions — [`Solution1139_Largest1BorderedSquare_Approach3.java`](./Solution1139_Largest1BorderedSquare_Approach3.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

_Explanation source: [original post](https://leetcode.com/problems/largest-1-bordered-square/solutions/7495570/)_

```java
import java.util.*;

public class Solution1139_Largest1BorderedSquare_Approach3 {
    public int largest1BorderedSquare(int[][] grid) {
        // corner case
        if (grid.length == 0 || grid[0].length == 0) return 0;

        // build 2 DPs
        int[][] rightDP, downDP;
        int[][][] dps;

        dps = buildRightDownDPs(grid);
        rightDP = dps[0]; downDP = dps[1];

        // construct result
        int result = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                // find the max valid square_edge_len for current TopLeft Corner
                for (
                    int edgeLen = Math.min(rightDP[i][j], downDP[i][j]); 
                    edgeLen >= 1; edgeLen--
                ) {
                    // current topRight corner is:   {i,         j + k - 1}
                    // current bottomLeft corner is: {i + k - 1, j        }
                    if (
                        downDP[i][j + edgeLen - 1] >= edgeLen &&
                        rightDP[i + edgeLen - 1][j] >= edgeLen
                    ) {
                        // update result
                        result = Math.max(result, edgeLen); // store maxEdgeLen, NOT area
                        break;
                    }
                }
            }
        }

        return result * result;
    }

    private int[][][] buildRightDownDPs(int[][] arr) {
        int[][] rightDP = new int[arr.length][arr[0].length];
        int[][] downDP = new int[arr.length][arr[0].length];

        int rows = arr.length;
        int cols = arr[0].length;

        for (int i = rows - 1; i >= 0; i--) {
            for (int j = cols - 1; j >= 0; j--) {
                // fill rightDP
                rightDP[i][j] = (arr[i][j] == 1) ? 1 : 0;
                if (!(arr[i][j] == 0 || j == cols - 1))
                    rightDP[i][j] += rightDP[i][j + 1];

                // fill downDP
                downDP[i][j] = (arr[i][j] == 1) ? 1 : 0;
                if (!(arr[i][j] == 0 || i == rows - 1))
                    downDP[i][j] += downDP[i + 1][j];
            }
        }

        return new int[][][]{rightDP, downDP};
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1139_Largest1BorderedSquare_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1139_largest_1_bordered_square/java/Solution1139_Largest1BorderedSquare_Approach1Test.java)
- [`Solution1139_Largest1BorderedSquare_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1139_largest_1_bordered_square/java/Solution1139_Largest1BorderedSquare_Approach2Test.java)
- [`Solution1139_Largest1BorderedSquare_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1139_largest_1_bordered_square/java/Solution1139_Largest1BorderedSquare_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
