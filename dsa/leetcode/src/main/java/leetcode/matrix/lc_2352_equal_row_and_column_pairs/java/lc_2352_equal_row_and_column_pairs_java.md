<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2352 — Equal Row and Column Pairs

### *Matrices & Grids · Array, Hash Table, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2352** | 🟡 Medium | Array, Hash Table, Matrix, Simulation | [`Solution2352_EqualRowAndColumnPairs_Approach1.java`](./Solution2352_EqualRowAndColumnPairs_Approach1.java) · [`Solution2352_EqualRowAndColumnPairs_Approach2.java`](./Solution2352_EqualRowAndColumnPairs_Approach2.java) | [Open Problem](https://leetcode.com/problems/equal-row-and-column-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **0-indexed** `n x n` integer matrix `grid`, _return the number of pairs_`(r_i, c_j)`_such that row_`r_i` _and column_`c_j` _are equal_.

A row and column pair is considered equal if they contain the same elements in the same order (i.e., an equal array).

**Example 1:**

![](./images/lc_2352_equal_row_and_column_pairs_img1.jpg)
    
    
    **Input:** grid = [[3,2,1],[1,7,6],[2,7,7]]
    **Output:** 1
    **Explanation:** There is 1 equal row and column pair:
    - (Row 2, Column 1): [2,7,7]
    

**Example 2:**

![](./images/lc_2352_equal_row_and_column_pairs_img2.jpg)
    
    
    **Input:** grid = [[3,1,2,2],[1,4,4,5],[2,4,2,2],[2,4,2,2]]
    **Output:** 3
    **Explanation:** There are 3 equal row and column pairs:
    - (Row 0, Column 0): [3,1,2,2]
    - (Row 2, Column 2): [2,4,2,2]
    - (Row 3, Column 2): [2,4,2,2]
    

**Constraints:**

  * `n == grid.length == grid[i].length`
  * `1 <= n <= 200`
  * `1 <= grid[i][j] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ "Beginner-Friendly ||🔍Dry run included||😊Equal Row and Column Pairs — [`Solution2352_EqualRowAndColumnPairs_Approach1.java`](./Solution2352_EqualRowAndColumnPairs_Approach1.java)

#### 📝 Explanation

**✨ Intuition**

We want to count how many **rows match columns** in the grid.
👉 Store all rows in a map, then check every column against it.

---

**🛠️ Approach**

1. Store each row as a string in a `HashMap` with frequency.
2. For each column, build its string and check if it exists in the map.
3. If yes ➝ add the frequency to `pairs`.

---

**⏱️ Complexity**

* **Time:** O(n²) ⚡
* **Space:** O(n²) 📦

---

**✅ Dry Run**

Grid:

🔹 Step 1: Store rows

* Row0 → `[1, 2, 3]` → map: { `[1,2,3]` : 1 }
* Row1 → `[2, 1, 3]` → map: { `[1,2,3]` : 1, `[2,1,3]` : 1 }
* Row2 → `[3, 2, 1]` → map: { `[1,2,3]` : 1, `[2,1,3]` : 1, `[3,2,1]` : 1 }

🔹 Step 2: Build columns

* Col0 → `[1,2,3]` ✅ matches Row0 → pairs=1
* Col1 → `[2,1,2]` ❌ no match
* Col2 → `[3,3,1]` ❌ no match

🎉 Final Answer = **1**

---

**✨ Solution Code (Java)**

---

_Explanation source: [original post](https://leetcode.com/problems/equal-row-and-column-pairs/solutions/7116504/)_

```java
import java.util.*;

public class Solution2352_EqualRowAndColumnPairs_Approach1 {
    public int equalPairs(int[][] grid) {
        int n = grid.length;
        int pairs = 0;
        HashMap<String, Integer> map = new HashMap<>();
        
        // 📝 Store rows
        for (int i = 0; i < n; i++) {
            String row = Arrays.toString(grid[i]);
            map.put(row, map.getOrDefault(row, 0) + 1);
        }
        
        // 🔎 Check columns
        for (int j = 0; j < n; j++) {
            int[] col = new int[n];
            for (int i = 0; i < n; i++) {
                col[i] = grid[i][j];
            }
            String colVal = Arrays.toString(col);
            if (map.containsKey(colVal)) {
                pairs += map.get(colVal);
            }
        }
        
        return pairs;
    }
}
```

### 💡 Approach 2: ✅100.00% | Easy Solution | With Explanation🔥 — [`Solution2352_EqualRowAndColumnPairs_Approach2.java`](./Solution2352_EqualRowAndColumnPairs_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks us to find the number of pairs where a row and a column are identical. A naive approach would be to iterate through every row and every column and compare them, leading to an O(n³) solution. A more efficient way is to store the "fingerprint" of each row and then check if the "fingerprint" of each column exists among the rows. A hash map is a perfect data structure for this. We can use a hash map to store the frequency of each unique row. Then, we can iterate through each column, construct its fingerprint, and check if that fingerprint exists in our hash map.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Count Row Frequencies: Iterate through each row of the grid. For each row, treat it as a unique key and store its frequency in a hash map (like a std::map in C++ or HashMap in Java). This allows us to handle duplicate rows efficiently.

2. Iterate Through Columns: Loop through each column of the grid.

3. Construct Column Representation: For each column, build a temporary data structure (like a vector or list) that represents its elements in order.

4. Check for Matches: After constructing the column's representation, check if this representation exists as a key in our row frequency map.

5. Accumulate Count: If a match is found, add the frequency count of that row from the map to our total answer. This is because a single column can be equal to multiple identical rows.

6. Return Result: After iterating through all columns, the accumulated count is the final answer.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Time complexity: O(n²)

Iterating through all rows to build the map takes O(n²) time.

Iterating through all columns also takes O(n²) time.

Map operations (insertion and lookup) take O(n⋅logn) time in a std::map or O(n) time on average for std::unordered_map (where n is the number of elements in a row/column). Overall, the dominant factor is iterating through the grid, making the complexity O(n²).

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
The hash map stores all unique rows. In the worst-case scenario, every row is unique, so the map will store n vectors of size n, leading to O(n²) space.

**Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/equal-row-and-column-pairs/solutions/7175811/)_

```java
import java.util.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

public class Solution2352_EqualRowAndColumnPairs_Approach2 {
    public int equalPairs(int[][] grid) {
        int n = grid.length;
        Map<String, Integer> rowCounts = new HashMap<>();

        // Store frequency of each row by converting it to a string
        for (int i = 0; i < n; i++) {
            String rowString = Arrays.toString(grid[i]);
            rowCounts.put(rowString, rowCounts.getOrDefault(rowString, 0) + 1);
        }

        int equalPairsCount = 0;
        // Check each column
        for (int j = 0; j < n; j++) {
            int[] colArray = new int[n];
            for (int i = 0; i < n; i++) {
                colArray[i] = grid[i][j];
            }
            String colString = Arrays.toString(colArray);
            if (rowCounts.containsKey(colString)) {
                equalPairsCount += rowCounts.get(colString);
            }
        }
        return equalPairsCount;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2352_EqualRowAndColumnPairs_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2352_equal_row_and_column_pairs/java/Solution2352_EqualRowAndColumnPairs_Approach1Test.java)
- [`Solution2352_EqualRowAndColumnPairs_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2352_equal_row_and_column_pairs/java/Solution2352_EqualRowAndColumnPairs_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
