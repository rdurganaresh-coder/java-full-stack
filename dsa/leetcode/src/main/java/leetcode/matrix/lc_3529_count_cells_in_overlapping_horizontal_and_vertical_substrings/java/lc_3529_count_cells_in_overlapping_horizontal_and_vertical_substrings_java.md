<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3529 — Count Cells in Overlapping Horizontal and Vertical Substrings

### *Matrices & Grids · Array, String, Rolling Hash, String Matching, Matrix, Hash Function*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3529** | 🟡 Medium | Array, String, Rolling Hash, String Matching, Matrix, Hash Function | [`Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach1.java`](./Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach1.java) · [`Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach2.java`](./Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach2.java) · [`Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach3.java`](./Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-cells-in-overlapping-horizontal-and-vertical-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` matrix `grid` consisting of characters and a string `pattern`.

A **horizontal substring** is a contiguous sequence of characters read from left to right. If the end of a row is reached before the substring is complete, it wraps to the first column of the next row and continues as needed. You do **not** wrap from the bottom row back to the top.

A **vertical substring** is a contiguous sequence of characters read from top to bottom. If the bottom of a column is reached before the substring is complete, it wraps to the first row of the next column and continues as needed. You do **not** wrap from the last column back to the first.

Count the number of cells in the matrix that satisfy the following condition:

  * The cell must be part of **at least** one horizontal substring and **at least** one vertical substring, where **both** substrings are equal to the given `pattern`.



Return the count of these cells.

**Example 1:**

![](./images/lc_3529_count_cells_in_overlapping_horizontal_and_vertical_substrings_img1.png)

**Input:** grid = [["a","a","c","c"],["b","b","b","c"],["a","a","b","a"],["c","a","a","c"],["a","a","b","a"]], pattern = "abaca"

**Output:** 1

**Explanation:**

The pattern `"abaca"` appears once as a horizontal substring (colored blue) and once as a vertical substring (colored red), intersecting at one cell (colored purple).

**Example 2:**

![](./images/lc_3529_count_cells_in_overlapping_horizontal_and_vertical_substrings_img2.png)

**Input:** grid = [["c","a","a","a"],["a","a","b","a"],["b","b","a","a"],["a","a","b","a"]], pattern = "aba"

**Output:** 4

**Explanation:**

The cells colored above are all part of at least one horizontal and one vertical substring matching the pattern `"aba"`.

**Example 3:**

**Input:** grid = [["a"]], pattern = "a"

**Output:** 1

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 1000`
  * `1 <= m * n <= 10^5`
  * `1 <= pattern.length <= m * n`
  * `grid` and `pattern` consist of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Robin Karp : O( N * M ) — [`Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach1.java`](./Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach1.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O( N * M )
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O( N * M )
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-cells-in-overlapping-horizontal-and-vertical-substrings/solutions/6689452/)_

```java
import java.util.*;

public class Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach1 {
    int M = (int)(1e9 + 7);
    int prime = 67;

    private void solve(StringBuilder t, int k, long a, long b, boolean[] m) {
        int n = t.length();
        int[] diff = new int[n + 1];
        long h = 0;
        for (int i = 0; i < k; i++) 
            h = (h * prime + t.charAt(i)) % M;
        
        if (h == a) {
            diff[0]++;
            diff[k]--;
        }
        for (int i = k; i < n; i++) {
            h = (h * prime - (long)t.charAt(i - k) * b % M + M) % M;
            h = (h + t.charAt(i)) % M;
            if (h == a) {
                int start = i - k + 1;
                diff[start]++;
                diff[start + k]--;
            }
        }
        int cur = 0;
        for (int i = 0; i < n; i++) {
            cur += diff[i];
            m[i] = cur > 0;
        }
    }

    private StringBuilder horizontal(char[][] g, int r, int c) {
        StringBuilder sb = new StringBuilder(r * c);
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                sb.append(g[i][j]);
        return sb;
    }

    private StringBuilder vertical(char[][] g, int r, int c) {
        StringBuilder sb = new StringBuilder(r * c);
        for (int j = 0; j < c; j++)
            for (int i = 0; i < r; i++)
                sb.append(g[i][j]);
        return sb;
    }

    long hash(String s, int L) {
        long h = 0;
        for (int i = 0; i < L; i++)
            h = (h * prime + s.charAt(i)) % M;
        return h;
    }

    long pow(long b, int e) {
        long res = 1;
        while (e > 0) {
            if ((e & 1) == 1) res = (res * b) % M;
            b = (b * b) % M;
            e >>= 1;
        }
        return res;
    }

