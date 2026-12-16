<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3212 — Count Submatrices With Equal Frequency of X and Y

### *Matrices & Grids · Array, Matrix, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3212** | 🟡 Medium | Array, Matrix, Prefix Sum | [`Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach1.java`](./Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach1.java) · [`Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach2.java`](./Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach2.java) · [`Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach3.java`](./Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-submatrices-with-equal-frequency-of-x-and-y/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a 2D character matrix `grid`, where `grid[i][j]` is either `'X'`, `'Y'`, or `'.'`, return the number of submatrices that contain:

  * `grid[0][0]`
  * an **equal** frequency of `'X'` and `'Y'`.
  * **at least** one `'X'`.



**Example 1:**

**Input:** grid = [["X","Y","."],["Y",".","."]]

**Output:** 3

**Explanation:**

**![](./images/lc_3212_count_submatrices_with_equal_frequency_of_x_and_y_img1.png)**

**Example 2:**

**Input:** grid = [["X","X"],["X","Y"]]

**Output:** 0

**Explanation:**

No submatrix has an equal frequency of `'X'` and `'Y'`.

**Example 3:**

**Input:** grid = [[".","."],[".","."]]

**Output:** 0

**Explanation:**

No submatrix has at least one `'X'`.

**Constraints:**

  * `1 <= grid.length, grid[i].length <= 1000`
  * `grid[i][j]` is either `'X'`, `'Y'`, or `'.'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach1.java`](./Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach1.java)

```java
import java.util.*;

public class Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach1 {

    public int numberOfSubmatrices(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int ans = 0;
        int[][][] sum = new int[n + 1][m + 1][2];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 'X') {
                    sum[i + 1][j + 1][0] =
                        sum[i + 1][j][0] + sum[i][j + 1][0] - sum[i][j][0] + 1;
                    sum[i + 1][j + 1][1] = 1;
                } else if (grid[i][j] == 'Y') {
                    sum[i + 1][j + 1][0] =
                        sum[i + 1][j][0] + sum[i][j + 1][0] - sum[i][j][0] - 1;
                    sum[i + 1][j + 1][1] = sum[i + 1][j][1] | sum[i][j + 1][1];
                } else {
                    sum[i + 1][j + 1][0] =
                        sum[i + 1][j][0] + sum[i][j + 1][0] - sum[i][j][0];
                    sum[i + 1][j + 1][1] = sum[i + 1][j][1] | sum[i][j + 1][1];
                }
                ans += (sum[i + 1][j + 1][0] == 0 && sum[i + 1][j + 1][1] == 1)
                    ? 1
                    : 0;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: solved using 2 - 2d prefix sum and 1 2d prefix sum | reduced space | video solution available — [`Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach2.java`](./Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach2.java)

#### 📝 Explanation

**Intuition**

**Two 2d prefix sum only**

Steps:
1. consider every index(i,j) as the bottom right corner of the submatrix
2. find sum of X and Y in the submatrix from (0,0) to (i,j)
3. used 2d prefix sum, sum[i][j] = sum[i-1][j] + sum[i][j-1] - sum[i-1][j-1] + 1 (if it is the X in case of sumX and y in case of sumY else 0 in both the cases)
4. if sumX[i][j] == sumY[i][j] and sumX[i][j]>0 then increase answer by one

**Even no need of 2d arrays that is for explanation only, you can do it using only 1d arrays**

**1d Arrays**

**please upvote and checkout the channel for more such videos**

_Explanation source: [original post](https://leetcode.com/problems/count-submatrices-with-equal-frequency-of-x-and-y/solutions/7662806/)_

```java
import java.util.*;

