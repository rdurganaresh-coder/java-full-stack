<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #48 — Rotate Image

### *Matrices & Grids · Array, Math, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#48** | 🟡 Medium | Array, Math, Matrix | [`Solution0048_RotateImage_Approach1.java`](./Solution0048_RotateImage_Approach1.java) · [`Solution0048_RotateImage_Approach2.java`](./Solution0048_RotateImage_Approach2.java) · [`Solution0048_RotateImage_Approach3.java`](./Solution0048_RotateImage_Approach3.java) | [Open Problem](https://leetcode.com/problems/rotate-image/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `n x n` 2D `matrix` representing an image, rotate the image by **90** degrees (clockwise).

You have to rotate the image [**in-place**](https://en.wikipedia.org/wiki/In-place_algorithm), which means you have to modify the input 2D matrix directly. **DO NOT** allocate another 2D matrix and do the rotation.

**Example 1:**

![](./images/lc_0048_rotate_image_img1.jpg)
    
    
    **Input:** matrix = [[1,2,3],[4,5,6],[7,8,9]]
    **Output:** [[7,4,1],[8,5,2],[9,6,3]]
    

**Example 2:**

![](./images/lc_0048_rotate_image_img2.jpg)
    
    
    **Input:** matrix = [[5,1,9,11],[2,4,8,10],[13,3,6,7],[15,14,12,16]]
    **Output:** [[15,13,2,5],[14,3,4,1],[12,6,8,9],[16,7,10,11]]
    

**Constraints:**

  * `n == matrix.length == matrix[i].length`
  * `1 <= n <= 20`
  * `-1000 <= matrix[i][j] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution0048_RotateImage_Approach1.java`](./Solution0048_RotateImage_Approach1.java)

#### 📝 Explanation

**Intuition**

This problem asks us to rotate a square matrix 90 degrees clockwise. The elegant approach is to recognize that a 90° clockwise rotation can be achieved through two simple transformations: first transpose the matrix (swap rows with columns), then reverse each row. This avoids complex index calculations and uses straightforward operations.

**Approach**

We'll use a two-phase transformation strategy:
1. **Transpose operation**: Swap elements across the main diagonal (matrix[i][j] ↔ matrix[j][i])
2. **Upper triangle iteration**: Only swap elements above diagonal to avoid double-swapping
3. **Row reversal**: Reverse each row to complete the 90° clockwise rotation
4. **In-place modification**: Both operations modify the matrix directly without extra space
5. **Sequential application**: Transpose converts rows to columns, reversal flips their order

This approach leverages the mathematical property that rotation = transpose + reverse for clockwise 90°.

**Complexity**

- Time complexity: $$O(n^2)$$
  Where n is the matrix dimension, for transposing (n²/2 swaps) and reversing (n²/2 operations).

- Space complexity: $$O(1)$$
  We perform all operations in-place using only constant extra space for swap variables.

_Explanation source: [original post](https://leetcode.com/problems/rotate-image/solutions/7484792/)_

```java
import java.util.*;

public class Solution0048_RotateImage_Approach1 {
    public void rotate(int[][] matrix) {
        int n = matrix.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        for (int i = 0; i < n; i++) {
            int l = 0, r = n - 1;
            while (l < r) {
                int temp = matrix[i][l];
                matrix[i][l] = matrix[i][r];
                matrix[i][r] = temp;
                l++;
                r--;
            }
        }
    }
}
```

### 💡 Approach 2: [Beats 100%🔥] | Super Easy Explanation🚀 | Java, C++, Python, JavaScript — [`Solution0048_RotateImage_Approach2.java`](./Solution0048_RotateImage_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

To rotate a square matrix 90 degrees clockwise in-place, we can use a two-step transformation. First, we **transpose** the matrix by swapping elements across the main diagonal. Then, we **reverse** each row. This sequence of operations efficiently moves each element to its correct final position.

-----

**🚀 Approach**

1.  **Transpose** the matrix in-place by swapping `matrix[i][j]` with `matrix[j][i]` for all elements in the upper triangle.
2.  After transposing, **reverse** each row to complete the 90-degree clockwise rotation. This can be done by swapping elements from the beginning and end of each row, moving towards the center.

-----

**📈 Complexity**

  - **Time complexity:** *`O(n * n)`* — We perform two passes over the $n * n$ matrix.
  - **Space complexity:** *`O(1)`* — The rotation is done in-place.

-----

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/rotate-image/solutions/7159062/)_

```java
import java.util.*;

public class Solution0048_RotateImage_Approach2 {
    public void rotate(int[][] matrix) {
        int n = matrix.length;

        // Step 1: **Transpose** the matrix
        // Swap elements across the main diagonal
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // Step 2: **Reverse** each row
        // Swap elements from left to right for each row
        for (int i = 0; i < n; i++) {
            int left = 0;
            int right = n - 1;
            while (left < right) {
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;
                left++;
                right--;
            }
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0048_RotateImage_Approach3.java`](./Solution0048_RotateImage_Approach3.java)

```java
import java.util.*;

public class Solution0048_RotateImage_Approach3 {
    public void rotate(int[][] matrix) {
        int l = 0;
        int r = matrix.length - 1;
        
        while ( l < r )
        {
            for(int i = 0; i < r - l; i++)
            {
                int top = l;
                int bottom = r;
                 //save the topleft
                int topLeft = matrix[top][l + i];

                //move bottom left into top left
                matrix[top][l + i] = matrix[bottom - i][l];

                // move bottom right into bottom left
                matrix[bottom - i][l] = matrix[bottom][r - i];

                // move top right into bottom right
                matrix[bottom][r - i] = matrix[top + i][r];

                // move top left into top right
                matrix[top + i][r] = topLeft;
                
            }
            
            r -= 1;
            l += 1;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0048_RotateImage_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0048_rotate_image/java/Solution0048_RotateImage_Approach1Test.java)
- [`Solution0048_RotateImage_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0048_rotate_image/java/Solution0048_RotateImage_Approach2Test.java)
- [`Solution0048_RotateImage_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_0048_rotate_image/java/Solution0048_RotateImage_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
