<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #62 — Unique Paths

### *Dynamic Programming · Math, Dynamic Programming, Combinatorics*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#62** | 🟡 Medium | Math, Dynamic Programming, Combinatorics | [`Solution0062_UniquePaths_Approach1.java`](./Solution0062_UniquePaths_Approach1.java) · [`Solution0062_UniquePaths_Approach2.java`](./Solution0062_UniquePaths_Approach2.java) | [Open Problem](https://leetcode.com/problems/unique-paths/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a robot on an `m x n` grid. The robot is initially located at the **top-left corner** (i.e., `grid[0][0]`). The robot tries to move to the **bottom-right corner** (i.e., `grid[m - 1][n - 1]`). The robot can only move either down or right at any point in time.

Given the two integers `m` and `n`, return _the number of possible unique paths that the robot can take to reach the bottom-right corner_.

The test cases are generated so that the answer will be less than or equal to `2 * 10^9`.

**Example 1:**

![](./images/lc_0062_unique_paths_img1.png)
    
    
    **Input:** m = 3, n = 7
    **Output:** 28
    

**Example 2:**
    
    
    **Input:** m = 3, n = 2
    **Output:** 3
    **Explanation:** From the top-left corner, there are a total of 3 ways to reach the bottom-right corner:
    1. Right -> Down -> Down
    2. Down -> Down -> Right
    3. Down -> Right -> Down
    

**Constraints:**

  * `1 <= m, n <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Calculating up + left — [`Solution0062_UniquePaths_Approach1.java`](./Solution0062_UniquePaths_Approach1.java)

#### 📝 Explanation

**Understanding the Unique Paths Problem with Visual Insights**

In this article, we will dive into the logic behind solving the classic unique paths problem, focusing on a grid-based dynamic programming approach. To make the explanation more intuitive, we’ll use both code and visualizations.

---

**Solution Video**

**[⭐️ Unique Paths video is available from here](https://youtu.be/6NorAYw7NMU)**

■ Timeline of the video

`0:03` Explain key points
`4:33` Coding
`6:21` Time Complexity and Space Complexity
`6:34` Explain key points for the second solution
`6:34` Coding for the second solution
`9:14` Time Complexity and Space Complexity for the second solution
`9:34` Coding for the third solution
`10:36` Time Complexity and Space Complexity for the third solution

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Problem Statement**

Imagine an `m x n` grid. You start at the top-left corner and aim to reach the bottom-right corner. You are allowed to move only right or down at each step. The task is to compute the total number of unique paths to the destination.

**Visualization of the Problem**

Below is a visual representation of a 3x3 grid where the number in each cell indicates how many unique paths lead to that cell:

- Starting from the top-left, you can only move right or down.
- Each cell value is the sum of the paths coming from the cell above and the cell to the left.
- For example, the value `6` in the bottom-right corner is calculated as `3 (from above) + 3 (from left)`.

---

**Step by Step Explanation**

**1. **Initialization**

We initialize a list `aboveRow` with `n` elements, all set to `1`. This represents the first row of the grid, where there’s exactly one way to reach any cell (by moving only right).

**2. **Dynamic Programming Loop**

For each of the remaining rows, we:
1. Initialize `currentRow` as a new list of ones.
2. Update the value of each cell (starting from the second column) as the sum of the cell to its left (`currentRow[i-1]`) and the cell above it (`aboveRow[i]`).
3. Replace `aboveRow` with `currentRow` to prepare for the next iteration.

**3. **Result**

After processing all rows, the last value in `aboveRow` represents the number of unique paths to the bottom-right corner.

**Visual Representation of the Algorithm**

Below is a step-by-step visualization for a 3x3 grid:

**Iteration 1 (First row is initialized)**

**Iteration 2 (Second row)**

- Start with `currentRow = [1, 1, 1]`.
- Update each cell:
  - `currentRow[1] = currentRow[0] + aboveRow[1] = 1 + 1 = 2`
  - `currentRow[2] = currentRow[1] + aboveRow[2] = 2 + 1 = 3`
- `currentRow` becomes `[1, 2, 3]`, which is now `aboveRow` for the next iteration.

**Iteration 3 (Third row)**

- Start with `currentRow = [1, 1, 1]`.
- Update each cell:
  - `currentRow[1] = currentRow[0] + aboveRow[1] = 1 + 2 = 3`
  - `currentRow[2] = currentRow[1] + aboveRow[2] = 3 + 3 = 6`
- `currentRow` becomes `[1, 3, 6]`.

Final `aboveRow` is `[1, 3, 6]`, and the result is `6`.

**Complexity Analysis**

- **Time Complexity**: The algorithm processes each cell in the grid once, resulting in `O(m × n)`.
- **Space Complexity**: Only two rows are maintained at any time, so space usage is `O(n)`.

**Conclusion**

This solution effectively uses dynamic programming principles to calculate unique paths while keeping space usage minimal. The visualization of the grid and the algorithmic steps helps demystify the process and showcases the power of dynamic programming in solving grid-based problems.

---

Thank you for reading my post.

**■ Subscribe URL**

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

_Explanation source: [original post](https://leetcode.com/problems/unique-paths/solutions/8509816/)_

```java
import java.util.*;

public class Solution0062_UniquePaths_Approach1 {
    public int uniquePaths(int m, int n) {
        int[] aboveRow = new int[n];
        Arrays.fill(aboveRow, 1);

        for (int row = 1; row < m; row++) {
            int[] currentRow = new int[n];
            Arrays.fill(currentRow, 1);
            for (int col = 1; col < n; col++) {
                currentRow[col] = currentRow[col - 1] + aboveRow[col];
            }
            aboveRow = currentRow;
        }

        return aboveRow[n - 1];        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0062_UniquePaths_Approach2.java`](./Solution0062_UniquePaths_Approach2.java)

```java
import java.util.*;

public class Solution0062_UniquePaths_Approach2 {

    // Dynamic programming: TC = O(m*n), SC = O(m*n)
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];

        // Fill out last row
        for (int j = 0; j < n; j++) {
            dp[m - 1][j] = 1;
        }

        // Fill out last column
        for (int i = 0; i < m; i++) {
            dp[i][n - 1] = 1;
        }

        for (int i = m - 2; i >= 0; i--) {
            for (int j = n - 2; j >= 0; j--) {
                dp[i][j] = dp[i][j + 1] + dp[i + 1][j];
            }
        }
        return dp[0][0];
    }

    // Dynamic programming: TC = O(m*n), SC = O(min(m,n))
    public int uniquePaths2(int m, int n) {
        if (m <= 0 || n <= 0) return 0;

        int[] dp = new int[n];
        for (int i = 0; i < n; i++)
            dp[i] = 1;

        for (int i = 1; i < m; i++)
            for (int j = 1; j < n; j++)
                dp[j] += dp[j - 1];

        return dp[n - 1];
    }

    // Combinatorics: TC = O(min(m,n)), SC = O(1)
    // result = C(m + n, n) = (m + n)! / (m! * n!)
    public int uniquePaths3(int m, int n) {
        if (m <= 0 || n <= 0) return 0;

        if (m < n) return uniquePaths3(n, m);

        m--;
        n--;
        long res = 1;
        for (int i = 1; i <= n; i++) {
            res *= (m + i);
            res /= i;
        }
        return (int)res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0062_UniquePaths_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0062_unique_paths/java/Solution0062_UniquePaths_Approach1Test.java)
- [`Solution0062_UniquePaths_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0062_unique_paths/java/Solution0062_UniquePaths_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
