<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2711 — Difference of Number of Distinct Values on Diagonals

### *Matrices & Grids · Array, Hash Table, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2711** | 🟡 Medium | Array, Hash Table, Matrix | [`Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach1.java`](./Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach1.java) · [`Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach2.java`](./Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach2.java) | [Open Problem](https://leetcode.com/problems/difference-of-number-of-distinct-values-on-diagonals/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a 2D `grid` of size `m x n`, you should find the matrix `answer` of size `m x n`.

The cell `answer[r][c]` is calculated by looking at the diagonal values of the cell `grid[r][c]`:

  * Let `leftAbove[r][c]` be the number of **distinct** values on the diagonal to the left and above the cell `grid[r][c]` not including the cell `grid[r][c]` itself.
  * Let `rightBelow[r][c]` be the number of **distinct** values on the diagonal to the right and below the cell `grid[r][c]`, not including the cell `grid[r][c]` itself.
  * Then `answer[r][c] = |leftAbove[r][c] - rightBelow[r][c]|`.



A **matrix diagonal** is a diagonal line of cells starting from some cell in either the topmost row or leftmost column and going in the bottom-right direction until the end of the matrix is reached.

  * For example, in the below diagram the diagonal is highlighted using the cell with indices `(2, 3)` colored gray: 
    * Red-colored cells are left and above the cell.
    * Blue-colored cells are right and below the cell.



![](./images/lc_2711_difference_of_number_of_distinct_values_on_diagonals_img1.png)

Return the matrix `answer`.

**Example 1:**

**Input:** grid = [[1,2,3],[3,1,5],[3,2,1]]

**Output:** Output: [[1,1,0],[1,0,1],[0,1,1]]

**Explanation:**

To calculate the `answer` cells:

answer | left-above elements | leftAbove | right-below elements | rightBelow | |leftAbove - rightBelow|  
---|---|---|---|---|---  
[0][0] | [] | 0 | [grid[1][1], grid[2][2]] | |{1, 1}| = 1 | 1  
[0][1] | [] | 0 | [grid[1][2]] | |{5}| = 1 | 1  
[0][2] | [] | 0 | [] | 0 | 0  
[1][0] | [] | 0 | [grid[2][1]] | |{2}| = 1 | 1  
[1][1] | [grid[0][0]] | |{1}| = 1 | [grid[2][2]] | |{1}| = 1 | 0  
[1][2] | [grid[0][1]] | |{2}| = 1 | [] | 0 | 1  
[2][0] | [] | 0 | [] | 0 | 0  
[2][1] | [grid[1][0]] | |{3}| = 1 | [] | 0 | 1  
[2][2] | [grid[0][0], grid[1][1]] | |{1, 1}| = 1 | [] | 0 | 1  
  
**Example 2:**

**Input:** grid = [[1]]

**Output:** Output: [[0]]

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n, grid[i][j] <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Java Solution!!! — [`Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach1.java`](./Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/difference-of-number-of-distinct-values-on-diagonals/solutions/8471712/)_

```java
import java.util.*;

public class Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach1 {
    public int[][] differenceOfDistinctValues(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int res[][]=new int[m][n];
        for(int i=0;i<m;i++)
            {
                for(int j=0;j<n;j++)
                    {
                        int r = i;
                        int c = j;
                        Set<Integer> left = new HashSet<>();
                        Set<Integer> right = new HashSet<>();
                        while(r > 0 && c > 0)
                            {
                                r--;
                                c--;
                                left.add(grid[r][c]);
                            }
                        r=i;
                        c=j;
                        while(r < m-1 && c < n-1)
                            {
                                r++;
                                c++;
                                right.add(grid[r][c]);
                            }
                        res[i][j] = Math.abs(right.size()-left.size());
                    }
            }
        return res;
    }
}
```

### 💡 Approach 2: Solution with QUESTION explanation ✅ || Easy for beginners ✅ — [`Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach2.java`](./Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach2.java)

#### 📝 Explanation

**Question Explanation**

The question asks to find the absolute difference between the distinct numbers on the left and the right side of the diagonal passing through it.

**Approach**

Simply go to each cell and add both the parts of the diagonal in a set and return their absolute size difference.

**Complexity**

- Time complexity: O(n^2)

- Space complexity: O(n^2)

_Explanation source: [original post](https://leetcode.com/problems/difference-of-number-of-distinct-values-on-diagonals/solutions/7242397/)_

```java
import java.util.*;

public class Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach2 {
    public int[][] differenceOfDistinctValues(int[][] grid) {
        int m = grid.length , n = grid[0].length;
        int ans[][] = new int[m][n];
        int t1 = 0 , t2 = 0;

        for(int i = 0 ; i < m ; i++){
            for(int j = 0 ; j < n ; j++){        
                ans[i][j] = Math.abs(funcL(grid, i, j) - funcR(grid, i, j, m, n));
            }
        }
        return ans;
    }
    private int funcL(int[][] grid , int i , int j){
        HashSet<Integer> set = new HashSet<>();
        int t1 = i-1, t2 = j-1;
        while(t1 >= 0 && t2 >=0){
            set.add(grid[t1--][t2--]);
        }
        return set.size();
    }
    private int funcR(int[][] grid , int i , int j , int m , int n){
        HashSet<Integer> set = new HashSet<>();
        int t1 = i+1, t2 = j+1;
        while(t1 < m && t2 < n){
            set.add(grid[t1++][t2++]);
        }
        return set.size();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2711_difference_of_number_of_distinct_values_on_diagonals/java/Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach1Test.java)
- [`Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2711_difference_of_number_of_distinct_values_on_diagonals/java/Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
