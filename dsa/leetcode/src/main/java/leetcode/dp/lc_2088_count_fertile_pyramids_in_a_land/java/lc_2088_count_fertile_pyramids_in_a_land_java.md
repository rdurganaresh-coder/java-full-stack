<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2088 — Count Fertile Pyramids in a Land

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2088** | 🔴 Hard | Array, Dynamic Programming, Matrix | [`Solution2088_CountFertilePyramidsInALand_Approach1.java`](./Solution2088_CountFertilePyramidsInALand_Approach1.java) · [`Solution2088_CountFertilePyramidsInALand_Approach2.java`](./Solution2088_CountFertilePyramidsInALand_Approach2.java) · [`Solution2088_CountFertilePyramidsInALand_Approach3.java`](./Solution2088_CountFertilePyramidsInALand_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-fertile-pyramids-in-a-land/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A farmer has a **rectangular grid** of land with `m` rows and `n` columns that can be divided into unit cells. Each cell is either **fertile** (represented by a `1`) or **barren** (represented by a `0`). All cells outside the grid are considered barren.

A **pyramidal plot** of land can be defined as a set of cells with the following criteria:

  1. The number of cells in the set has to be **greater than**`1` and all cells must be **fertile**.
  2. The **apex** of a pyramid is the **topmost** cell of the pyramid. The **height** of a pyramid is the number of rows it covers. Let `(r, c)` be the apex of the pyramid, and its height be `h`. Then, the plot comprises of cells `(i, j)` where `r <= i <= r + h - 1` **and** `c - (i - r) <= j <= c + (i - r)`.



An **inverse pyramidal plot** of land can be defined as a set of cells with similar criteria:

  1. The number of cells in the set has to be **greater than**`1` and all cells must be **fertile**.
  2. The **apex** of an inverse pyramid is the **bottommost** cell of the inverse pyramid. The **height** of an inverse pyramid is the number of rows it covers. Let `(r, c)` be the apex of the pyramid, and its height be `h`. Then, the plot comprises of cells `(i, j)` where `r - h + 1 <= i <= r` **and** `c - (r - i) <= j <= c + (r - i)`.



Some examples of valid and invalid pyramidal (and inverse pyramidal) plots are shown below. Black cells indicate fertile cells.

![](./images/lc_2088_count_fertile_pyramids_in_a_land_img1.png)

Given a **0-indexed** `m x n` binary matrix `grid` representing the farmland, return _the**total number** of pyramidal and inverse pyramidal plots that can be found in_ `grid`.

**Example 1:**

![](./images/lc_2088_count_fertile_pyramids_in_a_land_img2.jpg)
    
    
    **Input:** grid = [[0,1,1,0],[1,1,1,1]]
    **Output:** 2
    **Explanation:** The 2 possible pyramidal plots are shown in blue and red respectively.
    There are no inverse pyramidal plots in this grid. 
    Hence total number of pyramidal and inverse pyramidal plots is 2 + 0 = 2.
    

**Example 2:**

![](./images/lc_2088_count_fertile_pyramids_in_a_land_img3.jpg)
    
    
    **Input:** grid = [[1,1,1],[1,1,1]]
    **Output:** 2
    **Explanation:** The pyramidal plot is shown in blue, and the inverse pyramidal plot is shown in red. 
    Hence the total number of plots is 1 + 1 = 2.
    

**Example 3:**

![](./images/lc_2088_count_fertile_pyramids_in_a_land_img4.jpg)
    
    
    **Input:** grid = [[1,1,1,1,0],[1,1,1,1,1],[1,1,1,1,1],[0,1,0,0,1]]
    **Output:** 13
    **Explanation:** There are 7 pyramidal plots, 3 of which are shown in the 2nd and 3rd figures.
    There are 6 inverse pyramidal plots, 2 of which are shown in the last figure.
    The total number of plots is 7 + 6 = 13.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 1000`
  * `1 <= m * n <= 10^5`
  * `grid[i][j]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2088_CountFertilePyramidsInALand_Approach1.java`](./Solution2088_CountFertilePyramidsInALand_Approach1.java)

```java
import java.util.*;

public class Solution2088_CountFertilePyramidsInALand_Approach1 {

    public int countPyramids(int[][] grid) {
        int m = grid.length,
            n = grid[0].length;
        int[][] f = new int[m][n];
        int ans = 0;

        // Upright pyramids
        for (int i = m - 1; i >= 0; --i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 0) {
                    f[i][j] = -1;
                } else if (i == m - 1 || j == 0 || j == n - 1) {
                    f[i][j] = 0;
                } else {
                    f[i][j] =
                        Math.min(
                            Math.min(f[i + 1][j - 1], f[i + 1][j]),
                            f[i + 1][j + 1]
                        ) + 1;
                    ans += f[i][j];
                }
            }
        }

        // Inverse pyramids
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 0) {
                    f[i][j] = -1;
                } else if (i == 0 || j == 0 || j == n - 1) {
                    f[i][j] = 0;
                } else {
                    f[i][j] =
                        Math.min(
                            Math.min(f[i - 1][j - 1], f[i - 1][j]),
                            f[i - 1][j + 1]
                        ) + 1;
                    ans += f[i][j];
                }
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: ✅ A Pyramid Scheme That Works | DP | Bitmasks | Beats 100% — [`Solution2088_CountFertilePyramidsInALand_Approach2.java`](./Solution2088_CountFertilePyramidsInALand_Approach2.java)

