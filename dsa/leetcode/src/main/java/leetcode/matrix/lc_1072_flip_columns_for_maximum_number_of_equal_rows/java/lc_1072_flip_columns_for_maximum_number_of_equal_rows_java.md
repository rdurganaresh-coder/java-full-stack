<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1072 — Flip Columns For Maximum Number of Equal Rows

### *Matrices & Grids · Array, Hash Table, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1072** | 🟡 Medium | Array, Hash Table, Matrix | [`Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach1.java`](./Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach1.java) · [`Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach2.java`](./Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach2.java) | [Open Problem](https://leetcode.com/problems/flip-columns-for-maximum-number-of-equal-rows/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` binary matrix `matrix`.

You can choose any number of columns in the matrix and flip every cell in that column (i.e., Change the value of the cell from `0` to `1` or vice versa).

Return _the maximum number of rows that have all values equal after some number of flips_.

**Example 1:**
    
    
    **Input:** matrix = [[0,1],[1,1]]
    **Output:** 1
    **Explanation:** After flipping no values, 1 row has all values equal.
    

**Example 2:**
    
    
    **Input:** matrix = [[0,1],[1,0]]
    **Output:** 2
    **Explanation:** After flipping values in the first column, both rows have equal values.
    

**Example 3:**
    
    
    **Input:** matrix = [[0,0,0],[0,0,1],[1,1,0]]
    **Output:** 2
    **Explanation:** After flipping values in the first two columns, the last two rows have equal values.
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 300`
  * `matrix[i][j]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach1.java`](./Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**1 Hash Map  (Python,Go,Swift,Rust,Ruby,TS,JS - 100%, Java 94%,C# 80% )**

- Complexity: Time O(n*m) & Spce O(m)

**2 Hash Map  (from video)**

- Complexity: Time O(m * n) & Space O(m * n)

**Bonus: Overkill - Bit Manipulation [[0ms]](https://leetcode.com/problems/flip-columns-for-maximum-number-of-equal-rows/submissions/1459625413) [[0ms]](https://leetcode.com/problems/flip-columns-for-maximum-number-of-equal-rows/submissions/1459686355)**

- Complexity: Time O(n*m) & Spce O(m)

**Explanation**

---

**Intuition**

- When we can flip any column, two rows can become equal if they are either:
    - Identical
    - Complete opposites (0s and 1s swapped)

Key to recogize pattern

For example:

Before you write instructions for a program...
**what would you do?**

1. Grouping Similar Patterns

- Group 1: These rows are flipped versions of each other and can become equal by flipping certain columns

2. Pattern Matching

Time to...

3. Converting

Last step...

4. Counting

**Aproach #1 Step by Step**

1. Tracking Pattern Frequency

2. Row Processing Loop

3. Converting/Normalization

- If row starts with 0: keeps the pattern as-is
(for easy pattern matching, to get standard form, visualization above in point 2)
- If row starts with 1: flips all bits using XOR operation
- Converts to tuple for hashability in Counter

4. Counting

- **+1** for each normalized pattern/ Grouping Equal Rows

5. Return Maximum Size Equal (Largest Group)

Done.

If I failed to explain, tell me in the comments
If I succeeded, there is a funny up arrow, in the lower left corner of the screen.

---

_Explanation source: [original post](https://leetcode.com/problems/flip-columns-for-maximum-number-of-equal-rows/solutions/6070318/)_

```java
import java.util.*;

public class Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach1 {

    public int maxEqualRowsAfterFlips(int[][] matrix) {
        int numCols = matrix[0].length;
        int maxIdenticalRows = 0;

        for (int[] currentRow : matrix) {
            // Create array to store flipped version of current row
            int[] flippedRow = new int[numCols];
            int identicalRowCount = 0;

            // Create flipped version of current row (0->1, 1->0)
            for (int col = 0; col < numCols; col++) {
                flippedRow[col] = 1 - currentRow[col];
            }

            // Check every row against current row and its flipped version
            for (int[] compareRow : matrix) {
                // If row matches either original or flipped pattern, increment counter
                if (
                    Arrays.equals(compareRow, currentRow) ||
                    Arrays.equals(compareRow, flippedRow)
                ) {
                    identicalRowCount++;
                }
            }

            maxIdenticalRows = Math.max(maxIdenticalRows, identicalRowCount);
        }

        return maxIdenticalRows;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach2.java`](./Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach2.java)

```java
import java.util.*;

public class Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach2 {

    public int maxEqualRowsAfterFlips(int[][] matrix) {
        // Map to store frequency of each pattern
        Map<String, Integer> patternFrequency = new HashMap<>();

        for (int[] currentRow : matrix) {
            StringBuilder patternBuilder = new StringBuilder("");

            // Convert row to pattern relative to its first element
            for (int col = 0; col < currentRow.length; col++) {
                // 'T' if current element matches first element, 'F' otherwise
                if (currentRow[0] == currentRow[col]) {
                    patternBuilder.append("T");
                } else {
                    patternBuilder.append("F");
                }
            }

            // Convert pattern to string and update its frequency in map
            String rowPattern = patternBuilder.toString();
            patternFrequency.put(
                rowPattern,
                patternFrequency.getOrDefault(rowPattern, 0) + 1
            );
        }

        // Find the pattern with maximum frequency
        int maxFrequency = 0;
        for (int frequency : patternFrequency.values()) {
            maxFrequency = Math.max(frequency, maxFrequency);
        }

        return maxFrequency;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1072_flip_columns_for_maximum_number_of_equal_rows/java/Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach1Test.java)
- [`Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1072_flip_columns_for_maximum_number_of_equal_rows/java/Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
