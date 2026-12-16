<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3070 — Count Submatrices with Top-Left Element and Sum Less Than k

### *Matrices & Grids · Array, Matrix, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3070** | 🟡 Medium | Array, Matrix, Prefix Sum | [`Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1.java`](./Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1.java) · [`Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach2.java`](./Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach2.java) · [`Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach3.java`](./Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-submatrices-with-top-left-element-and-sum-less-than-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer matrix `grid` and an integer `k`.

Return _the**number** of submatrices that contain the top-left element of the_ `grid`, _and have a sum less than or equal to_`k`.

**Example 1:**

![](./images/lc_3070_count_submatrices_with_top_left_element_and_sum_less_than_k_img1.png)
    
    
    **Input:** grid = [[7,6,3],[6,6,1]], k = 18
    **Output:** 4
    **Explanation:** There are only 4 submatrices, shown in the image above, that contain the top-left element of grid, and have a sum less than or equal to 18.

**Example 2:**

![](./images/lc_3070_count_submatrices_with_top_left_element_and_sum_less_than_k_img2.png)
    
    
    **Input:** grid = [[7,2,9],[1,5,0],[2,6,6]], k = 20
    **Output:** 6
    **Explanation:** There are only 6 submatrices, shown in the image above, that contain the top-left element of grid, and have a sum less than or equal to 20.
    

**Constraints:**

  * `m == grid.length `
  * `n == grid[i].length`
  * `1 <= n, m <= 1000 `
  * `0 <= grid[i][j] <= 1000`
  * `1 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1.java`](./Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1.java)

```java
import java.util.*;

public class Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1 {

    public int countSubmatrices(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        int[] cols = new int[n];
        int res = 0;

        for (int i = 0; i < m; i++) {
            int rows = 0;
            for (int j = 0; j < n; j++) {
                cols[j] += grid[i][j];
                rows += cols[j];
                if (rows <= k) {
                    res++;
                }
            }
        }

        return res;
    }
}
```

### 💡 Approach 2: 2D Prefix Sum | Begineer Friendly ✨ | with Dry Run  — [`Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach2.java`](./Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach2.java)

#### 📝 Explanation

**Intuition**

... Every valid submatrix must start at `(0,0)`,  so we only care about top-left anchored rectangles.
... A 2D prefix sum gives us the sum of any such rectangle in O(1).
... We can build the prefix sum on the fly while scanning, and check the condition at each cell instantly.
... No need for a separate pass , compute and check in one go.

---

**Approach**

We use a `(m+1) x (n+1)` prefix sum table `px`, padded with zeros on the top and left to avoid boundary checks.

Take this example grid and its prefix sum table built side by side:

At each cell `(i,j)` in the grid, we fill `px[i+1][j+1]` using:

... `px[i][j+1]` is the sum of everything above.
... `px[i+1][j]` is the sum of everything to the left.
... `px[i][j]` is subtracted because the top-left overlap gets counted twice.

After computing `px[i+1][j+1]`, if it is `<= k`, we count this submatrix.

---

**Dry Run**

**i=0:**

**i=1:**

**i=2:**

**Answer = 6 ✓**

---

**Complexity**

- Time complexity: $$O(m \times n)$$ ... one pass through every cell, O(1) work each.

- Space complexity: $$O(m \times n)$$ ... for the prefix sum table of size `(m+1) x (n+1)`.

---

_Explanation source: [original post](https://leetcode.com/problems/count-submatrices-with-top-left-element-and-sum-less-than-k/solutions/7655586/)_

```java
import java.util.*;

// Added using AI
public class Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach2 {
    public int countSubmatrices(int[][] grid, int k) {
        int m = grid.length, n = grid[0].length;
        int ans = 0;
        int[][] px = new int[m + 1][n + 1];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                px[i+1][j+1] = grid[i][j] + px[i][j+1] + px[i+1][j] - px[i][j];
                if (px[i+1][j+1] <= k) ans++;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: beats 99.4%| solved using prefix sum and used Early stopping conditions | video solution available — [`Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach3.java`](./Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach3.java)

#### 📝 Explanation

**Intuition**

Steps:
1. consider every index(i,j) as the bottom right corner
2. find sum of the submatrix from (0,0) to (i,j)
3. used 2d prefix sum, sum[i][j] = sum[i-1][j] + sum[i][j-1] - sum[i-1][j-1] + grid[i][j]
4. sum[i][j]<= k then increase answer by one
5. sum[i][j] > k, so then we should check the next columns of the row as in those also sum>k
6. sum[i][j]>k and j==0 stop here only

**Please Upvote if you get the solution**

_Explanation source: [original post](https://leetcode.com/problems/count-submatrices-with-top-left-element-and-sum-less-than-k/solutions/7655404/)_

```java
import java.util.*;

public class Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach3 {
    public int countSubmatrices(int[][] grid, int k) {
        int m = grid.length, n = grid[0].length;
        int ans = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                long up = (i > 0 ? grid[i - 1][j] : 0);
                long left = (j > 0 ? grid[i][j - 1] : 0);
                long diag = (i > 0 && j > 0 ? grid[i - 1][j - 1] : 0);

                grid[i][j] = (int)(grid[i][j] + up + left - diag);

                if (grid[i][j] <= k) {
                    ans++;
                } else {
                    if (j == 0) return ans;
                    break;
                }
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_3070_count_submatrices_with_top_left_element_and_sum_less_than_k/java/Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1Test.java)
- [`Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_3070_count_submatrices_with_top_left_element_and_sum_less_than_k/java/Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach2Test.java)
- [`Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_3070_count_submatrices_with_top_left_element_and_sum_less_than_k/java/Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
