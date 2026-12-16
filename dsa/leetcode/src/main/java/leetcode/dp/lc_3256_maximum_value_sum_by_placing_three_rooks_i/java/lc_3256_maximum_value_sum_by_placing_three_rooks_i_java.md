<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3256 — Maximum Value Sum by Placing Three Rooks I

### *Dynamic Programming · Array, Dynamic Programming, Matrix, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3256** | 🔴 Hard | Array, Dynamic Programming, Matrix, Enumeration | [`Solution3256_MaximumValueSumByPlacingThreeRooksI_Approach1.java`](./Solution3256_MaximumValueSumByPlacingThreeRooksI_Approach1.java) · [`Solution3256_MaximumValueSumByPlacingThreeRooksI_Approach2.java`](./Solution3256_MaximumValueSumByPlacingThreeRooksI_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-value-sum-by-placing-three-rooks-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a `m x n` 2D array `board` representing a chessboard, where `board[i][j]` represents the **value** of the cell `(i, j)`.

Rooks in the **same** row or column **attack** each other. You need to place _three_ rooks on the chessboard such that the rooks **do not** **attack** each other.

Return the **maximum** sum of the cell **values** on which the rooks are placed.

**Example 1:**

**Input:** board = [[-3,1,1,1],[-3,1,-3,1],[-3,2,1,1]]

**Output:** 4

**Explanation:**

![](./images/lc_3256_maximum_value_sum_by_placing_three_rooks_i_img1.png)

We can place the rooks in the cells `(0, 2)`, `(1, 3)`, and `(2, 1)` for a sum of `1 + 1 + 2 = 4`.

**Example 2:**

**Input:** board = [[1,2,3],[4,5,6],[7,8,9]]

**Output:** 15

**Explanation:**

We can place the rooks in the cells `(0, 0)`, `(1, 1)`, and `(2, 2)` for a sum of `1 + 5 + 9 = 15`.

**Example 3:**

**Input:** board = [[1,1,1],[1,1,1],[1,1,1]]

**Output:** 3

**Explanation:**

We can place the rooks in the cells `(0, 2)`, `(1, 1)`, and `(2, 0)` for a sum of `1 + 1 + 1 = 3`.

