<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2194 — Cells in a Range on an Excel Sheet

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2194** | 🟢 Easy | String | [`Solution2194_CellsInARangeOnAnExcelSheet.java`](./Solution2194_CellsInARangeOnAnExcelSheet.java) | [Open Problem](https://leetcode.com/problems/cells-in-a-range-on-an-excel-sheet/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A cell `(r, c)` of an excel sheet is represented as a string `"<col><row>"` where:

  * `<col>` denotes the column number `c` of the cell. It is represented by **alphabetical letters**. 
    * For example, the `1^st` column is denoted by `'A'`, the `2^nd` by `'B'`, the `3^rd` by `'C'`, and so on.
  * `<row>` is the row number `r` of the cell. The `r^th` row is represented by the **integer** `r`.



You are given a string `s` in the format `"<col1><row1>:<col2><row2>"`, where `<col1>` represents the column `c1`, `<row1>` represents the row `r1`, `<col2>` represents the column `c2`, and `<row2>` represents the row `r2`, such that `r1 <= r2` and `c1 <= c2`.

Return _the**list of cells**_ `(x, y)` _such that_ `r1 <= x <= r2` _and_ `c1 <= y <= c2`. The cells should be represented as **strings** in the format mentioned above and be sorted in **non-decreasing** order first by columns and then by rows.

**Example 1:**

![](./images/lc_2194_cells_in_a_range_on_an_excel_sheet_img1.png)
    
    
    **Input:** s = "K1:L2"
    **Output:** ["K1","K2","L1","L2"]
    **Explanation:**
    The above diagram shows the cells which should be present in the list.
    The red arrows denote the order in which the cells should be presented.
    

**Example 2:**

![](./images/lc_2194_cells_in_a_range_on_an_excel_sheet_img2.png)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2194_CellsInARangeOnAnExcelSheet.java`](./Solution2194_CellsInARangeOnAnExcelSheet.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Python 3 Two liner: credit to **@stefan4trivia**:

**Analysis:**

Time: `O((c2 - c1 + 1) * (r2 - r1 + 1))`, space: `O(1)` - excluding return space.

_Explanation source: [original post](https://leetcode.com/problems/cells-in-a-range-on-an-excel-sheet/solutions/1823819/)_

```java
import java.util.*;

public class Solution2194_CellsInARangeOnAnExcelSheet {
    public List<String> cellsInRange(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2194_CellsInARangeOnAnExcelSheetTest.java`](../../../../../../test/java/leetcode/strings/lc_2194_cells_in_a_range_on_an_excel_sheet/java/Solution2194_CellsInARangeOnAnExcelSheetTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
