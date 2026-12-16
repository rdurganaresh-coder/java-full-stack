<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #54 — Spiral Matrix

### *Matrices & Grids · Array, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#54** | 🟡 Medium | Array, Matrix, Simulation | [`Solution0054_SpiralMatrix_Approach1.java`](./Solution0054_SpiralMatrix_Approach1.java) · [`Solution0054_SpiralMatrix_Approach2.java`](./Solution0054_SpiralMatrix_Approach2.java) · [`Solution0054_SpiralMatrix_Approach3.java`](./Solution0054_SpiralMatrix_Approach3.java) | [Open Problem](https://leetcode.com/problems/spiral-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `m x n` `matrix`, return _all elements of the_ `matrix` _in spiral order_.

**Example 1:**

![](./images/lc_0054_spiral_matrix_img1.jpg)
    
    
    **Input:** matrix = [[1,2,3],[4,5,6],[7,8,9]]
    **Output:** [1,2,3,6,9,8,7,4,5]
    

**Example 2:**

![](./images/lc_0054_spiral_matrix_img2.jpg)
    
    
    **Input:** matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]
    **Output:** [1,2,3,4,8,12,11,10,9,5,6,7]
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 10`
  * `-100 <= matrix[i][j] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Video explanation — [`Solution0054_SpiralMatrix_Approach1.java`](./Solution0054_SpiralMatrix_Approach1.java)

#### 📝 Explanation

**Solution Video**

