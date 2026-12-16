<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2428 — Maximum Sum of an Hourglass

### *Matrices & Grids · Array, Matrix, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2428** | 🟡 Medium | Array, Matrix, Prefix Sum | [`Solution2428_MaximumSumOfAnHourglass_Approach1.java`](./Solution2428_MaximumSumOfAnHourglass_Approach1.java) · [`Solution2428_MaximumSumOfAnHourglass_Approach2.java`](./Solution2428_MaximumSumOfAnHourglass_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-sum-of-an-hourglass/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` integer matrix `grid`.

We define an **hourglass** as a part of the matrix with the following form:

![](./images/lc_2428_maximum_sum_of_an_hourglass_img1.jpg)

Return _the**maximum** sum of the elements of an hourglass_.

**Note** that an hourglass cannot be rotated and must be entirely contained within the matrix.

**Example 1:**

![](./images/lc_2428_maximum_sum_of_an_hourglass_img2.jpg)
    
    
    **Input:** grid = [[6,2,1,3],[4,2,1,5],[9,2,8,7],[4,1,2,9]]
    **Output:** 30
    **Explanation:** The cells shown above represent the hourglass with the maximum sum: 6 + 2 + 1 + 2 + 9 + 2 + 8 = 30.
    

**Example 2:**

![](./images/lc_2428_maximum_sum_of_an_hourglass_img3.jpg)
    
    
    **Input:** grid = [[1,2,3],[4,5,6],[7,8,9]]
    **Output:** 35
    **Explanation:** There is only one hourglass in the matrix, with the sum: 1 + 2 + 3 + 5 + 7 + 8 + 9 = 35.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `3 <= m, n <= 150`
  * `0 <= grid[i][j] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Maximum sum of an hourglass  — [`Solution2428_MaximumSumOfAnHourglass_Approach1.java`](./Solution2428_MaximumSumOfAnHourglass_Approach1.java)

#### 📝 Explanation

**Intuition**

An hourglass consists of 7 elements in a 3 × 3 sub-grid:

a b c
  d
e f g

So, we can check every possible 3 × 3 sub-grid in the given matrix and calculate its hourglass sum. We keep track of the maximum sum found.
**Approach**

Find the number of rows m and columns n.
Use two nested loops to consider every possible starting position (i, j) of a 3 × 3 sub-grid.
For each position, calculate the hourglass sum using the solve() function.
While calculating the sum, skip the two middle-side elements:
(r + 1, c)
(r + 1, c + 2)
Update ans with the maximum hourglass sum.
Return ans.

**Complexity**

Time complexity: O(m × n)

Each possible 3 × 3 sub-grid takes constant time (9 cells) to process.

Space complexity: O(1)

Only a few variables are used apart from the input grid.

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-of-an-hourglass/solutions/8494661/)_

```java
import java.util.*;

public class Solution2428_MaximumSumOfAnHourglass_Approach1 {
    public int maxSum(int[][] grid) {
        int m  = grid.length;
        int n = grid[0].length;
        int ans = 0;
        for(int i=0;i<=(m-3);i++){
            for(int j = 0;j<=(n-3);j++){
                int sum = solve(i,j,grid);
                ans  = Math.max(ans,sum);
            }
        }
        return ans;
    }
    public int solve(int r,int c,int grid[][]){
        int sum = 0;
        for (int i = r;i<(r+3);i++){
            for(int j = c;j<(c+3);j++){
                if((i==r+1&&j==c)||(i==r+1&&j==c+2)){
                    continue;
                }
                sum+=grid[i][j];
            }
        }
        return sum;
    }
}
```

### 💡 Approach 2: 2428. Maximum Sum of an Hourglass — [`Solution2428_MaximumSumOfAnHourglass_Approach2.java`](./Solution2428_MaximumSumOfAnHourglass_Approach2.java)

#### 📝 Explanation

**Intuition**

- The problem asks us to find the maximum sum of an "hourglass" shape within a 2D matrix.
- An hourglass is formed within a 3x3 subgrid by taking the top 3 elements, the exact middle element, and the bottom 3 elements (7 elements in total).
- Since we need to find the absolute maximum sum, a brute-force sliding window approach works perfectly.
- We can simply treat every valid cell as the potential top-left corner of a 3x3 square, extract the hourglass shape, sum its 7 values, and keep a running maximum.

**Approach**

1. Store the total number of rows in `n` and columns in `m` from the given `grid`.
2. Initialize an integer variable `maxSum` to `0` to keep track of the highest sum we encounter.
3. Start an outer loop with index `i` representing the rows. Iterate from `0` up to `n - 3` (using the condition `< n - 2`). We stop early because an hourglass needs exactly 3 consecutive rows to fit inside the grid.
4. Start an inner loop with index `j` representing the columns. Iterate from `0` up to `m - 3` (using the condition `< m - 2`). We stop early here because an hourglass needs exactly 3 consecutive columns.
5. Inside the nested loops, calculate the sum of the 7 specific cells that make up the hourglass starting at the top-left coordinate `(i, j)`.
6. Compare this calculated sum against the current `maxSum` using `Math.max()`, and update `maxSum` if the newly calculated sum is larger.
7. Once all possible hourglass shapes have been evaluated by the loops, return the final `maxSum`.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-of-an-hourglass/solutions/7725202/)_

```java
import java.util.*;

public class Solution2428_MaximumSumOfAnHourglass_Approach2 {
    public int maxSum(int[][] grid) {
        int n = grid.length , m = grid[0].length;
        int maxSum = 0;
        for(int i = 0; i < n - 2; i++){ // Rows
            for(int j = 0; j < m - 2; j++){ // Cols
                maxSum = Math.max(maxSum, (grid[i][j] + grid[i][j + 1] + grid[i][j + 2] +
                                grid[i + 1][j + 1] + grid[i + 2][j] +
                                grid[i + 2][j + 1] + grid[i + 2][j + 2]));
            }
        }
        return maxSum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2428_MaximumSumOfAnHourglass_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2428_maximum_sum_of_an_hourglass/java/Solution2428_MaximumSumOfAnHourglass_Approach1Test.java)
- [`Solution2428_MaximumSumOfAnHourglass_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2428_maximum_sum_of_an_hourglass/java/Solution2428_MaximumSumOfAnHourglass_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
