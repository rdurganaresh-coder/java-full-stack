[← Back to Matrices & Grids](../../README.md)

# 🧩 #3484 — Design Spreadsheet (Python)

## 📖 Problem Statement

A spreadsheet is a grid with 26 columns (labeled from `'A'` to `'Z'`) and a given number of `rows`. Each cell in the spreadsheet can hold an integer value between 0 and 10^5.

Implement the `Spreadsheet` class:

  * `Spreadsheet(int rows)` Initializes a spreadsheet with 26 columns (labeled `'A'` to `'Z'`) and the specified number of rows. All cells are initially set to 0.
  * `void setCell(String cell, int value)` Sets the value of the specified `cell`. The cell reference is provided in the format `"AX"` (e.g., `"A1"`, `"B10"`), where the letter represents the column (from `'A'` to `'Z'`) and the number represents a **1-indexed** row.
  * `void resetCell(String cell)` Resets the specified cell to 0.
  * `int getValue(String formula)` Evaluates a formula of the form `"=X+Y"`, where `X` and `Y` are **either** cell references or non-negative integers, and returns the computed sum.



**Note:** If `getValue` references a cell that has not been explicitly set using `setCell`, its value is considered 0.

**Example 1:**

**Input:**  
["Spreadsheet", "getValue", "setCell", "getValue", "setCell", "getValue", "resetCell", "getValue"]  
[[3], ["=5+7"], ["A1", 10], ["=A1+6"], ["B2", 15], ["=A1+B2"], ["A1"], ["=A1+B2"]]

**Output:**  
[null, 12, null, 16, null, 25, null, 15] 

**Explanation**

Spreadsheet spreadsheet = new Spreadsheet(3); // Initializes a spreadsheet with 3 rows and 26 columns  
spreadsheet.getValue("=5+7"); // returns 12 (5+7)  
spreadsheet.setCell("A1", 10); // sets A1 to 10  
spreadsheet.getValue("=A1+6"); // returns 16 (10+6)  
spreadsheet.setCell("B2", 15); // sets B2 to 15  
spreadsheet.getValue("=A1+B2"); // returns 25 (10+15)  
spreadsheet.resetCell("A1"); // resets A1 to 0  
spreadsheet.getValue("=A1+B2"); // returns 15 (0+15)

**Constraints:**

  * `1 <= rows <= 10^3`
  * `0 <= value <= 10^5`
  * The formula is always in the format `"=X+Y"`, where `X` and `Y` are either valid cell references or **non-negative** integers with values less than or equal to `10^5`.
  * Each cell reference consists of a capital letter from `'A'` to `'Z'` followed by a row number between `1` and `rows`.
  * At most `10^4` calls will be made in **total** to `setCell`, `resetCell`, and `getValue`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3484_DesignSpreadsheet_Approach1_test.py`](../../../../../../test/python/matrix/lc_3484_design_spreadsheet/Solution3484_DesignSpreadsheet_Approach1_test.py) · [`Solution3484_DesignSpreadsheet_Approach2_test.py`](../../../../../../test/python/matrix/lc_3484_design_spreadsheet/Solution3484_DesignSpreadsheet_Approach2_test.py) · [`Solution3484_DesignSpreadsheet_Approach3_test.py`](../../../../../../test/python/matrix/lc_3484_design_spreadsheet/Solution3484_DesignSpreadsheet_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3484_DesignSpreadsheet_Approach1.py`](./Solution3484_DesignSpreadsheet_Approach1.py)

```python
class Spreadsheet:

    def __init__(self, rows: int):
        self.grid = [[0] * 27 for _ in range(rows + 1)]

    def setCell(self, cell: str, value: int) -> None:
        x, y = self.getPos(cell)
        self.grid[x][y] = value

    def resetCell(self, cell: str) -> None:
        x, y = self.getPos(cell)
        self.grid[x][y] = 0

    def getValue(self, formula: str) -> int:
        i = formula.find("+")
        cell1 = formula[1:i]
        cell2 = formula[i + 1 :]
        return self.getCellVal(cell1) + self.getCellVal(cell2)

    def getPos(self, cell):
        x = int(cell[1:])
        y = ord(cell[0]) - ord("A")
        return (x, y)

    def getCellVal(self, cell):
        if cell[0].isalpha():
            x, y = self.getPos(cell)
            return self.grid[x][y]
        else:
            return int(cell)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3484_DesignSpreadsheet_Approach2.py`](./Solution3484_DesignSpreadsheet_Approach2.py)

```python
class Spreadsheet:

    def __init__(self, rows: int):
        self.cell_values = {}

    def setCell(self, cell: str, value: int) -> None:
        self.cell_values[cell] = value

    def resetCell(self, cell: str) -> None:
        if cell in self.cell_values:
            del self.cell_values[cell]

    def getValue(self, formula: str) -> int:
        i = formula.find("+")
        cell1 = formula[1:i]
        cell2 = formula[i + 1 :]
        val1 = (
            self.cell_values.get(cell1, 0) if cell1[0].isalpha() else int(cell1)
        )
        val2 = (
            self.cell_values.get(cell2, 0) if cell2[0].isalpha() else int(cell2)
        )
        return val1 + val2
```

### 🐍 Python 3: Design Spreadsheet | Hash Table | 2D Array | Visuals | Beats 100% — [`Solution3484_DesignSpreadsheet_Approach3.py`](./Solution3484_DesignSpreadsheet_Approach3.py)

#### 📝 Explanation

**Spreadsheet Simulation**

<div align=center>

</div>

---

**Explanation**

* We want to correctly parse the formula and distinguish between integers and cell references while maintaining efficient storage and retrieval.
* A spreadsheet can be represented as a mapping from cell identifiers to integer values.
* Formulas are limited to addition between two operands. Each operand can be:

  1. Cell reference → value stored in the map.
  2. Integer literal → parsed as integer.
* Resetting a cell removes its entry from the map, which ensures that formulas referencing it treat it as $0$.

---

**Algorithm**

1. Initialize a map $cells$ to store cell values.

2. Set a cell:

   * $cells[cell] = value$
     (Insert or update the cell’s value in the map.)

3. Reset a cell:

   * Remove $cell$ from $cells$.
     (This ensures formulas referencing this cell will treat it as $0$.)

4. Evaluate a formula:

   * Split $formula$ into $left$ and $right$ operands at $'+'$.
   * For each operand:

     * If it starts with a letter:

       * Retrieve its value from $cells$, defaulting to $0$.
         > This is similar to checking if a key exists in a map.
     * Otherwise:

       * Parse it as an integer literal.
   * Return $valLeft + valRight$.

---

**Examples**

<div align=center>

</div>

---

**Time Complexity:** $\approx O(1)$
**Space Complexity:** $\approx O(1)$

_Explanation source: [original post](https://leetcode.com/problems/design-spreadsheet/solutions/7203791/)_

```python
class Spreadsheet:

    def __init__(self, rows: int):
        self.cells = {}

    def setCell(self, cell: str, value: int) -> None:
        self.cells[cell] = value

    def resetCell(self, cell: str) -> None:
        if cell in self.cells:
            del self.cells[cell]

    def getValue(self, formula: str) -> int:
        idx = formula.index('+')
        left = formula[1:idx]
        right = formula[idx+1:]

        if left[0].isalpha():
            val_left = self.cells.get(left, 0)
        else:
            val_left = int(left)

        if right[0].isalpha():
            val_right = self.cells.get(right, 0)
        else:
            val_right = int(right)

        return val_left + val_right
```
