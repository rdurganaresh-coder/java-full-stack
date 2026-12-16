<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #764 — Largest Plus Sign

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#764** | 🟡 Medium | Array, Dynamic Programming | [`Solution0764_LargestPlusSign_Approach1.java`](./Solution0764_LargestPlusSign_Approach1.java) · [`Solution0764_LargestPlusSign_Approach2.java`](./Solution0764_LargestPlusSign_Approach2.java) | [Open Problem](https://leetcode.com/problems/largest-plus-sign/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n`. You have an `n x n` binary grid `grid` with all values initially `1`'s except for some indices given in the array `mines`. The `i^th` element of the array `mines` is defined as `mines[i] = [x_i, y_i]` where `grid[x_i][y_i] == 0`.

Return _the order of the largest**axis-aligned** plus sign of _1 _'s contained in_`grid`. If there is none, return `0`.

An **axis-aligned plus sign** of `1`'s of order `k` has some center `grid[r][c] == 1` along with four arms of length `k - 1` going up, down, left, and right, and made of `1`'s. Note that there could be `0`'s or `1`'s beyond the arms of the plus sign, only the relevant area of the plus sign is checked for `1`'s.

**Example 1:**

![](./images/lc_0764_largest_plus_sign_img1.jpg)
    
    
    **Input:** n = 5, mines = [[4,2]]
    **Output:** 2
    **Explanation:** In the above grid, the largest plus sign can only be of order 2. One of them is shown.
    

**Example 2:**

![](./images/lc_0764_largest_plus_sign_img2.jpg)
    
    
    **Input:** n = 1, mines = [[0,0]]
    **Output:** 0
    **Explanation:** There is no plus sign, so return 0.
    

**Constraints:**

  * `1 <= n <= 500`
  * `1 <= mines.length <= 5000`
  * `0 <= x_i, y_i < n`
  * All the pairs `(x_i, y_i)` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0764_LargestPlusSign_Approach1.java`](./Solution0764_LargestPlusSign_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The code aims to find the maximum order of the largest plus sign that can be formed in a grid of size n, while considering the presence of mines at certain positions within the grid. The grid is represented by a 2D array where each cell initially contains a value of 1 (indicating no mine). Mines are represented by setting specific cells to 0.

Here\'s a summary of the code:
**Inner Class Total:**

This class represents the lengths of arms (left, right, up, down) for each cell in the grid.
It has four integer fields: l, r, u, d, representing the lengths of the left, right, up, and down arms respectively.
The constructor initializes these fields with the provided values.

**orderOfLargestPlusSign Method:**

This method takes two parameters: n (an integer representing the size of the grid) and mine (a 2D array representing the positions of mines).

**Initializing the Grid:**

The method initializes a 2D array called mines to represent the grid. Initially, all cells are set to 1, indicating no mines.
It uses Arrays.fill() method to initialize each row of the grid with 1s.

**Setting Mines:**

The method iterates through the mine array, which contains the positions of mines, and sets the corresponding cells in the mines grid to 0, indicating the presence of a mine.

**Initializing nums Array:**

The method initializes another 2D array called nums of type Total to store the lengths of arms for each cell.
It iterates through each cell of the grid and initializes the corresponding cell in the nums array with a new instance of the Total class, initializing all arm lengths to 0.

**Calculating Arm Lengths:**

The method iterates through each row of the grid to calculate the lengths of the left and right arms for each cell.
It maintains a sum variable to keep track of the consecutive empty cells encountered (indicating the length of the arm).
If a mine is encountered, the sum is reset to 0, otherwise, it is incremented for each consecutive empty cell.

**Similar Process for Columns:**

The method then repeats a similar process for columns to calculate the lengths of the up and down arms for each cell.

**Finding Maximum Order:**

Once all arm lengths are calculated for each cell, the method iterates through the nums array to find the minimum of the lengths of all four arms for each cell.
It keeps track of the maximum of these minimums, which represents the order of the largest plus sign that can be formed.

**Returning the Result:**

Finally, the method returns the maximum order of the largest plus sign that can be formed considering the positions of mines.

_Explanation source: [original post](https://leetcode.com/problems/largest-plus-sign/solutions/5016119/)_

```java
import java.util.*;

public class Solution0764_LargestPlusSign_Approach1 {
    public int orderOfLargestPlusSign(int N, int[][] mines) {
        Set<Integer> banned = new HashSet();
        for (int[] mine: mines)
            banned.add(mine[0] * N + mine[1]);
            
        int ans = 0;
        for (int r = 0; r < N; ++r) for (int c = 0; c < N; ++c) {
            int k = 0;
            while (k <= r && r < N-k && k <= c && c < N-k &&
                    !banned.contains((r-k)*N + c) &&
                    !banned.contains((r+k)*N + c) &&
                    !banned.contains(r*N + c-k) &&
                    !banned.contains(r*N + c+k))
                k++;
            
            ans = Math.max(ans, k);
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0764_LargestPlusSign_Approach2.java`](./Solution0764_LargestPlusSign_Approach2.java)

```java
import java.util.*;

public class Solution0764_LargestPlusSign_Approach2 {
    public int orderOfLargestPlusSign(int N, int[][] mines) {
        Set<Integer> banned = new HashSet();
        int[][] dp = new int[N][N];
        
        for (int[] mine: mines)
            banned.add(mine[0] * N + mine[1]);
        int ans = 0, count;
        
        for (int r = 0; r < N; ++r) {
            count = 0;
            for (int c = 0; c < N; ++c) {
                count = banned.contains(r*N + c) ? 0 : count + 1;
                dp[r][c] = count;
            }
            
            count = 0;
            for (int c = N-1; c >= 0; --c) {
                count = banned.contains(r*N + c) ? 0 : count + 1;
                dp[r][c] = Math.min(dp[r][c], count);
            }
        }
        
        for (int c = 0; c < N; ++c) {
            count = 0;
            for (int r = 0; r < N; ++r) {
                count = banned.contains(r*N + c) ? 0 : count + 1;
                dp[r][c] = Math.min(dp[r][c], count);
            }
            
            count = 0;
            for (int r = N-1; r >= 0; --r) {
                count = banned.contains(r*N + c) ? 0 : count + 1;
                dp[r][c] = Math.min(dp[r][c], count);
                ans = Math.max(ans, dp[r][c]);
            }
        }
        
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0764_LargestPlusSign_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0764_largest_plus_sign/java/Solution0764_LargestPlusSign_Approach1Test.java)
- [`Solution0764_LargestPlusSign_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0764_largest_plus_sign/java/Solution0764_LargestPlusSign_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
