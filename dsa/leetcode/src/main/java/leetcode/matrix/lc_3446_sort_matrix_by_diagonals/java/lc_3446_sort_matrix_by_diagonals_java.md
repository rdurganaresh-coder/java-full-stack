<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3446 — Sort Matrix by Diagonals

### *Matrices & Grids · Array, Sorting, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3446** | 🟡 Medium | Array, Sorting, Matrix | [`Solution3446_SortMatrixByDiagonals_Approach1.java`](./Solution3446_SortMatrixByDiagonals_Approach1.java) · [`Solution3446_SortMatrixByDiagonals_Approach2.java`](./Solution3446_SortMatrixByDiagonals_Approach2.java) · [`Solution3446_SortMatrixByDiagonals_Approach3.java`](./Solution3446_SortMatrixByDiagonals_Approach3.java) | [Open Problem](https://leetcode.com/problems/sort-matrix-by-diagonals/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `n x n` square matrix of integers `grid`. Return the matrix such that:

  * The diagonals in the **bottom-left triangle** (including the middle diagonal) are sorted in **non-increasing order**.
  * The diagonals in the **top-right triangle** are sorted in **non-decreasing order**.



**Example 1:**

**Input:** grid = [[1,7,3],[9,8,2],[4,5,6]]

**Output:** [[8,2,3],[9,6,7],[4,5,1]]

**Explanation:**

![](./images/lc_3446_sort_matrix_by_diagonals_img1.png)

The diagonals with a black arrow (bottom-left triangle) should be sorted in non-increasing order:

  * `[1, 8, 6]` becomes `[8, 6, 1]`.
  * `[9, 5]` and `[4]` remain unchanged.



The diagonals with a blue arrow (top-right triangle) should be sorted in non-decreasing order:

  * `[7, 2]` becomes `[2, 7]`.
  * `[3]` remains unchanged.



**Example 2:**

**Input:** grid = [[0,1],[1,2]]

**Output:** [[2,1],[1,0]]

**Explanation:**

![](./images/lc_3446_sort_matrix_by_diagonals_img2.png)

The diagonals with a black arrow must be non-increasing, so `[0, 2]` is changed to `[2, 0]`. The other diagonals are already in the correct order.

**Example 3:**

**Input:** grid = [[1]]

**Output:** [[1]]

**Explanation:**

Diagonals with exactly one element are already in order, so no changes are needed.

**Constraints:**

  * `grid.length == grid[i].length == n`
  * `1 <= n <= 10`
  * `-10^5 <= grid[i][j] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3446_SortMatrixByDiagonals_Approach1.java`](./Solution3446_SortMatrixByDiagonals_Approach1.java)

```java
import java.util.*;

public class Solution3446_SortMatrixByDiagonals_Approach1 {

    public int[][] sortMatrix(int[][] grid) {
        int n = grid.length;

        for (int i = 0; i < n; i++) {
            List<Integer> tmp = new ArrayList<>();
            for (int j = 0; i + j < n; j++) {
                tmp.add(grid[i + j][j]);
            }
            tmp.sort(Collections.reverseOrder());
            for (int j = 0; i + j < n; j++) {
                grid[i + j][j] = tmp.get(j);
            }
        }

        for (int j = 1; j < n; j++) {
            List<Integer> tmp = new ArrayList<>();
            for (int i = 0; j + i < n; i++) {
                tmp.add(grid[i][j + i]);
            }
            Collections.sort(tmp);
            for (int i = 0; j + i < n; i++) {
                grid[i][j + i] = tmp.get(i);
            }
        }

        return grid;
    }
}
```

### 💡 Approach 2: Sort Matrix | Most Efficient | Java | C++ | C | C# |Python3 | Go | JS | TS — [`Solution3446_SortMatrixByDiagonals_Approach2.java`](./Solution3446_SortMatrixByDiagonals_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The matrix needs to be sorted along its diagonals, but with different rules depending on whether the diagonal belongs to the bottom-left triangle (including the main diagonal) or the top-right triangle.
  - Bottom-left diagonals → sort in non-increasing order.
  - Top-right diagonals → sort in non-decreasing order.
- This suggests grouping numbers by diagonals (where each diagonal can be uniquely identified by i - j) and then sorting them appropriately.
**Approach**

<!-- Describe your approach to solving the problem. -->
- Each diagonal can be mapped using the key i - j:
  - If i - j >= 0 → bottom-left → sort in descending order.
  - If i - j < 0 → top-right → sort in ascending order.