#### 📝 Explanation

**Count Without Looking at Every Pyramid**

Let's count only the pyramids that point down first: the apex is the lowest cell and they get wider upwards.

**One number per cell**
For every cell ask: how tall is the tallest pyramid with its apex here? A barren cell gets 0, a lonely fertile cell gets 1.

If the tallest one has height 3, then height 2 fits too, because it sits inside. Height 1 is a single cell and is not a pyramid. So a cell with height  is the apex of  pyramids, and all we need is the height of every cell.

**How a pyramid is built**
Take a pyramid of height 3 and remove its apex :

What is left is three pyramids of height 2, standing on the three cells right above the apex. So the tallest pyramid at a cell is limited by the weakest of these three cells:

Here  starts as a copy of the row, so a fertile cell already holds 1. And  is exactly , the number of pyramids with the apex in this cell.

**Example**

The cells of the second row give 1 + 1 + 1 pyramids, the cells of the third row give 1 + 2 + 1. Together 7.

**Borders**
A cell in the first or the last column has nothing on one side above it, so it can't be an apex of anything taller than 1. The loop skips these two columns.

**The other direction**
Pyramids that point up are the same picture in a mirror. Flip the grid upside down and count again.

**Complexity**

$$O(mn)$$ Time and $$O(m + n)$$ Space

-----

**Bonus: Bitmasks | Beats 100%**

The same rule, but asked as yes or no, and for all the cells at once.

**The grid as one number**
Every cell is one bit. The rows are written one after another with a 0 between them:

Now a shift by 1 moves the whole picture one column, and a shift by  (the row and its separator) moves it one row.

**One height in a few operations**
Move the apexes one row down, so every cell sees what was above it. Then take this picture three times: shifted left, as it is, shifted right. A cell survives if all three and the land itself have a 1 there.

Six bits survive: six pyramids of height 2. In the next round they are the new :

One bit survives: the pyramid of height 3. After that nothing is left. 6 + 1 = 7, the same as before.

**Why the 0 between the rows**
Without it a shift by one column would push the last cell of a row into the first cell of the next row. With it, everything that leaves a row lands on the separator, where the land has a 0.

**Complexity**

$$O(h \cdot mn / 64)$$ Time and $$O(mn)$$ Space, where $$h$$ is the height of the tallest pyramid: every round is a few operations on a number of $$mn$$ bits.

