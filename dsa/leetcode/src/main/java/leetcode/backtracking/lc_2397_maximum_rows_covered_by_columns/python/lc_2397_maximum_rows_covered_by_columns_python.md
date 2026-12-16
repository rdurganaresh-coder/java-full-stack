[← Back to Backtracking](../../README.md)

# 🧩 #2397 — Maximum Rows Covered by Columns (Python)

## 📖 Problem Statement

You are given an `m x n` binary matrix `matrix` and an integer `numSelect`.

Your goal is to select exactly `numSelect` **distinct** columns from `matrix` such that you cover as many rows as possible.

A row is considered **covered** if all the `1`'s in that row are also part of a column that you have selected. If a row does not have any `1`s, it is also considered covered.

More formally, let us consider `selected = {c_1, c_2, ...., c_numSelect}` as the set of columns selected by you. A row `i` is **covered** by `selected` if:

  * For each cell where `matrix[i][j] == 1`, the column `j` is in `selected`.
  * Or, no cell in row `i` has a value of `1`.



Return the **maximum** number of rows that can be **covered** by a set of `numSelect` columns.

**Example 1:**

![](../java/images/lc_2397_maximum_rows_covered_by_columns_img1.png)

**Input:** matrix = [[0,0,0],[1,0,1],[0,1,1],[0,0,1]], numSelect = 2

**Output:** 3

**Explanation:**

One possible way to cover 3 rows is shown in the diagram above.  
We choose s = {0, 2}.  
\- Row 0 is covered because it has no occurrences of 1.  
\- Row 1 is covered because the columns with value 1, i.e. 0 and 2 are present in s.  
\- Row 2 is not covered because matrix[2][1] == 1 but 1 is not present in s.  
\- Row 3 is covered because matrix[2][2] == 1 and 2 is present in s.  
Thus, we can cover three rows.  
Note that s = {1, 2} will also cover 3 rows, but it can be shown that no more than three rows can be covered.

**Example 2:**

![](../java/images/lc_2397_maximum_rows_covered_by_columns_img2.png)

**Input:** matrix = [[1],[0]], numSelect = 1

**Output:** 2

**Explanation:**

Selecting the only column will result in both rows being covered since the entire matrix is selected.

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 12`
  * `matrix[i][j]` is either `0` or `1`.
  * `1 <= numSelect <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2397_MaximumRowsCoveredByColumns_test.py`](../../../../../../test/python/backtracking/lc_2397_maximum_rows_covered_by_columns/Solution2397_MaximumRowsCoveredByColumns_test.py)

### 🐍 Python 1: ✅ One Line Solution — [`Solution2397_MaximumRowsCoveredByColumns.py`](./Solution2397_MaximumRowsCoveredByColumns.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training mostly)

**Code #1.1 - One Line**

Time complexity: $$O(comb*m*n)$$. Space complexity: $$O(n)$$

**Code #1.2 - Unwrapped**

(Disclaimer 2: all code above is just a product of fantasy put into one line, it is not considered as 'true' oneliners - please, remind about drawbacks only if you know how to make it better)

_Explanation source: [original post](https://leetcode.com/problems/maximum-rows-covered-by-columns/solutions/4776479/)_

```python
class Solution2397_MaximumRowsCoveredByColumns:
    def maximumRows(self, g: List[List[int]], k: int) -> int:
        return max(sum(all(r[c]==0 for c in q) for r in g) for q in combinations(range(len(g[0])),len(g[0])-k))
```