- To efficiently sort while building the matrix back:
  - Use a min-heap (PriorityQueue) for ascending order (top-right).
  - Use a max-heap (PriorityQueue with reverse order) for descending order (bottom-left).
 - Traverse the matrix once to collect elements into their corresponding priority queues.
 - Traverse the matrix again, and for each cell (i, j) fetch the next element from its diagonal’s heap.
 - Return the modified matrix.
**Complexity**

- Time complexity: O (M∗Nlog(M∗N))
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (M*N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sort-matrix-by-diagonals/solutions/7129398/)_

```java
import java.util.*;

public class Solution3446_SortMatrixByDiagonals_Approach2 {
    public int[][] sortMatrix(int[][] matrix) {
        Map<Integer, PriorityQueue<Integer>> diagonalMap = new HashMap<>();
        int rows = matrix.length, cols = matrix[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int key = i - j;
                diagonalMap.putIfAbsent(key, key < 0 ? new PriorityQueue<>() 
                                                     : new PriorityQueue<>(Collections.reverseOrder()));
                diagonalMap.get(key).offer(matrix[i][j]);
            }
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int key = i - j;
                matrix[i][j] = diagonalMap.get(key).poll();
            }
        }

        return matrix;
    }
}
```

### 💡 Approach 3: Easy & Detailed Approch ✅ | HashMap 🔥 | C++ | Java | Python | JS 🎯  — [`Solution3446_SortMatrixByDiagonals_Approach3.java`](./Solution3446_SortMatrixByDiagonals_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem requires sorting matrix diagonals based on their index difference (row - column). By grouping elements into diagonals and sorting them accordingly, we can efficiently reconstruct the matrix.

**Approach**

1. **Group Elements by Diagonal**:
   - Use a `map<int, vector<int>>` to store elements belonging to the same diagonal, where the key is `row - column`.

2. **Sort Each Diagonal**:
   - Diagonals with negative indices (above the main diagonal) are sorted in **ascending order**.
   - Diagonals with positive indices (below the main diagonal) are sorted in **descending order**.

3. **Reconstruct the Matrix**:
   - Traverse the matrix again and replace elements with the sorted values from the diagonal map.

**Complexity**

- **Time complexity**:
  - Grouping elements: $$O(m \times n)$$
  - Sorting each diagonal: $$O(k \log k)$$ for each diagonal (where $$k$$ is the number of elements in that diagonal)
  - Reconstructing the matrix: $$O(m \times n)$$
  - **Overall: $$O(m \times n \log \min(m, n))$$** in the worst case.

- **Space complexity**:
  - Storing diagonals in a map requires extra space, leading to **$$O(m \times n)$$** in the worst case.

_Explanation source: [original post](https://leetcode.com/problems/sort-matrix-by-diagonals/solutions/6395994/)_

```java
import java.util.*;

public class Solution3446_SortMatrixByDiagonals_Approach3 {
    public int[][] sortMatrix(int[][] matrix) {
        // Map to store diagonals, where key is the difference of row and column index
        Map<Integer, List<Integer>> diagonalMap = new HashMap<>();
        int rows = matrix.length, cols = matrix[0].length;

        // Traverse the matrix and group elements by their diagonal (row - col)
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int key = i - j;
                diagonalMap.putIfAbsent(key, new ArrayList<>());
                diagonalMap.get(key).add(matrix[i][j]);
            }
        }

        // Sort each diagonal: negative keys (upper diagonals) in ascending order,
        // positive keys (lower diagonals) in descending order
        for (Map.Entry<Integer, List<Integer>> entry : diagonalMap.entrySet()) {
            List<Integer> values = entry.getValue();
            if (entry.getKey() < 0) {
                Collections.sort(values);
            } else {
                values.sort(Collections.reverseOrder());
            }
        }

        // Populate the sorted values back into the matrix
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int key = i - j;
                matrix[i][j] = diagonalMap.get(key).remove(0);
            }
        }

        return matrix;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3446_SortMatrixByDiagonals_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_3446_sort_matrix_by_diagonals/java/Solution3446_SortMatrixByDiagonals_Approach1Test.java)
- [`Solution3446_SortMatrixByDiagonals_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_3446_sort_matrix_by_diagonals/java/Solution3446_SortMatrixByDiagonals_Approach2Test.java)
- [`Solution3446_SortMatrixByDiagonals_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_3446_sort_matrix_by_diagonals/java/Solution3446_SortMatrixByDiagonals_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