    public int countCells(char[][] g, String p) {
        int n = g.length, m = g[0].length, k = p.length();
        if (k > n * m) return 0;
        StringBuilder sr = horizontal(g, n, m);
        StringBuilder sc = vertical(g, n, m);
        long a = hash(p, k);
        long b = pow(prime, k);
        boolean[] h = new boolean[n * m], v = new boolean[n * m];
        solve(sr, k, a, b, h);
        solve(sc, k, a, b, v);
        int ans = 0;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                if (h[i * m + j] && v[j * n + i])
                    ans++;
        return ans;
    }
}
```

### 💡 Approach 2: KMP-Based Pattern Intersection Detection in 2D Wrapped Grid — [`Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach2.java`](./Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach2.java)

#### 📝 Explanation

**Intuition**

The goal is to identify all cells that are part of **at least one horizontal** and **at least one vertical** occurrence of a given pattern, considering wrapping across rows (for horizontal) and columns (for vertical).
By flattening the grid into two 1D strings — one row-wise and one column-wise — we simplify the problem to standard substring searching. Efficient algorithms like KMP help us quickly find all occurrences. Once we mark the matched positions, we just count the overlapping cells.

**Approach**

1. **Flatten the Grid:**
   - Create a string `horizontalString` by traversing the grid row by row (left to right).
   - Create a string `verticalString` by traversing the grid column by column (top to bottom).

2. **Pattern Matching using KMP:**
   - Use the KMP (Knuth–Morris–Pratt) algorithm to find all starting indices where the pattern occurs in both flattened strings.
   - For each match, mark the affected indices using a difference array to perform range updates efficiently.

3. **Mark All Involved Cells:**
   - Convert the range updates to final boolean arrays (`horizontalMatches` and `verticalMatches`) using prefix sums.
   - These arrays indicate which positions are part of at least one match.

4. **Count Intersecting Cells:**
   - For each cell in the grid, calculate its index in both the horizontal and vertical flattened views.
   - Count the number of positions where both `horizontalMatches` and `verticalMatches` are true — those are the valid cells.

**Complexity**

- **Time complexity:**
  $$O(m \cdot n + L)$$
  - $$(O(m \cdot n))$$ for flattening the grid and initializing arrays.
  - $$(O(m \cdot n + L))$$ total for each KMP search (on horizontal and vertical strings).
  - $$(O(m \cdot n))$$ to compute final result.

- **Space complexity:**
  $$O(m \cdot n)$$
  - Used for the flattened strings and match marker arrays.

_Explanation source: [original post](https://leetcode.com/problems/count-cells-in-overlapping-horizontal-and-vertical-substrings/solutions/6707096/)_

```java
import java.util.*;

public class Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach2 {
    public int countCells(char[][] grid, String pattern) {
        int rows = grid.length;
        int cols = grid[0].length;
        int totalCells = rows * cols;
        int patternLength = pattern.length();

        // Build the full horizontal and vertical wrapped strings
        StringBuilder horizontalString = new StringBuilder();
        StringBuilder verticalString = new StringBuilder();

        // Horizontal wrap: left to right row-wise
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                horizontalString.append(grid[i][j]);

        // Vertical wrap: top to bottom column-wise
        for (int j = 0; j < cols; j++)
            for (int i = 0; i < rows; i++)
                verticalString.append(grid[i][j]);

        // Mark cells involved in horizontal and vertical pattern matches
        boolean[] horizontalMatches = markPatternMatches(horizontalString.toString(), pattern, totalCells, patternLength);
        boolean[] verticalMatches = markPatternMatches(verticalString.toString(), pattern, totalCells, patternLength);

        int result = 0;
        for (int linearIdx = 0; linearIdx < totalCells; linearIdx++) {
            int row = linearIdx / cols;
            int col = linearIdx % cols;

            // Compute vertical index for same cell in vertical flattened form
            int verticalIndex = col * rows + row;

            // Count if this cell is part of both a horizontal and vertical match
            if (horizontalMatches[linearIdx] && verticalMatches[verticalIndex]) {
                result++;
            }
        }

        return result;
    }

    // Returns a boolean array marking which indices are part of at least one match
    private boolean[] markPatternMatches(String text, String pattern, int totalCells, int patternLength) {
        boolean[] matchedCells = new boolean[totalCells];
        int[] diff = new int[totalCells + 2]; // Difference array for range marking

        // Find all pattern start positions using KMP
        List<Integer> patternStartPositions = kmpSearch(text, pattern);

        // Range update: mark each range of pattern match
        for (int start : patternStartPositions) {
            diff[start]++;
            if (start + patternLength < totalCells) {
                diff[start + patternLength]--;
            }
        }

        // Convert diff array to final matchedCells array using prefix sum
        int prefix = 0;
        for (int i = 0; i < totalCells; i++) {
            prefix += diff[i];
            matchedCells[i] = prefix > 0;
        }

        return matchedCells;
    }

    // KMP search algorithm to find all occurrences of pattern in text
    private List<Integer> kmpSearch(String text, String pattern) {
        int textLength = text.length(), patternLength = pattern.length();
        int[] lps = buildLPSArray(pattern);
        List<Integer> matchPositions = new ArrayList<>();

        for (int i = 0, j = 0; i < textLength;) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
            }