public class Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach2 {
    public int numberOfSubmatrices(char[][] grid) {
        int m = grid.length, n = grid[0].length;
        int ans = 0;

        int[][] px = new int[m][n];
        int[][] py = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                px[i][j] = (grid[i][j] == 'X') ? 1 : 0;
                py[i][j] = (grid[i][j] == 'Y') ? 1 : 0;

                if (i > 0) {
                    px[i][j] += px[i - 1][j];
                    py[i][j] += py[i - 1][j];
                }
                if (j > 0) {
                    px[i][j] += px[i][j - 1];
                    py[i][j] += py[i][j - 1];
                }
                if (i > 0 && j > 0) {
                    px[i][j] -= px[i - 1][j - 1];
                    py[i][j] -= py[i - 1][j - 1];
                }

                if (px[i][j] == py[i][j] && px[i][j] > 0) {
                    ans++;
                }
            }
        }

        return ans;
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach3.java`](./Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We are given a 2D grid of characters – each cell is either `'X'`, `'Y'`, or `'.'`. Our task is to count **submatrices** that satisfy three conditions:

1. The submatrix **must include the top‑left cell** `grid[0][0]` (so its top‑left corner is fixed at `(0,0)`, only the bottom‑right corner varies).
2. It must contain **at least one `'X'`**.
3. The number of `'X'` and `'Y'` inside the submatrix must be **equal**.

We need to return the total number of such submatrices.

**Key Insight:** Instead of enumerating all possible rectangles and counting X and Y inside each one from scratch (which would be O(n⁴) or worse), we can use **prefix sums** to compute the counts for any rectangle that starts at `(0,0)` in O(1) time after a single preprocessing pass.

we only care about the **difference** between X and Y counts, we can keep a single 2D array `diff` that stores `(#X - #Y)` for the rectangle from `(0,0)` to each cell `(i,j)`. Then, checking condition 3 becomes `diff[i][j] == 0`. And we also need to know whether that rectangle contains at least one X – we track that separately in a boolean array `has_x`.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

Submatrices starting at (0,0):
- Up to (0,0): X=1, Y=0 → diff=1, has_x=true → no
- Up to (0,1): X=1, Y=1 → diff=0, has_x=true → yes
- Up to (0,2): X=1, Y=1 → diff=0, has_x=true → yes
- Up to (1,0): X=1, Y=1 → diff=0, has_x=true → yes
- Up to (1,1): X=1, Y=2 → diff=-1, has_x=true → no
- Up to (1,2): X=1, Y=2 → diff=-1, has_x=true → no

Count = 3 (matches output).

**💠 **Example 2**

- Up to (0,0): diff=1 → no
- Up to (0,1): diff=2 → no
- Up to (1,0): diff=2 → no
- Up to (1,1): diff=2 → no (X=3, Y=1 → diff=2)
Output = 0.

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: INITIALIZING THE PREFIX ARRAYS</span>**

**What's happening here:**
- We get the dimensions `m` (rows) and `n` (cols) of the grid.
- `diff` is an **(m+1) x (n+1)** integer array. We use the extra row and column (index 0) to avoid boundary checks when calculating prefix sums.
  `diff[i][j]` will store the value for the rectangle from `(0,0)` to `(i-1, j-1)` in the original grid.
- `has_x` is a boolean array of the same size, telling us if that rectangle contains any `'X'`.
- `count` will accumulate the number of valid submatrices.

**Why +1?** This is a classic prefix‑sum trick: we leave row 0 and col 0 filled with zeros (or false), so the formulas for `diff[i][j]` work uniformly even when `i=1` or `j=1`. The actual grid cells correspond to indices `i-1, j-1`.

---

**<span style="color:#1E90FF">STEP 2: LOOPING OVER ALL POSSIBLE BOTTOM‑RIGHT CORNERS</span>**

**What's happening here:**
- We iterate over every cell `(i-1, j-1)` of the original grid.
  The nested loops go from `1` to `m` and `1` to `n` because our prefix arrays are 1‑based.
- For each `(i, j)`, we are going to compute the prefix information for the rectangle that ends at `(i-1, j-1)`.

---

**<span style="color:#1E90FF">STEP 3: DETERMINING THE CONTRIBUTION OF THE CURRENT CELL</span>**

**What's happening here:**
- We look at the current grid cell (`i-1, j-1`).
- If it's `'X'`, we set `val = 1` (adds one to the X‑Y difference).
- If it's `'Y'`, we set `val = -1` (subtracts one, because Y reduces the difference).
- If it's `'.'`, `val = 0` (no effect on the difference).

This `val` is the contribution of this single cell to the overall `diff` of the rectangle that ends here.

---

**<span style="color:#1E90FF">STEP 4: UPDATING THE DIFFERENCE PREFIX SUM</span>**

**What's happening here:**
- This is the standard 2D prefix sum formula.
  `diff[i-1][j]` covers the rectangle above the current row,
  `diff[i][j-1]` covers the rectangle left of the current column,
  they double‑count the top‑left rectangle `diff[i-1][j-1]`, so we subtract it once.
  Then we add the contribution `val` of the current cell.
- The result is the exact `(#X - #Y)` for the rectangle from `(0,0)` to `(i-1, j-1)`.

**Why we need this:** With this array built, we can later check equality of X and Y simply by seeing if `diff[i][j] == 0`.

---

**<span style="color:#1E90FF">STEP 5: UPDATING THE “HAS X” INFORMATION</span>**

**What's happening here:**
- We want to know if the rectangle that ends at `(i-1, j-1)` contains any `'X'`.
  This is true if:
  - The rectangle above (`has_x[i-1][j]`) contains an X, or
  - The rectangle to the left (`has_x[i][j-1]`) contains an X, or
  - The rectangle diagonally above‑left (`has_x[i-1][j-1]`) contains an X (though note that this is actually covered by the first two – but we keep it for clarity), or
  - The current cell itself is an `'X'`.
- Using `||` with booleans ensures that once any part of the rectangle has an X, the whole rectangle is marked as containing one.

**Why separate arrays?** We could derive this from `diff` alone (e.g., by checking if there is any X in the rectangle), but that would require additional data.

---

**<span style="color:#1E90FF">STEP 6: CHECKING THE CONDITIONS AND COUNTING</span>**

**What's happening here:**
- For the rectangle ending at `(i-1, j-1)`, we now know:
  - `has_x[i][j]` tells us if there is at least one X.
  - `diff[i][j]` tells us if the numbers of X and Y are equal (`diff == 0`).
- If both are true, we increment the counter. This rectangle is valid.

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **in-memory db**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/count-submatrices-with-equal-frequency-of-x-and-y/solutions/7663938/)_

```java
import java.util.*;

public class Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach3 {
    public int numberOfSubmatrices(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        int[][] diff = new int[m+1][n+1];          // → diff[i][j] = (#X - #Y) in submatrix (0,0) to (i-1,j-1)
        boolean[][] has_x = new boolean[m+1][n+1]; // → does that submatrix contain at least one X?
        
        int count = 0;
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_3212_count_submatrices_with_equal_frequency_of_x_and_y/java/Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach1Test.java)
- [`Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_3212_count_submatrices_with_equal_frequency_of_x_and_y/java/Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach2Test.java)
- [`Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_3212_count_submatrices_with_equal_frequency_of_x_and_y/java/Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
