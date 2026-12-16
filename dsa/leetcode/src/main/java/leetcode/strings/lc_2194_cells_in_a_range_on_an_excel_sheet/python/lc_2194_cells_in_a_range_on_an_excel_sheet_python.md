[← Back to Strings](../../README.md)

# 🧩 #2194 — Cells in a Range on an Excel Sheet (Python)

## 📖 Problem Statement

A cell `(r, c)` of an excel sheet is represented as a string `"<col><row>"` where:

  * `<col>` denotes the column number `c` of the cell. It is represented by **alphabetical letters**. 
    * For example, the `1^st` column is denoted by `'A'`, the `2^nd` by `'B'`, the `3^rd` by `'C'`, and so on.
  * `<row>` is the row number `r` of the cell. The `r^th` row is represented by the **integer** `r`.



You are given a string `s` in the format `"<col1><row1>:<col2><row2>"`, where `<col1>` represents the column `c1`, `<row1>` represents the row `r1`, `<col2>` represents the column `c2`, and `<row2>` represents the row `r2`, such that `r1 <= r2` and `c1 <= c2`.

Return _the**list of cells**_ `(x, y)` _such that_ `r1 <= x <= r2` _and_ `c1 <= y <= c2`. The cells should be represented as **strings** in the format mentioned above and be sorted in **non-decreasing** order first by columns and then by rows.

**Example 1:**

![](../java/images/lc_2194_cells_in_a_range_on_an_excel_sheet_img1.png)
    
    
    **Input:** s = "K1:L2"
    **Output:** ["K1","K2","L1","L2"]
    **Explanation:**
    The above diagram shows the cells which should be present in the list.
    The red arrows denote the order in which the cells should be presented.
    

**Example 2:**

![](../java/images/lc_2194_cells_in_a_range_on_an_excel_sheet_img2.png)
    
    
    **Input:** s = "A1:F1"
    **Output:** ["A1","B1","C1","D1","E1","F1"]
    **Explanation:**
    The above diagram shows the cells which should be present in the list.
    The red arrow denotes the order in which the cells should be presented.
    

**Constraints:**

  * `s.length == 5`
  * `'A' <= s[0] <= s[3] <= 'Z'`
  * `'1' <= s[1] <= s[4] <= '9'`
  * `s` consists of uppercase English letters, digits and `':'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2194_CellsInARangeOnAnExcelSheet_test.py`](../../../../../../test/python/strings/lc_2194_cells_in_a_range_on_an_excel_sheet/Solution2194_CellsInARangeOnAnExcelSheet_test.py)

### 🐍 Python 1: 2194. Cells in a Range on an Excel Sheet, Time complexity: O(m * n), Space complexity: O(m * n) — [`Solution2194_CellsInARangeOnAnExcelSheet.py`](./Solution2194_CellsInARangeOnAnExcelSheet.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(m * n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(m * n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/cells-in-a-range-on-an-excel-sheet/solutions/6168418/)_

```python
import re

class Solution2194_CellsInARangeOnAnExcelSheet:
    def cellsInRange(self, s):
        ret_val = []

        match = re.match('([A-Z])([0-9]+)\:([A-Z])([0-9]+)', s)
        print(match)
        if (match):
            col_1, row_1, col_2, row_2 = match.groups()
            row_1 = int(row_1)
            row_2 = int(row_2)
            for o in range(ord(col_1), ord(col_2) + 1):
                ret_val.extend([chr(o) + str(r) for r in range(row_1, row_2 + 1)])

        return ret_val
```