            if (j == patternLength) {
                matchPositions.add(i - j);
                j = lps[j - 1]; // Use LPS to find next possible match
            } else if (i < textLength && text.charAt(i) != pattern.charAt(j)) {
                if (j > 0) {
                    j = lps[j - 1]; // Fallback in pattern
                } else {
                    i++; // Move to next character in text
                }
            }
        }

        return matchPositions;
    }

    // Build Longest Prefix Suffix (LPS) array for KMP
    private int[] buildLPSArray(String pattern) {
        int patternLength = pattern.length();
        int[] lps = new int[patternLength];
        int len = 0;

        for (int i = 1; i < patternLength;) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                lps[i++] = ++len;
            } else if (len != 0) {
                len = lps[len - 1]; // Fallback in prefix
            } else {
                lps[i++] = 0;
            }
        }

        return lps;
    }
}
```

### 💡 Approach 3: Z-Algorithm — [`Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach3.java`](./Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach3.java)

#### 📝 Explanation

**Intuition**

1. **Flatten Matrix**:
   - `Horizontal String`: Read row-wise (left-to-right, top-to-bottom)
   - `Vertical String`: Read column-wise (top-to-bottom, left-to-right)

2. **Pattern Matching**:
   - Use the `Z-algorithm` to find all pattern occurrences in both flattened strings

3. **Range Marking**:
   - Mark all positions covered by pattern matches using difference arrays
   - Compute prefix sums to determine coverage counts

4. **Count Valid Cells**:
   - Check which positions are covered by both horizontal and vertical matches
   - Return the total count of such positions

**Complexity**

- Time complexity: $$O(N \times M)$$
  - (Flattening + Z-algorithm + range marking + counting)

- Space complexity: $$O(N \times M)$$
  - (Storage for flattened strings and difference arrays)

_Explanation source: [original post](https://leetcode.com/problems/count-cells-in-overlapping-horizontal-and-vertical-substrings/solutions/6689659/)_

```java
import java.util.*;

public class Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach3{
    // Z-Algorithm
    public int[] getIndices(String S , String P){
        String ZS = P + "#" + S;
        int N = ZS.length();

        int[] Z = new int[N];
        for(int i = 1 , L = 0 , R = 0 ; i < N ; i++){
            if(i < R) Z[i] = Math.min(R - i , Z[i - L]);
            while(i + Z[i] < N && ZS.charAt(Z[i]) == ZS.charAt(i + Z[i])) Z[i]++;
            if(i + Z[i] > R) R = i + (Z[L = i]);
        }

        ArrayList<Integer> indicesList = new ArrayList<>();
        for(int i = 0 ; i < Z.length ; i++){
            if(Z[i] == P.length()){
                indicesList.add(i - P.length() - 1);
            }
        }

        int[] indices = new int[indicesList.size()];
        for(int i = 0 ; i < indices.length ; i++){
            indices[i] = indicesList.get(i);
        }
        return indices;
    }

    public int countCells(char[][] A , String P){
        int N = A.length , M = A[0].length;
        
        // flatten horizontally and vertically by wrapping
        StringBuilder H = new StringBuilder() , V = new StringBuilder();
        for(int i = 0 ; i < N ; i++) for(int j = 0 ; j < M ; j++) H.append(A[i][j]);
        for(int j = 0 ; j < M ; j++) for(int i = 0 ; i < N ; i++) V.append(A[i][j]);
        
        // get Indices where the pattern matches;
        int[] H_indices = getIndices(H.toString() , P);
        int[] V_indices = getIndices(V.toString() , P);

        // use difference arrays to mark the cells optimally
        int[] H_mark = new int[N * M + 2];
        int[] V_mark = new int[N * M + 2];

        // marking horizontal ranges
        for(int index : H_indices){
            H_mark[index] += 1;
            H_mark[index + P.length()] -= 1;
        }
        
        // marking vertical ranges
        for(int index : V_indices){
            V_mark[index] += 1;
            V_mark[index + P.length()] -= 1;
        }
        
        // marking all the cells in horizontal and vertical ranges
        for(int i = 1 ; i < N * M ; i++){
            H_mark[i] += H_mark[i - 1];
            V_mark[i] += V_mark[i - 1];
        }
        
        int goodCells = 0;

        // count cells covered by both
        for(int i = 0 ; i < N ; i++){
            for(int j = 0 ; j < M ; j++){
                int Count_H_mark = H_mark[i * M + j];
                int Count_V_mark = V_mark[j * N + i];
                if(Count_H_mark > 0 && Count_V_mark > 0){
                    goodCells++;
                }
            }
        }
        
        return goodCells;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_3529_count_cells_in_overlapping_horizontal_and_vertical_substrings/java/Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach1Test.java)
- [`Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_3529_count_cells_in_overlapping_horizontal_and_vertical_substrings/java/Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach2Test.java)
- [`Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_3529_count_cells_in_overlapping_horizontal_and_vertical_substrings/java/Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
