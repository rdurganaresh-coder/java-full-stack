<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1504 — Count Submatrices With All Ones

### *Dynamic Programming · Array, Dynamic Programming, Stack, Matrix, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1504** | 🟡 Medium | Array, Dynamic Programming, Stack, Matrix, Monotonic Stack | [`Solution1504_CountSubmatricesWithAllOnes_Approach1.java`](./Solution1504_CountSubmatricesWithAllOnes_Approach1.java) · [`Solution1504_CountSubmatricesWithAllOnes_Approach2.java`](./Solution1504_CountSubmatricesWithAllOnes_Approach2.java) · [`Solution1504_CountSubmatricesWithAllOnes_Approach3.java`](./Solution1504_CountSubmatricesWithAllOnes_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-submatrices-with-all-ones/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `m x n` binary matrix `mat`, _return the number of**submatrices** that have all ones_.

**Example 1:**

![](./images/lc_1504_count_submatrices_with_all_ones_img1.jpg)
    
    
    **Input:** mat = [[1,0,1],[1,1,0],[1,1,0]]
    **Output:** 13
    **Explanation:** 
    There are 6 rectangles of side 1x1.
    There are 2 rectangles of side 1x2.
    There are 3 rectangles of side 2x1.
    There is 1 rectangle of side 2x2. 
    There is 1 rectangle of side 3x1.
    Total number of rectangles = 6 + 2 + 3 + 1 + 1 = 13.
    

**Example 2:**

![](./images/lc_1504_count_submatrices_with_all_ones_img2.jpg)
    
    
    **Input:** mat = [[0,1,1,0],[0,1,1,1],[1,1,1,0]]
    **Output:** 24
    **Explanation:** 
    There are 8 rectangles of side 1x1.
    There are 5 rectangles of side 1x2.
    There are 2 rectangles of side 1x3. 
    There are 4 rectangles of side 2x1.
    There are 2 rectangles of side 2x2. 
    There are 2 rectangles of side 3x1. 
    There is 1 rectangle of side 3x2. 
    Total number of rectangles = 8 + 5 + 2 + 4 + 2 + 2 + 1 = 24.
    

**Constraints:**

  * `1 <= m, n <= 150`
  * `mat[i][j]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1504_CountSubmatricesWithAllOnes_Approach1.java`](./Solution1504_CountSubmatricesWithAllOnes_Approach1.java)

```java
import java.util.*;

public class Solution1504_CountSubmatricesWithAllOnes_Approach1 {

    public int numSubmat(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int res = 0;
        int[][] row = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (j == 0) {
                    row[i][j] = mat[i][j];
                } else {
                    row[i][j] = mat[i][j] == 0 ? 0 : row[i][j - 1] + 1;
                }
                int cur = row[i][j];
                for (int k = i; k >= 0; k--) {
                    cur = Math.min(cur, row[k][j]);
                    if (cur == 0) {
                        break;
                    }
                    res += cur;
                }
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1504_CountSubmatricesWithAllOnes_Approach2.java`](./Solution1504_CountSubmatricesWithAllOnes_Approach2.java)

```java
import java.util.*;

public class Solution1504_CountSubmatricesWithAllOnes_Approach2 {

    public int numSubmat(int[][] mat) {
        int n = mat[0].length;
        int[] heights = new int[n];
        int res = 0;
        for (int[] row : mat) {
            for (int i = 0; i < n; i++) {
                heights[i] = row[i] == 0 ? 0 : heights[i] + 1;
            }
            Stack<int[]> stack = new Stack<>();
            stack.push(new int[] { -1, 0, -1 });
            for (int i = 0; i < n; i++) {
                int h = heights[i];
                while (stack.peek()[2] >= h) {
                    stack.pop();
                }
                int[] top = stack.peek();
                int j = top[0];
                int prev = top[1];
                int cur = prev + (i - j) * h;
                stack.push(new int[] { i, cur, h });
                res += cur;
            }
        }
        return res;
    }
}
```

### 💡 Approach 3: Count Submatrices With All Ones | 100% Beat | Java | C++ | C | C# | Python3 | Go | JS | TS — [`Solution1504_CountSubmatricesWithAllOnes_Approach3.java`](./Solution1504_CountSubmatricesWithAllOnes_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks us to count all submatrices that consist entirely of ones. A direct way would be to check every possible submatrix, but that would be too slow.
Instead, notice that each row can be treated like the base of a histogram where the height at each column represents how many consecutive ones extend upward. For example, if a column has value 3, it means there are three continuous ones stacked vertically up to this row.
Now the task reduces to:
For each row, count the number of submatrices that end at this row.
This is equivalent to counting the number of rectangles in a histogram formed by the heights.
To do this efficiently, we use a monotonic increasing stack:
- It helps maintain previous smaller heights.
- For each column, we calculate how many submatrices end at this position.
- By accumulating these counts, we avoid repeatedly scanning backward for minimum heights.

This reduces the complexity to O(rows × cols), making it optimal for large matrices.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Build Heights (Histogram Representation):
- Traverse the matrix row by row.
- For each row, update an array h where h[j] represents the number of consecutive 1s ending at column j up to the current row.
- If mat[i][j] == 0, reset h[j] = 0; otherwise, increment it.
2. Count Submatrices per Row:
- For each row (after updating h), count how many submatrices end at this row.
- This reduces to counting rectangles in a histogram defined by h.
3. Monotonic Stack Optimization:
- Use a stack to keep indices of increasing heights.
- For each column i:
A). Pop from the stack until it is strictly increasing.
B). If the stack is not empty, calculate submatrices using the previous smaller element’s index.
C). Otherwise, calculate directly with h[i] * (i + 1).
- Maintain an auxiliary array sum[i] that stores the total number of submatrices ending exactly at column i.
- Accumulate sum[i] into the result.
4. Final Result:
- Repeat the process for all rows and add the counts.
- The sum gives the total number of submatrices with all ones.
**Complexity**

- Time complexity: O (R∗C)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-submatrices-with-all-ones/solutions/7104868/)_

```java
import java.util.*;

public class Solution1504_CountSubmatricesWithAllOnes_Approach3 {
    public int numSubmat(int[][] mat) {
        int r = mat.length, c = mat[0].length;
        int[] h = new int[c];
        int ans = 0;

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                h[j] = (mat[i][j] == 0) ? 0 : h[j] + 1;
            }
            ans += count(h);
        }
        return ans;
    }

    private int count(int[] h) {
        int n = h.length, res = 0;
        int[] sum = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && h[st.peek()] >= h[i]) st.pop();
            if (!st.isEmpty()) {
                int p = st.peek();
                sum[i] = sum[p] + h[i] * (i - p);
            } else {
                sum[i] = h[i] * (i + 1);
            }
            st.push(i);
            res += sum[i];
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1504_CountSubmatricesWithAllOnes_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1504_count_submatrices_with_all_ones/java/Solution1504_CountSubmatricesWithAllOnes_Approach1Test.java)
- [`Solution1504_CountSubmatricesWithAllOnes_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1504_count_submatrices_with_all_ones/java/Solution1504_CountSubmatricesWithAllOnes_Approach2Test.java)
- [`Solution1504_CountSubmatricesWithAllOnes_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1504_count_submatrices_with_all_ones/java/Solution1504_CountSubmatricesWithAllOnes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