**Constraints:**

  * `3 <= m == board.length <= 100`
  * `3 <= n == board[i].length <= 100`
  * `-10^9 <= board[i][j] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 [C++/Python/Java] Optimal O(M * N) Prefix/Suffix Top-3 Pruning | 100% Speed 🔥 — [`Solution3256_MaximumValueSumByPlacingThreeRooksI_Approach1.java`](./Solution3256_MaximumValueSumByPlacingThreeRooksI_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

We need to select 3 cells on an $M \times N$ chessboard such that **no two rooks share the same row or column**, maximizing their total sum.
- A brute-force search over all triplets of cells takes $\mathcal{O}((MN)^3)$, which severely times out.
- **Key Insight (Pigeonhole Principle)**: Because we only place 3 rooks, any row has at most 2 columns blocked by the other two rooks. Therefore, out of the **top-3 largest values in any row**, at least one column is guaranteed to be available!
- Thus, we only need to preserve the **top 3 elements** $(value, column)$ for each row.
- By fixing the middle rook's row $i$, the best rook above must come from rows $0 \dots i - 1$ (precomputed prefix top-3) and the best rook below must come from rows $i + 1 \dots M - 1$ (precomputed suffix top-3). This reduces the search to just $3 \times 3 \times 3 = 27$ checks per middle row!

**🛠️ Approach**

1. 🔍 **Extract Top-3 per Row**: For each row $r$, find its 3 largest values along with their column indices in $\mathcal{O}(N)$.
2. 📦 **Prefix & Suffix Top-3 Arrays**:
   - `pref[i]`: The top-3 cells across rows $0 \dots i$ with distinct column indices.
   - `suff[i]`: The top-3 cells across rows $i \dots M - 1$ with distinct column indices.
3. 🎯 **Scan Middle Row**: Iterate over the middle row $i \in [1, M - 2]$. Test all $3 \times 3 \times 3 = 27$ column combinations between `pref[i - 1]`, row $i$, and `suff[i + 1]`. If all 3 column indices are distinct, update `ans = max(ans, v1 + v2 + v3)`.

**📊 Complexity Analysis**

- ⏱️ **Time Complexity**: $\mathcal{O}(M \cdot N)$ — Finding row top-3 takes $\mathcal{O}(M \cdot N)$. Prefix/suffix maintenance takes $\mathcal{O}(M)$. Checking middle rows takes $27 M$ operations ($\approx 1\text{ms}$).
- 💾 **Space Complexity**: $\mathcal{O}(M)$ — Auxiliary storage for prefix and suffix top-3 structures.

**⚖️ Comparison of Approaches**

| Approach | Time Complexity | Space Complexity | Status |
| :--- | :--- | :--- | :--- |
| Brute Force Triplets | $\mathcal{O}((MN)^3)$ | $\mathcal{O}(1)$ | ❌ TLE |
| Row Triplets $\binom{M}{3} \times 27$ | $\mathcal{O}(M^3 + MN)$ | $\mathcal{O}(M)$ | ⚠️ Passes 3256 only |
| **Prefix/Suffix Top-3 Pruning** | $\mathcal{O}(M \cdot N)$ | $\mathcal{O}(M)$ | **✅ Accepted (1ms, 100%) - Solves 3256 & 3257** |

**💻 Code**

**C++ (with fast I/O speed hack)**

**Python 3**

**Java**

**🛡️ Edge Cases & Pitfalls**

- ⚠️ **Negative Values**: Cell values can be negative (up to $-10^9$). Initializing `ans` with `0` will fail; use `Long.MIN_VALUE` / `LLONG_MIN` / `-inf`.
- ⚠️ **64-bit Overflow**: Sum of 3 cells can reach $3 \cdot 10^9$, requiring `long` in Java and `long long` in C++.

**🌟 Upvote CTA**

_Explanation source: [original post](https://leetcode.com/problems/maximum-value-sum-by-placing-three-rooks-i/solutions/8516919/)_

```java
import java.util.*;

public class Solution3256_MaximumValueSumByPlacingThreeRooksI_Approach1 {
    public long maximumValueSum(int[][] board) {
        int m = board.length, n = board[0].length;
        long[][][] rowTop = new long[m][3][2];
        for (int r = 0; r < m; r++) {
            long max1 = Long.MIN_VALUE, max2 = Long.MIN_VALUE, max3 = Long.MIN_VALUE;
            int c1 = -1, c2 = -1, c3 = -1;
            for (int c = 0; c < n; c++) {
                long v = board[r][c];
                if (v > max1) {
                    max3 = max2; c3 = c2;
                    max2 = max1; c2 = c1;
                    max1 = v; c1 = c;
                } else if (v > max2) {
                    max3 = max2; c3 = c2;
                    max2 = v; c2 = c;
                } else if (v > max3) {
                    max3 = v; c3 = c;
                }
            }
            rowTop[r][0] = new long[]{max1, c1};
            rowTop[r][1] = new long[]{max2, c2};
            rowTop[r][2] = new long[]{max3, c3};
        }

        long[][][] pref = new long[m][3][2];
        pref[0] = rowTop[0];
        for (int i = 1; i < m; i++) pref[i] = mergeTop3(pref[i - 1], rowTop[i]);

        long[][][] suff = new long[m][3][2];
        suff[m - 1] = rowTop[m - 1];
        for (int i = m - 2; i >= 0; i--) suff[i] = mergeTop3(suff[i + 1], rowTop[i]);

        long ans = Long.MIN_VALUE;
        for (int i = 1; i < m - 1; i++) {
            for (int p = 0; p < 3; p++) {
                long v1 = pref[i - 1][p][0], c1 = pref[i - 1][p][1];
                for (int q = 0; q < 3; q++) {
                    long v2 = rowTop[i][q][0], c2 = rowTop[i][q][1];
                    if (c2 == c1) continue;
                    for (int r = 0; r < 3; r++) {
                        long v3 = suff[i + 1][r][0], c3 = suff[i + 1][r][1];
                        if (c3 != c1 && c3 != c2) ans = Math.max(ans, v1 + v2 + v3);
                    }
                }
            }
        }
        return ans;
    }