**[54. Spiral Matrix is available from here](https://youtu.be/RSjo4A8WfQ8)**

**Instead of reading this post, you’ll find it much easier to understand the topic by watching my video!**

Thank you for your support!

---

I have related question and use the same logic.

**[59. Spiral Matrix Ⅱ is available from here](https://youtu.be/pLjhGbKMxL4)**

---

**Complexity**

- Time complexity: $$O(n * m)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n * m)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**My recent video**

**[⭐️ 88. Merge Sorted Array video is available from here](https://youtu.be/TTWKBqG-6IU)**

_Explanation source: [original post](https://leetcode.com/problems/spiral-matrix/solutions/5513240/)_

```java
import java.util.*;

public class Solution0054_SpiralMatrix_Approach1 {
    public List<Integer> spiralOrder(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int x = 0;
        int y = 0;
        int dx = 1;
        int dy = 0;
        List<Integer> res = new ArrayList<>();

        for (int i = 0; i < rows * cols; i++) {
            res.add(matrix[y][x]);
            matrix[y][x] = -101; // the range of numbers in matrix is from -100 to 100

            if (!(0 <= x + dx && x + dx < cols && 0 <= y + dy && y + dy < rows) || matrix[y+dy][x+dx] == -101) {
                int temp = dx;
                dx = -dy;
                dy = temp;
            }

            x += dx;
            y += dy;
        }

        return res;        
    }
}
```

### 💡 Approach 2: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution0054_SpiralMatrix_Approach2.java`](./Solution0054_SpiralMatrix_Approach2.java)

#### 📝 Explanation

**🌀 Spiral Matrix Traversal | Layer-by-Layer Boundary Processing**

**Intuition**

This problem asks us to traverse a matrix in spiral order: right → down → left → up, then repeat for inner layers. We need to maintain four boundaries (top, bottom, left, right) and shrink them inward after processing each side. The key is handling edge cases where rows or columns are exhausted before completing a full spiral layer.

**Approach**

We'll use a boundary-shrinking layer traversal strategy:
1. **Boundary initialization**: Set top=0, bottom=rows-1, left=0, right=cols-1
2. **Right traversal**: Move left to right along top row, then increment top
3. **Down traversal**: Move top to bottom along right column, then decrement right
4. **Left traversal**: Check if layer still valid, move right to left along bottom, decrement bottom
5. **Up traversal**: Check if layer still valid, move bottom to top along left, increment left
6. **Layer completion**: Repeat until boundaries cross

The boundary checks before left and up traversals prevent duplicate elements in non-square matrices.

**Complexity**

- Time complexity: $$O(m \times n)$$
  Where m and n are matrix dimensions, as we visit each element exactly once.

- Space complexity: $$O(1)$$
  Excluding output array, we use only constant space for boundary variables.

_Explanation source: [original post](https://leetcode.com/problems/spiral-matrix/solutions/7487622/)_

```java
import java.util.*;

public class Solution0054_SpiralMatrix_Approach2 {
    public List<Integer> spiralOrder(int[][] matrix) {
        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;
        List<Integer> spiral = new ArrayList<>();

        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++)
                spiral.add(matrix[top][i]);
            top++;

            for (int j = top; j <= bottom; j++)
                spiral.add(matrix[j][right]);
            right--;

            if (top <= bottom) {
                for (int k = right; k >= left; k--)
                    spiral.add(matrix[bottom][k]);
                bottom--;
            }

            if (left <= right) {
                for (int l = bottom; l >= top; l--)
                    spiral.add(matrix[l][left]);
                left++;
            }
        }

        return spiral;
    }
}
```

### 💡 Approach 3: ⚡CLEAN CODE⚡| ✅✅BEATS 100%🍨| [C++/Java/Py3/JS]🗝️ EASY EXPLANATION🧊 — [`Solution0054_SpiralMatrix_Approach3.java`](./Solution0054_SpiralMatrix_Approach3.java)

#### 📝 Explanation

**Intuition**

The goal is to traverse a 2D matrix in a spiral order. This involves starting from the top-left corner and iteratively moving outward layer by layer in a spiral pattern. The traversal sequence is as follows:
- Traverse the top row from left to right.
- Traverse the right column from top to bottom.
- Traverse the bottom row from right to left (if applicable).
- Traverse the left column from bottom to top (if applicable).

The boundaries (`top`, `bottom`, `left`, `right`) are updated after traversing each layer until all elements of the matrix are visited.

---

**Approach**

1. Initialize the boundaries:
   - `top` to 0 (representing the first row).
   - `bottom` to the last row.
   - `left` to 0 (representing the first column).
   - `right` to the last column.
2. Create an empty list `res` to store the result.
3. Use a `while` loop that continues as long as `top <= bottom` and `left <= right`.
4. Perform the following steps in sequence:
   - Traverse the **top row** from `left` to `right` and add elements to `res`. Increment `top` to move the boundary downward.
   - Traverse the **right column** from `top` to `bottom` and add elements to `res`. Decrement `right` to move the boundary inward.
   - If `top <= bottom`, traverse the **bottom row** from `right` to `left` in reverse order and add elements to `res`. Decrement `bottom` to move the boundary upward.
   - If `left <= right`, traverse the **left column** from `bottom` to `top` in reverse order and add elements to `res`. Increment `left` to move the boundary inward.
5. Repeat the process until all elements are visited.
6. Return the result list `res`.

---

**Complexity**

- **Time Complexity**: \( O(N \times M) \), where \( N \) is the number of rows and \( M \) is the number of columns. Each element is visited exactly once.
- **Space Complexity**: \( O(1) \) additional space (excluding the output list).

```

_Explanation source: [original post](https://leetcode.com/problems/spiral-matrix/solutions/6300590/)_

```java
import java.util.*;

public class Solution0054_SpiralMatrix_Approach3 {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            // Top row
            for (int i = left; i <= right; i++) {
                res.add(matrix[top][i]);
            }
            top++;

            // Right column
            for (int i = top; i <= bottom; i++) {
                res.add(matrix[i][right]);
            }
            right--;

            if (top <= bottom) {
                // Bottom row
                for (int i = right; i >= left; i--) {
                    res.add(matrix[bottom][i]);
                }
                bottom--;
            }

            if (left <= right) {
                // Left column
                for (int i = bottom; i >= top; i--) {
                    res.add(matrix[i][left]);
                }
                left++;
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0054_SpiralMatrix_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0054_spiral_matrix/java/Solution0054_SpiralMatrix_Approach1Test.java)
- [`Solution0054_SpiralMatrix_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0054_spiral_matrix/java/Solution0054_SpiralMatrix_Approach2Test.java)
- [`Solution0054_SpiralMatrix_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_0054_spiral_matrix/java/Solution0054_SpiralMatrix_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
