[← Back to Dynamic Programming](../../README.md)

# 🧩 #62 — Unique Paths (Python)

## 📖 Problem Statement

There is a robot on an `m x n` grid. The robot is initially located at the **top-left corner** (i.e., `grid[0][0]`). The robot tries to move to the **bottom-right corner** (i.e., `grid[m - 1][n - 1]`). The robot can only move either down or right at any point in time.

Given the two integers `m` and `n`, return _the number of possible unique paths that the robot can take to reach the bottom-right corner_.

The test cases are generated so that the answer will be less than or equal to `2 * 10^9`.

**Example 1:**

![](../java/images/lc_0062_unique_paths_img1.png)
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution0062_UniquePaths_Approach1_test.py`](../../../../../../test/python/dp/lc_0062_unique_paths/Solution0062_UniquePaths_Approach1_test.py) · [`Solution0062_UniquePaths_Approach2_test.py`](../../../../../../test/python/dp/lc_0062_unique_paths/Solution0062_UniquePaths_Approach2_test.py)

### 🐍 Python 1: 【Video】Calculating up + left — [`Solution0062_UniquePaths_Approach1.py`](./Solution0062_UniquePaths_Approach1.py)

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

```python
class Solution0062_UniquePaths_Approach1:
    def uniquePaths(self, m: int, n: int) -> int:

        aboveRow = [1] * n

        for _ in range(m - 1):
            currentRow = [1] * n
            for i in range(1, n):
                currentRow[i] = currentRow[i-1] + aboveRow[i]
            aboveRow = currentRow

        return aboveRow[-1]
```

### 🐍 Python 2: NeetCode Python — [`Solution0062_UniquePaths_Approach2.py`](./Solution0062_UniquePaths_Approach2.py)

```python
class Solution0062_UniquePaths_Approach2:
    def uniquePaths(self, m: int, n: int) -> int:
        row = [1] * n

        for i in range(m - 1):
            newRow = [1] * n
            for j in range(n - 2, -1, -1):
                newRow[j] = newRow[j + 1] + row[j]
            row = newRow
        return row[0]

        # O(n * m) O(n)
```