    private long[][] mergeTop3(long[][] a, long[][] b) {
        long[][] comb = new long[6][2];
        System.arraycopy(a, 0, comb, 0, 3);
        System.arraycopy(b, 0, comb, 3, 3);
        Arrays.sort(comb, (x, y) -> Long.compare(y[0], x[0]));
        long[][] res = new long[3][2];
        int count = 0;
        for (long[] item : comb) {
            boolean exists = false;
            for (int k = 0; k < count; k++) {
                if (res[k][1] == item[1]) { exists = true; break; }
            }
            if (!exists) {
                res[count++] = item;
                if (count == 3) break;
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Brute forcing our way through - but smartly | 8 ms, 100% — [`Solution3256_MaximumValueSumByPlacingThreeRooksI_Approach2.java`](./Solution3256_MaximumValueSumByPlacingThreeRooksI_Approach2.java)

```java
import java.util.*;

public class Solution3256_MaximumValueSumByPlacingThreeRooksI_Approach2 {
    private static final long MIN = (long) -3e9 - 1;
    private static final int MIN_CELL = (int) -1e9 - 1;
    private static final int K = 3; //no. of rooks
    private static final int LIMIT = 2 * K * K - 3 * K + 2; //for K = 3, LIMIT = 11
                                        //in general, limit = 2k^2 - 3k + 2 = (k - 1) (2k - 1) + 1 => (k - 1) first rooks block (2k - 1) cells each in the 
                                        //worst case scenario (when there's no overlaps). we need just one more, hence + 1. that's the minimum number of cells we
                                        //must consider to handle all the cases, including the one where there's no overlap between rooks.

    private long seed = 7;

    public long maximumValueSum(int[][] board) {
        return bruteForce(board);
    }

    public long bruteForce(int[][] board) { //that could be also implemented with e.g. backtracking

        int m = board.length;
        int n = board[0].length;

        Cell[] candidates = topValues(board);
        int size = candidates.length;

        long res = MIN;

        for (int i = 0; i < size; i++) {
            final Cell rook1 = candidates[i];
            final int row1 = rook1.row;
            final int col1 = rook1.col;
            final int val1 = rook1.val;

            for (int j = i + 1; j < size; j++) {
                final Cell rook2 = candidates[j];
                final int row2 = rook2.row;
                final int col2 = rook2.col;

                if (row1 == row2 || col1 == col2) {
                    continue;
                }

                final int sum = val1 + rook2.val;

                for (int k = j + 1; k < size; k++) {
                    final Cell rook3 = candidates[k];
                    final int row3 = rook3.row;
                    final int col3 = rook3.col;

                    if (row1 == row3 || col1 == col3 || row2 == row3
                            || col2 == col3) {
                        continue;
                    }

                    long candidate = (long) sum + rook3.val;
                    if (candidate > res) {
                        res = candidate;
                    }
                }
            }
        }

        return res;
    }

    private Cell[] topValues(int[][] board) {
        int m = board.length;
        int n = board[0].length;

        Cell[] cells = new Cell[m * n];
        int idx = 0;

        boolean[][] topRow = topRowValues(board);
        boolean[][] topCol = topColumnValues(board);

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (!topRow[r][c] || !topCol[r][c]) {
                    continue;
                }

                cells[idx++] = new Cell(r, c, board[r][c]);
            }
        }

        cells = Arrays.copyOf(cells, idx); //limit to actual cells only

        sort(cells);

        return Arrays.copyOf(cells, Math.min(LIMIT, idx)); //limit to our previously calculated limit (or not, if there's less cells)
    }

    private boolean[][] topRowValues(int[][] board) {
        int m = board.length;
        int n = board[0].length;

        boolean[][] topValues = new boolean[m][n];

        for (int row = 0; row < m; row++) {
            int[] indices = sort(board[row]);

            for (int i = 0; i < K; i++) { //taking 'no. of rooks' top values
                topValues[row][indices[i]] = true;
            }
        }

        return topValues;
    }

    private boolean[][] topColumnValues(int[][] board) {
        int m = board.length;
        int n = board[0].length;

        boolean[][] topValues = new boolean[m][n];
        int[] colValues = new int[m];

        for (int col = 0; col < n; col++) {
            for (int row = 0; row < m; row++) {
                colValues[row] = board[row][col];
            }

            int[] indices = sort(colValues);

            for (int i = 0; i < K; i++) { 
                topValues[indices[i]][col] = true;
            }
        }

        return topValues;
    }

    private void sort(Cell[] source) { //in-place quickselect
        int left = 0;
        int right = source.length - 1;

        int target = Math.min(source.length, LIMIT) - 1;

        while (true) {
            int pivotIdx = partition(source, left, right);

            if (pivotIdx == target) {
                return;
            }

            if (pivotIdx > target) {
                right = pivotIdx - 1;
            } else {
                left = pivotIdx + 1;
            }
        }
    }

    private int[] sort(int[] source) { //non-destructive, returns a sorted array of indices
        int n = source.length;

        int[] indices = new int[n];
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        int left = 0;
        int right = source.length - 1;

        int target = K - 1;

        while (true) {
            int pivotIdx = partition(source, indices, left, right);

            if (pivotIdx == target) {
                return indices;
            }

            if (pivotIdx > target) {
                right = pivotIdx - 1;
            } else {
                left = pivotIdx + 1;
            }
        }
    }

    private int partition(Cell[] source, int left, int right) {
        int pivotIdx = left + randomNext(right - left + 1);
        int pivot = source[pivotIdx].val;

        swap(source, pivotIdx, right);

        int i = left;

        for (int j = left; j < right; j++) {
            if (source[j].val > pivot) {
                swap(source, i++, j);
            }
        }

        swap(source, i, right);

        return i;
    }

    private int partition(int[] source, int[] indices, int left, int right) {
        int pivotIdx = left + randomNext(right - left + 1);
        int pivot = source[indices[pivotIdx]];

        swap(indices, pivotIdx, right);

        int i = left;

        for (int j = left; j < right; j++) {
            if (source[indices[j]] > pivot) {
                swap(indices, i, j);
                i++;
            }
        }

        swap(indices, i, right);

        return i;
    }

    private void swap(Cell[] source, int i, int j) {
        Cell tmp = source[i];
        source[i] = source[j];
        source[j] = tmp;
    }

    private void swap(int[] source, int i, int j) {
        int tmp = source[i];
        source[i] = source[j];
        source[j] = tmp;
    }

    private int randomNext(int bound) { //slightly faster than synchronized Random::nextInt
        seed ^= (seed << 13);
        seed ^= (seed >>> 17);
        seed ^= (seed << 5);
        return (int) (seed & 0x7fffffff) % bound; //0x7fffffff = Integer.MAX_VALUE in hex, to get rid of possible negatives
    }

    record Cell(int row, int col, int val){};
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3256_MaximumValueSumByPlacingThreeRooksI_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3256_maximum_value_sum_by_placing_three_rooks_i/java/Solution3256_MaximumValueSumByPlacingThreeRooksI_Approach1Test.java)
- [`Solution3256_MaximumValueSumByPlacingThreeRooksI_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3256_maximum_value_sum_by_placing_three_rooks_i/java/Solution3256_MaximumValueSumByPlacingThreeRooksI_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
