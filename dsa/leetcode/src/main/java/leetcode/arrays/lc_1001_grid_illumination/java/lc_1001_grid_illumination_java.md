<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1001 — Grid Illumination

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1001** | 🔴 Hard | Array, Hash Table | [`Solution1001_GridIllumination.java`](./Solution1001_GridIllumination.java) | [Open Problem](https://leetcode.com/problems/grid-illumination/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a 2D `grid` of size `n x n` where each cell of this grid has a lamp that is initially **turned off**.

You are given a 2D array of lamp positions `lamps`, where `lamps[i] = [row_i, col_i]` indicates that the lamp at `grid[row_i][col_i]` is **turned on**. Even if the same lamp is listed more than once, it is turned on.

When a lamp is turned on, it **illuminates its cell** and **all other cells** in the same **row, column, or diagonal**.

You are also given another 2D array `queries`, where `queries[j] = [row_j, col_j]`. For the `j^th` query, determine whether `grid[row_j][col_j]` is illuminated or not. After answering the `j^th` query, **turn off** the lamp at `grid[row_j][col_j]` and its **8 adjacent lamps** if they exist. A lamp is adjacent if its cell shares either a side or corner with `grid[row_j][col_j]`.

Return _an array of integers_`ans` _,__where_`ans[j]`_should be_`1` _if the cell in the_`j^th` _query was illuminated, or_`0` _if the lamp was not._

**Example 1:**

![](./images/lc_1001_grid_illumination_img1.jpg)
    
    
    **Input:** n = 5, lamps = [[0,0],[4,4]], queries = [[1,1],[1,0]]
    **Output:** [1,0]
    **Explanation:** We have the initial grid with all lamps turned off. In the above picture we see the grid after turning on the lamp at grid[0][0] then turning on the lamp at grid[4][4].
    The 0^th query asks if the lamp at grid[1][1] is illuminated or not (the blue square). It is illuminated, so set ans[0] = 1. Then, we turn off all lamps in the red square.
    ![](./images/lc_1001_grid_illumination_img2.jpg)
    The 1^st query asks if the lamp at grid[1][0] is illuminated or not (the blue square). It is not illuminated, so set ans[1] = 0. Then, we turn off all lamps in the red rectangle.
    ![](./images/lc_1001_grid_illumination_img3.jpg)
    

**Example 2:**
    
    
    **Input:** n = 5, lamps = [[0,0],[4,4]], queries = [[1,1],[1,1]]
    **Output:** [1,1]
    

**Example 3:**
    
    
    **Input:** n = 5, lamps = [[0,0],[0,4]], queries = [[0,4],[0,1],[1,4]]
    **Output:** [1,1,0]
    

**Constraints:**

  * `1 <= n <= 10^9`
  * `0 <= lamps.length <= 20000`
  * `0 <= queries.length <= 20000`
  * `lamps[i].length == 2`
  * `0 <= row_i, col_i < n`
  * `queries[j].length == 2`
  * `0 <= row_j, col_j < n`

---

## ☕ Java Solutions

### 💡 Approach 1: Sparse Grid Representation | Directional Counting | O(L + Q) — [`Solution1001_GridIllumination.java`](./Solution1001_GridIllumination.java)

#### 📝 Explanation

**Intuition**

The grid size $n$ can be as large as $10^9$, making it impossible to store the grid in a 2D array. However, the number of lamps and queries is relatively small ($20,000$).

A cell $(r, c)$ is illuminated if there is **at least one** active lamp in:
1.  The same **row** $r$.
2.  The same **column** $c$.
3.  The same **diagonal** where $r - c$ is constant.
4.  The same **anti-diagonal** where $r + c$ is constant.

By using hash maps to track the number of active lamps in each of these four "directions," we can check illumination in $O(1)$ time. Turning off lamps involves checking a small $3 \times 3$ neighborhood, which is also constant time.

**Approach**

1.  **State Tracking:** Use four `unordered_map<int, int>` to store the count of lamps in each row, column, diagonal ($r-c$), and anti-diagonal ($r+c$). Use an `unordered_set<long long>` to store the exact coordinates of active lamps (encoded as `(long long)r * n + c`) to handle duplicate inputs and deletions.
2.  **Initialization:** Iterate through the `lamps` list. For each unique position, increment the counters in the four maps.
3.  **Answering Queries:** For each query $(r, c)$:
    *   **Check:** If any of the maps show a count $> 0$ for that row, column, or diagonal, the result for this query is $1$ (illuminated). Otherwise, it is $0$.
    *   **Turn Off:** Iterate through the $3 \times 3$ area centered at $(r, c)$. For each neighbor $(nr, nc)$, if a lamp exists in our set at that position:
        *   Remove it from the set.
        *   Decrement the corresponding counts in the four maps.
4.  **Data Encoding:** Since $n = 10^9$, we encode coordinates as `(long long)row * n + col` to uniquely identify lamp positions in a single `unordered_set`.

**Complexity**

- **Time complexity:** $$O(L + Q)$$
  Where $L$ is the number of lamps and $Q$ is the number of queries. Initializing the maps takes $O(L)$, and processing each query takes $O(1)$ (checking illumination and a fixed $3 \times 3$ area).
- **Space complexity:** $$O(L)$$
  We store the counts and positions of at most $L$ lamps.

---

**C++ Solution**

---

**Java Solution**

In Java, we use `HashMap` for counting and a `HashSet<Long>` to store unique lamp positions. We encode coordinates as `(long)row * n + col` to uniquely identify them in the set.

---

**JavaScript Solution**

In JavaScript, we use the `Map` object for counters and a `Set` for lamp positions. Since $10^{18}$ exceeds the safe integer limit, we store lamp positions as a string `"row,col"`.

---

**Python Solution**

Python's `collections.Counter` makes the counting logic very concise. We store unique lamps in a `set` as tuples `(r, c)`.

_Explanation source: [original post](https://leetcode.com/problems/grid-illumination/solutions/7712910/)_

```java
import java.util.*;

public class Solution1001_GridIllumination {
    public int[] gridIllumination(int n, int[][] lamps, int[][] queries) {
        Map<Integer, Integer> rowCnt = new HashMap<>();
        Map<Integer, Integer> colCnt = new HashMap<>();
        Map<Integer, Integer> diagCnt = new HashMap<>();
        Map<Integer, Integer> antiDiagCnt = new HashMap<>();
        Set<Long> lampSet = new HashSet<>();

        // Initialize lamps
        for (int[] lamp : lamps) {
            int r = lamp[0], c = lamp[1];
            long code = (long) r * n + c;
            if (lampSet.add(code)) {
                rowCnt.put(r, rowCnt.getOrDefault(r, 0) + 1);
                colCnt.put(c, colCnt.getOrDefault(c, 0) + 1);
                diagCnt.put(r - c, diagCnt.getOrDefault(r - c, 0) + 1);
                antiDiagCnt.put(r + c, antiDiagCnt.getOrDefault(r + c, 0) + 1);
            }
        }

        int[] ans = new int[queries.length];
        for (int k = 0; k < queries.length; k++) {
            int r = queries[k][0], c = queries[k][1];

            // Check if illuminated
            if (rowCnt.getOrDefault(r, 0) > 0 || colCnt.getOrDefault(c, 0) > 0 ||
                diagCnt.getOrDefault(r - c, 0) > 0 || antiDiagCnt.getOrDefault(r + c, 0) > 0) {
                ans[k] = 1;
            } else {
                ans[k] = 0;
            }

            // Turn off 3x3 adjacent lamps
            for (int i = r - 1; i <= r + 1; i++) {
                for (int j = c - 1; j <= c + 1; j++) {
                    if (i < 0 || i >= n || j < 0 || j >= n) continue;
                    long code = (long) i * n + j;
                    if (lampSet.remove(code)) {
                        rowCnt.put(i, rowCnt.get(i) - 1);
                        colCnt.put(j, colCnt.get(j) - 1);
                        diagCnt.put(i - j, diagCnt.get(i - j) - 1);
                        antiDiagCnt.put(i + j, antiDiagCnt.get(i + j) - 1);
                    }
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

- [`Solution1001_GridIlluminationTest.java`](../../../../../../test/java/leetcode/arrays/lc_1001_grid_illumination/java/Solution1001_GridIlluminationTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
