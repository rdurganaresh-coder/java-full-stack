<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #85 — Maximal Rectangle

### *Dynamic Programming · Array, Dynamic Programming, Stack, Matrix, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#85** | 🔴 Hard | Array, Dynamic Programming, Stack, Matrix, Monotonic Stack | [`Solution0085_MaximalRectangle_Approach1.java`](./Solution0085_MaximalRectangle_Approach1.java) · [`Solution0085_MaximalRectangle_Approach2.java`](./Solution0085_MaximalRectangle_Approach2.java) · [`Solution0085_MaximalRectangle_Approach3.java`](./Solution0085_MaximalRectangle_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximal-rectangle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a `rows x cols` binary `matrix` filled with `0`'s and `1`'s, find the largest rectangle containing only `1`'s and return _its area_.

**Example 1:**

![](./images/lc_0085_maximal_rectangle_img1.jpg)
    
    
    **Input:** matrix = [["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]
    **Output:** 6
    **Explanation:** The maximal rectangle is shown in the above picture.
    

**Example 2:**
    
    
    **Input:** matrix = [["0"]]
    **Output:** 0
    

**Example 3:**
    
    
    **Input:** matrix = [["1"]]
    **Output:** 1
    

**Constraints:**

  * `rows == matrix.length`
  * `cols == matrix[i].length`
  * `1 <= rows, cols <= 200`
  * `matrix[i][j]` is `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Row-wise Prefix Width + Vertical Expansion  — [`Solution0085_MaximalRectangle_Approach1.java`](./Solution0085_MaximalRectangle_Approach1.java)

#### 📝 Explanation

**Problem Understanding**

You are given a 2D binary matrix where each cell contains either `0` or `1`.

Your goal is to find the **maximum area of a rectangle** that:
- Consists only of `1`s
- Uses **contiguous rows and contiguous columns**

A rectangle is valid if **every cell inside it is `1`**.

---

**Fundamental Observation**

Any rectangle in a matrix can be uniquely described by:
- Its **rightmost column**
- Its **topmost row**
- Its **bottommost row**
- Its **width**, which must be valid for every row inside the rectangle

So instead of searching all rectangles directly, we change perspective:
- Fix a column
- Find all rectangles that end at that column

This drastically reduces the search space.

---

**High-Level Strategy**

The algorithm works in two main stages:

1. Convert each cell into information about **horizontal continuity**
2. For each column, grow rectangles **vertically** while adjusting width

This avoids brute force enumeration of rectangles.

---

**Stage 1: Row-wise Prefix Width Transformation**

**What are we storing?**

After transformation, each cell at position `(i, j)` stores:

> The number of consecutive `1`s ending at `(i, j)` when moving left

So the matrix no longer means just `0` or `1`.

It means:
- `0` → no rectangle can end here
- positive number → maximum possible width of a rectangle ending here

---

**How the transformation works**

We process each row independently.

For a row:
- Start from column `1`
- If current cell is `1`, add the value of the previous column

This builds cumulative horizontal widths.

---

**Example**

Original row:
1 1 1 0 1 1

After transformation:

1 2 3 0 1 2

Meaning:
- At column 2, you can have a width of 3
- At column 5, you can have a width of 2

Each cell now acts as a **potential right boundary of a rectangle**.

---

**Why This Transformation is Powerful**

Because now:
- Every rectangle has a **right edge**
- That right edge corresponds to some column `j`
- The width of the rectangle is limited by these prefix values

So we only need to think vertically from here.

---

**Stage 2: Column-wise Vertical Expansion**

Now we iterate column by column.

For a fixed column `j`, we examine all rows.

Each row `i` is treated as a **reference row** inside a rectangle.

---

**If the width at (i, j) is zero**

- This means the cell is `0`
- No rectangle can end here
- We skip this cell entirely

---

**If the width at (i, j) is positive**

This means:
- A rectangle of width = `matrix[i][j]` can exist at this row

Now we try to extend this rectangle **vertically**.

---

**Vertical Expansion: Core Logic**

When expanding vertically, two things change:
- Height increases
- Width can only stay the same or decrease

Why width can decrease:
- Every row must support the rectangle
- The rectangle width is limited by the **minimum horizontal width** among all rows included

---

**Downward Expansion (Important Detail)**

Starting from row `i`, move downward:

For each row `k`:
- Ensure `matrix[k][j] > 0`
- Update current width as:
  - currentWidth = minimum of previous width and matrix[k][j]
- Height becomes `k - i + 1`
- Area is `currentWidth * height`

We update the global maximum area at each step.

The moment we hit a zero:
- The rectangle can no longer be extended
- We stop expanding downward

---

**Upward Expansion (Equally Important)**

We repeat the exact same logic upward:

Starting from row `i`, move upward:

- Update width using minimum
- Increase height
- Update area

This ensures we capture rectangles that:
- Start above `i`
- End at `i`
- Or fully surround `i`

---

**Why We Expand Both Up and Down**

Because the optimal rectangle that includes row `i`:
- Might start above
- Might start below
- Might include rows on both sides

If we only expanded one direction, some valid rectangles would be missed.

---

**Why the Minimum Width Rule is Correct**

Consider a rectangle spanning multiple rows.

If even one row has fewer consecutive `1`s:
- The rectangle cannot be wider than that row

So the correct width is always:
- The minimum width across all included rows

This guarantees correctness.

---

**Completeness of the Algorithm**

This algorithm is complete because:

- Every rectangle has a rightmost column
- That column is processed
- Every row inside that column is considered
- Vertical expansion enumerates all valid heights
- Width is correctly constrained

Therefore:
- No valid rectangle is missed
- No invalid rectangle is counted

---

**Time Complexity Analysis**

Let:
- M = number of rows
- N = number of columns

Operations:
- Prefix width computation: M times N
- For each column:
  - For each row:
    - Expand upward and downward in worst case M steps

Total time complexity:
- Proportional to N times M times M
- This is quadratic in rows for each column

---

**Space Complexity Analysis**

- The matrix is modified in place
- No additional data structures are used
- Only constant extra variables

Auxiliary space usage is constant.

---

**Code Implementation**

_Explanation source: [original post](https://leetcode.com/problems/maximal-rectangle/solutions/7484798/)_

```java
import java.util.*;

public class Solution0085_MaximalRectangle_Approach1 {
    public int maximalRectangle(char[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0)
            return 0;

        int M = matrix.length;
        int N = matrix[0].length;

        int[][] mat = new int[M][N];

        // convert char to int
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                mat[i][j] = matrix[i][j] - '0';
            }
        }

        // row-wise prefix widths
        for (int i = 0; i < M; i++) {
            for (int j = 1; j < N; j++) {
                if (mat[i][j] == 1) {
                    mat[i][j] += mat[i][j - 1];
                }
            }
        }

        int Ans = 0;

        // fix each column
        for (int j = 0; j < N; j++) {
            for (int i = 0; i < M; i++) {
                int width = mat[i][j];
                if (width == 0) continue;

                // expand downward
                int currWidth = width;
                for (int k = i; k < M && mat[k][j] > 0; k++) {
                    currWidth = Math.min(currWidth, mat[k][j]);
                    int height = k - i + 1;
                    Ans = Math.max(Ans, currWidth * height);
                }

                // expand upward
                currWidth = width;
                for (int k = i; k >= 0 && mat[k][j] > 0; k--) {
                    currWidth = Math.min(currWidth, mat[k][j]);
                    int height = i - k + 1;
                    Ans = Math.max(Ans, currWidth * height);
                }
            }
        }

        return Ans;
    }
}
```

### 💡 Approach 2: Stack + Histogram Trick 🎯| FAANG Favourite and Easy Code🏆 | Java, JavaScript, Python, C++ 🔥 — [`Solution0085_MaximalRectangle_Approach2.java`](./Solution0085_MaximalRectangle_Approach2.java)

#### 📝 Explanation

**Intuition**

We are given a 2D binary matrix and need to find the largest rectangle containing only 1s.
The idea is to treat each row of the matrix as the base of a histogram and apply the "Largest Rectangle in Histogram" logic row-by-row.

---

**Approach**

- Traverse each row of the matrix.
- For each cell in the row, if it's '1', increase the height; if it's '0', reset to 0.
- After updating the row-wise histogram, use the **Largest Rectangle in Histogram** approach:
  - Compute **Nearest Smaller to Left (NSL)** and **Nearest Smaller to Right (NSR)** using stacks.
  - Calculate width = NSR - NSL - 1, then area = height × width.
- Track and update the maximum area found so far.

👉 [See my histogram explanation to understand it better (Easiest Explanation)](https://leetcode.com/problems/largest-rectangle-in-histogram/solutions/7039068/easiest-explanation-nearest-greator-to-l-6ami/)

---

**Complexity**

- **Time Complexity:** `O(rows * cols)` for scanning each row and applying histogram logic.
- **Space Complexity:** `O(cols)` for storing heights and stacks.

---

**🆙 Upvote**

---

_Explanation source: [original post](https://leetcode.com/problems/maximal-rectangle/solutions/7042757/)_

```java
import java.util.*;

