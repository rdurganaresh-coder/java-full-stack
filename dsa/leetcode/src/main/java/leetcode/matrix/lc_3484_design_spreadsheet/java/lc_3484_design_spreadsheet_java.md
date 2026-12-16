<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3484 — Design Spreadsheet

### *Matrices & Grids · Array, Hash Table, String, Design, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3484** | 🟡 Medium | Array, Hash Table, String, Design, Matrix | [`Solution3484_DesignSpreadsheet_Approach1.java`](./Solution3484_DesignSpreadsheet_Approach1.java) · [`Solution3484_DesignSpreadsheet_Approach2.java`](./Solution3484_DesignSpreadsheet_Approach2.java) · [`Solution3484_DesignSpreadsheet_Approach3.java`](./Solution3484_DesignSpreadsheet_Approach3.java) | [Open Problem](https://leetcode.com/problems/design-spreadsheet/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3484_DesignSpreadsheet_Approach1.java`](./Solution3484_DesignSpreadsheet_Approach1.java)

```java
import java.util.*;

public class Solution3484_DesignSpreadsheet_Approach1 {
    public class Spreadsheet {
    
        private int[][] grid;
    
        public Spreadsheet(int rows) {
            this.grid = new int[rows + 1][26];
        }
    
        public void setCell(String cell, int value) {
            int[] pos = getPos(cell);
            grid[pos[0]][pos[1]] = value;
        }
    
        public void resetCell(String cell) {
            int[] pos = getPos(cell);
            grid[pos[0]][pos[1]] = 0;
        }
    
        public int getValue(String formula) {
            int i = formula.indexOf('+');
            String cell1 = formula.substring(1, i);
            String cell2 = formula.substring(i + 1);
            return getCellVal(cell1) + getCellVal(cell2);
        }
    
        private int[] getPos(String cell) {
            int x = Integer.parseInt(cell.substring(1));
            int y = cell.charAt(0) - 'A';
            return new int[] { x, y };
        }
    
        private int getCellVal(String cell) {
            if (Character.isLetter(cell.charAt(0))) {
                int[] pos = getPos(cell);
                return grid[pos[0]][pos[1]];
            } else {
                return Integer.parseInt(cell);
            }
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3484_DesignSpreadsheet_Approach2.java`](./Solution3484_DesignSpreadsheet_Approach2.java)

```java
import java.util.*;

public class Solution3484_DesignSpreadsheet_Approach2 {
    public class Spreadsheet {
    
        private Map<String, Integer> cellValues = new HashMap<>();
    
        public Spreadsheet(int size) {}
    
        public void setCell(String cell, int value) {
            cellValues.put(cell, value);
        }
    
        public void resetCell(String cell) {
            cellValues.remove(cell);
        }
    
        public int getValue(String formula) {
            int i = formula.indexOf('+');
            String cell1 = formula.substring(1, i);
            String cell2 = formula.substring(i + 1);
            int val1 = Character.isLetter(cell1.charAt(0))
                ? cellValues.getOrDefault(cell1, 0)
                : Integer.parseInt(cell1);
            int val2 = Character.isLetter(cell2.charAt(0))
                ? cellValues.getOrDefault(cell2, 0)
                : Integer.parseInt(cell2);
            return val1 + val2;
        }
    }
}
```

### 💡 Approach 3: ✅Clean Explanation |🚶Example Walkthrough [C++/Python/Java] — [`Solution3484_DesignSpreadsheet_Approach3.java`](./Solution3484_DesignSpreadsheet_Approach3.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- We need to design a Spreadsheet which can
1. **Assign** a value to a specific cell.
2. **Reset** the value of a specified cell to 0.
3. Return the **sum** of values of any two cells or integers `X` and `Y`.
---
**💡 Intuition**

- Whenever we come across such `design` problems, our minds should instantly shift towards using `maps` if possible, well why..?
    - This is so because such problems usually ask for operations such as `remove`, `add`, `edit` which can be performed & tracked in $$O(1)$$ time in a hashmap which is **optimal**.
---
**🚀 Approach →**

**1️⃣ Initialization**

- We initialize a hashmap to map the cells with values. (eg. `A1 = 10`)

---
**2️⃣ Set Cells**

- This is used to **initialize** a **new** `cell` in the map.

---
**3️⃣ Reset Cells**

- This is used to **reset any previous values assigned** to a particular cell.

---
**4️⃣ Get Value**

- As the inputs in the get value function are in the form `=X+Y`, where if **X and Y denote cells** then we need to find the sum of values of the two cells (`X & Y`).
- Else if they denote two numbers like `=3+8`, we need to find the **sum of the two numbers** and simply return that.
- If **one** of them denotes and **number** and **one** of them is an **integer**, we can simply **fetch the value** for the cell and return its sum with the integer.
- Firstly remove the `=` from the string as it makes computation **simpler**.
- Then we continue traversing, until we find a `+`, which indicates that the **first cell** is to the **left** of this index and the **second cell** is to its **right**. For eg:

- Now we simply check whether we need to return the sum of 2 numbers or values in cells.
- If we need to return the sum of two numbers, we **convert them into integers** and return their sum, else we **fetch** the values of the two cells **from the map** and return their sum.

---
**🚶 Example Walkthrough**

- Let's see for the below example how this works :

- Firstly we assign cell `A1 = 10` & `B2 = 20`,

- Now for `getValue("=A1+B2")`, the `left` and `right` parts are cells, therefore we fetch their values and return their sum, `A1 + B2 = 10 + 20 = 30`.
- For `getValue("=3+7")`, as `left` and `right` and integers so we simply return their sum `10`.
- For the next step, `resetCell("A1")`, we now reset the value of the cell `A1`.

- On the last step to get the value, `getValue("=A1+B2")`, we return the sum of the two cells, `A1 + B2 = 0 + 20 = 20`.

---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/design-spreadsheet/solutions/7203813/)_

```java
import java.util.*;

public class Solution3484_DesignSpreadsheet_Approach3 {
    HashMap<String, Integer> mpp = new HashMap<>();
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3484_DesignSpreadsheet_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_3484_design_spreadsheet/java/Solution3484_DesignSpreadsheet_Approach1Test.java)
- [`Solution3484_DesignSpreadsheet_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_3484_design_spreadsheet/java/Solution3484_DesignSpreadsheet_Approach2Test.java)
- [`Solution3484_DesignSpreadsheet_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_3484_design_spreadsheet/java/Solution3484_DesignSpreadsheet_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