_Explanation source: [original post](https://leetcode.com/problems/count-fertile-pyramids-in-a-land/solutions/8646263/)_

```java
import java.util.*;

public class Solution2088_CountFertilePyramidsInALand_Approach2 {
    public int countPyramids(int[][] grid) {
        int[][] flipped = grid.clone();
        Collections.reverse(Arrays.asList(flipped));
        return count(grid) + count(flipped);
    }

    private int count(int[][] G) {
        int n = G[0].length, ans = 0;
        int[] prv = new int[n], cur = new int[n];
        for (int[] row : G) {
            cur[0] = row[0];
            cur[n - 1] = row[n - 1];
            for (int c = 1; c < n - 1; c++) {
                int above = Math.min(prv[c], Math.min(prv[c - 1], prv[c + 1]));
                cur[c] = row[c] * (above + 1);
                ans += row[c] * above;
            }
            int[] tmp = prv;
            prv = cur;
            cur = tmp;
        }
        return ans;
    }
}
```

### 💡 Approach 3: 9 ms 💯 | Beats 95% ✅ | Row-by-Row DP in Two Directions 🔥 | Java, C++, Python, JS — [`Solution2088_CountFertilePyramidsInALand_Approach3.java`](./Solution2088_CountFertilePyramidsInALand_Approach3.java)

#### 📝 Explanation

**Intuition**

A pyramid of height `h` with its apex at a cell can exist only if that cell is fertile and the three cells below it (left, centre, right) can each support a pyramid of height `h - 1`. So the weakest of those three decides how tall the current pyramid can be.

If the tallest pyramid at a cell has height `h`, that cell contributes `h - 1` valid plots, one for every height from `2` to `h`. Inverse pyramids follow the same rule with the rows processed in the opposite direction.

**Approach**

I use **dynamic programming with a single rolling row**.

- `dp[j]` stores the tallest pyramid height whose apex is at column `j` of the latest processed row.
- Process rows **bottom to top** to count upright pyramids.
- Process rows **top to bottom** to count inverse pyramids.
- For a barren cell, set `dp[j] = 0`.
- For a fertile boundary column, set `dp[j] = 1`, because it cannot expand on both sides.
- For any other fertile cell, set `dp[j] = min(left, centre, right) + 1`.
- `prev` keeps the previous row's left value before it gets overwritten.
- Add `dp[j] - 1` for every fertile cell, since a single cell is not a valid plot.

**Example Dry Run**

**Input:** `grid = [[0,1,1,0],[1,1,1,1]]`

**Output:** `2`

**Initial State** (reset before each pass)

| Pass | `dp` | Row Order |
|---|---|---|
| Upright | `[0,0,0,0]` | Row 1 → Row 0 |
| Inverse | `[0,0,0,0]` | Row 0 → Row 1 |

**Row Transitions**

| Pass | Row | Grid Values | `dp` After Row | Plots Added | Total |
|---|---|---|---|---|---|
| Upright | 1 | `[1,1,1,1]` | `[1,1,1,1]` | 0 | 0 |
| Upright | 0 | `[0,1,1,0]` | `[0,2,2,0]` | 2 | 2 |
| Inverse | 0 | `[0,1,1,0]` | `[0,1,1,0]` | 0 | 2 |
| Inverse | 1 | `[1,1,1,1]` | `[1,1,1,1]` | 0 | 2 |

**Key Cell Decisions**

| Pass | Cell | Left, Centre, Right | New Height | Plots Added |
|---|---|---|---|---|
| Upright | `(0,1)` | `1, 1, 1` | $\min(1,1,1)+1=2$ | 1 |
| Upright | `(0,2)` | `1, 1, 1` | $\min(1,1,1)+1=2$ | 1 |
| Inverse | `(1,1)` | `0, 1, 1` | $\min(0,1,1)+1=1$ | 0 |
| Inverse | `(1,2)` | `1, 1, 0` | $\min(1,1,0)+1=1$ | 0 |

**Final Answer**

| Upright | Inverse | Total |
|---|---|---|
| 2 | 0 | **2** |

**Complexity**

- Time complexity:

  $$O(mn)$$

- Space complexity:

  $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/count-fertile-pyramids-in-a-land/solutions/8646355/)_

```java
import java.util.*;

public class Solution2088_CountFertilePyramidsInALand_Approach3 {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        return count(grid, m - 1, -1) + count(grid, 0, 1);
    }

    private int count(int[][] grid, int start, int step) {
        int m = grid.length, n = grid[0].length;
        int[] dp = new int[n];
        int total = 0;

        for (int i = start; i >= 0 && i < m; i += step) {
            int prev = 0;
            for (int j = 0; j < n; j++) {
                int cur = dp[j];
                if (grid[i][j] == 0) {
                    dp[j] = 0;
                } else {
                    if (j > 0 && j < n - 1) {
                        dp[j] = Math.min(Math.min(prev, cur), dp[j + 1]) + 1;
                    } else {
                        dp[j] = 1;
                    }
                    total += dp[j] - 1;
                }
                prev = cur;
            }
        }
        return total;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2088_CountFertilePyramidsInALand_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2088_count_fertile_pyramids_in_a_land/java/Solution2088_CountFertilePyramidsInALand_Approach1Test.java)
- [`Solution2088_CountFertilePyramidsInALand_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2088_count_fertile_pyramids_in_a_land/java/Solution2088_CountFertilePyramidsInALand_Approach2Test.java)
- [`Solution2088_CountFertilePyramidsInALand_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2088_count_fertile_pyramids_in_a_land/java/Solution2088_CountFertilePyramidsInALand_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