public class Solution0085_MaximalRectangle_Approach2 {
    public int maximalRectangle(char[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0)
            return 0;

        int maxArea = 0;
        int cols = matrix[0].length;
        int[] heights = new int[cols];

        for (char[] row : matrix) {
            for (int i = 0; i < cols; i++) {
                // Update heights: increment if '1', reset if '0'
                heights[i] = (row[i] == '1') ? heights[i] + 1 : 0;
            }
            maxArea = Math.max(maxArea, largestRectangleArea(heights));
        }

        return maxArea;
    }

    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Stack<Integer> stack = new Stack<>();

        // Nearest Smaller to Left
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }
            left[i] = (stack.isEmpty()) ? -1 : stack.peek();
            stack.push(i);
        }

        stack.clear(); // Reuse stack

        // Nearest Smaller to Right
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }
            right[i] = (stack.isEmpty()) ? n : stack.peek();
            stack.push(i);
        }

        // Compute max area
        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            int width = right[i] - left[i] - 1;
            maxArea = Math.max(maxArea, heights[i] * width);
        }

        return maxArea;
    }
}
```

### 💡 Approach 3: [EXPLAINED] ✅ Histogram + Monotonic Stack  ✅ ⚡ Time: O(m × n) Space: O(n) ⚡ BEATS 💯 — [`Solution0085_MaximalRectangle_Approach3.java`](./Solution0085_MaximalRectangle_Approach3.java)

#### 📝 Explanation

Primarily coded in **`Java`**. Time/Space complexity for other codes may vary.

**What this code does?**

> 1. The problem is to find the **largest rectangle containing only `'1'`s** in a binary matrix.
> 2. The solution uses the **Histogram + Monotonic Stack** approach.
> 3. Each matrix row is treated as the **base of a histogram**.
> 4. An array `hist[]` stores the height of **consecutive `'1'`s** for each column.
> 5. For the first row, `hist[j]` is set to `1` if the cell is `'1'`, otherwise `0`.
> 6. For subsequent rows, `hist[j]` is incremented if the cell is `'1'`, else reset to `0`.
> 7. After building `hist[]` for a row, the problem reduces to **Largest Rectangle in Histogram**.
> 8. A **monotonic increasing stack** stores column indices based on histogram heights.
> 9. When a smaller height is encountered, bars are popped to compute rectangle areas.
> 10. Rectangle width is calculated using the **nearest smaller elements** on the left and right.
> 11. A **sentinel height `0`** is added to flush remaining bars from the stack.
> 12. The maximum area for each row is compared against the global answer.
> 13. Each histogram bar is pushed and popped **at most once**.
> 14. **Time Complexity:** `O(m × n)` where `m` is rows and `n` is columns.
> 15. **Space Complexity:** `O(n)` for the histogram array and stack.

_Explanation source: [original post](https://leetcode.com/problems/maximal-rectangle/solutions/7484644/)_

```java
import java.util.*;

public class Solution0085_MaximalRectangle_Approach3 {
    public int maximalRectangle(char[][] matrix) {
        int m = matrix.length, n = matrix[0].length, ans = 0;
        int[]hist = new int[n];

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(matrix[i][j]!='0')hist[j]+=1;
                else hist[j] = 0;
            }
            int area = area(hist);
            ans = Math.max(ans, area);
        }

        return ans;
       
    }

    public static int area(int[] heights) {
        int n = heights.length;
        int maxArea = 0;
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i <= n; i++) {
            int h = (i == n) ? 0 : heights[i];
            while (!stack.isEmpty() && h < heights[stack.peek()]) {
                int height = heights[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }

        return maxArea;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0085_MaximalRectangle_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0085_maximal_rectangle/java/Solution0085_MaximalRectangle_Approach1Test.java)
- [`Solution0085_MaximalRectangle_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0085_maximal_rectangle/java/Solution0085_MaximalRectangle_Approach2Test.java)
- [`Solution0085_MaximalRectangle_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0085_maximal_rectangle/java/Solution0085_MaximalRectangle_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
