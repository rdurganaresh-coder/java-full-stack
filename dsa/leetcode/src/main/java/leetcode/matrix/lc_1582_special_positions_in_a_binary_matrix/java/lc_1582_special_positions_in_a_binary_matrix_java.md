<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1582 — Special Positions in a Binary Matrix

### *Matrices & Grids · Array, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1582** | 🟢 Easy | Array, Matrix | [`Solution1582_SpecialPositionsInABinaryMatrix_Approach1.java`](./Solution1582_SpecialPositionsInABinaryMatrix_Approach1.java) · [`Solution1582_SpecialPositionsInABinaryMatrix_Approach2.java`](./Solution1582_SpecialPositionsInABinaryMatrix_Approach2.java) · [`Solution1582_SpecialPositionsInABinaryMatrix_Approach3.java`](./Solution1582_SpecialPositionsInABinaryMatrix_Approach3.java) | [Open Problem](https://leetcode.com/problems/special-positions-in-a-binary-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `m x n` binary matrix `mat`, return _the number of special positions in_`mat` _._

A position `(i, j)` is called **special** if `mat[i][j] == 1` and all other elements in row `i` and column `j` are `0` (rows and columns are **0-indexed**).

**Example 1:**

![](./images/lc_1582_special_positions_in_a_binary_matrix_img1.jpg)
    
    
    **Input:** mat = [[1,0,0],[0,0,1],[1,0,0]]
    **Output:** 1
    **Explanation:** (1, 2) is a special position because mat[1][2] == 1 and all other elements in row 1 and column 2 are 0.
    

**Example 2:**

![](./images/lc_1582_special_positions_in_a_binary_matrix_img2.jpg)
    
    
    **Input:** mat = [[1,0,0],[0,1,0],[0,0,1]]
    **Output:** 3
    **Explanation:** (0, 0), (1, 1) and (2, 2) are special positions.
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= m, n <= 100`
  * `mat[i][j]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1582_SpecialPositionsInABinaryMatrix_Approach1.java`](./Solution1582_SpecialPositionsInABinaryMatrix_Approach1.java)

```java
import java.util.*;

public class Solution1582_SpecialPositionsInABinaryMatrix_Approach1 {
    public int numSpecial(int[][] mat) {
        int ans = 0;
        int m = mat.length;
        int n = mat[0].length;
        
        for (int row = 0; row < m; row++) {
            for (int col = 0; col < n; col++) {
                if (mat[row][col] == 0) {
                    continue;
                }
                
                boolean good = true;
                for (int r = 0; r < m; r++) {
                    if (r != row && mat[r][col] == 1) {
                        good = false;
                        break;
                    }
                }
                
                for (int c = 0; c < n; c++) {
                    if (c != col && mat[row][c] == 1) {
                        good = false;
                        break;
                    }
                }
                
                if (good) {
                    ans++;
                }
            }
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1582_SpecialPositionsInABinaryMatrix_Approach2.java`](./Solution1582_SpecialPositionsInABinaryMatrix_Approach2.java)

```java
import java.util.*;

public class Solution1582_SpecialPositionsInABinaryMatrix_Approach2 {
    public int numSpecial(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[] rowCount = new int[m];
        int[] colCount = new int[n];
        
        for (int row = 0; row < m; row++) {
            for (int col = 0; col < n; col++) {
                if (mat[row][col] == 1) {
                    rowCount[row]++;
                    colCount[col]++;
                }
            }
        }
        
        int ans = 0;
        for (int row = 0; row < m; row++) {
            for (int col = 0; col < n; col++) {
                if (mat[row][col] == 1) {
                    if (rowCount[row] == 1 && colCount[col] == 1) {
                        ans++;
                    }
                }
            }
        }
        
        return ans;
    }
}
```

### 💡 Approach 3: The Only-One Rule (Row[i]=1 & Col[j]=1) | Beats 100% — [`Solution1582_SpecialPositionsInABinaryMatrix_Approach3.java`](./Solution1582_SpecialPositionsInABinaryMatrix_Approach3.java)

#### 📝 Explanation

**Intuition**

**A position (i, j) is special if**

- mat[i][j] == 1
- It is the only 1 in its row
- It is the only 1 in its column

Instead of checking the entire row and column every time (which would be inefficient), we can precompute how many 1s each row and column contains.

If a cell is 1 and both its row count and column count equal 1, then it must be special.

**Approach**

**Create two arrays**

- row[i] → count of 1s in row i
- col[j] → count of 1s in column j

**First pass**

- Traverse matrix
- Count 1s for every row and column

**Second pass**

- If mat[i][j] == 1
- AND row[i] == 1
- AND col[j] == 1
- Increase answer

**Complexity**

- Time complexity:O(m × n)

- Space complexity:O(m + n)

**Example**

**Step 1: Count 1s**

**Row counts**

- Each row contains exactly one 1.

**Column counts**

- Column 0 → two 1s
- Column 1 → zero 1s
- Column 2 → one 1
**Step 2: Check each 1**

**Final Answer**

_Explanation source: [original post](https://leetcode.com/problems/special-positions-in-a-binary-matrix/solutions/7623548/)_

```java
import java.util.*;

public class Solution1582_SpecialPositionsInABinaryMatrix_Approach3 {
    public int numSpecial(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        int[] row = new int[m];
        int[] col = new int[n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 1) {
                    row[i]++;
                    col[j]++;
                }
            }
        }

        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 1 && row[i] == 1 && col[j] == 1) {
                    ans++;
                }
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1582_SpecialPositionsInABinaryMatrix_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1582_special_positions_in_a_binary_matrix/java/Solution1582_SpecialPositionsInABinaryMatrix_Approach1Test.java)
- [`Solution1582_SpecialPositionsInABinaryMatrix_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1582_special_positions_in_a_binary_matrix/java/Solution1582_SpecialPositionsInABinaryMatrix_Approach2Test.java)
- [`Solution1582_SpecialPositionsInABinaryMatrix_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_1582_special_positions_in_a_binary_matrix/java/Solution1582_SpecialPositionsInABinaryMatrix_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
