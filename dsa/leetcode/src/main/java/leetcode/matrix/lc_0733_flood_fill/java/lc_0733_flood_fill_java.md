<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #733 — Flood Fill

### *Matrices & Grids · Array, Depth-First Search, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#733** | 🟢 Easy | Array, Depth-First Search, Breadth-First Search, Matrix | [`Solution0733_FloodFill_Approach1.java`](./Solution0733_FloodFill_Approach1.java) · [`Solution0733_FloodFill_Approach2.java`](./Solution0733_FloodFill_Approach2.java) | [Open Problem](https://leetcode.com/problems/flood-fill/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an image represented by an `m x n` grid of integers `image`, where `image[i][j]` represents the pixel value of the image. You are also given three integers `sr`, `sc`, and `color`. Your task is to perform a **flood fill** on the image starting from the pixel `image[sr][sc]`.

To perform a **flood fill** :

  1. Begin with the starting pixel and change its color to `color`.
  2. Perform the same process for each pixel that is **directly adjacent** (pixels that share a side with the original pixel, either horizontally or vertically) and shares the **same color** as the starting pixel.
  3. Keep **repeating** this process by checking neighboring pixels of the _updated_ pixels and modifying their color if it matches the original color of the starting pixel.
  4. The process **stops** when there are **no more** adjacent pixels of the original color to update.



Return the **modified** image after performing the flood fill.

**Example 1:**

**Input:** image = [[1,1,1],[1,1,0],[1,0,1]], sr = 1, sc = 1, color = 2

**Output:** [[2,2,2],[2,2,0],[2,0,1]]

**Explanation:**

![](./images/lc_0733_flood_fill_img1.jpg)

From the center of the image with position `(sr, sc) = (1, 1)` (i.e., the red pixel), all pixels connected by a path of the same color as the starting pixel (i.e., the blue pixels) are colored with the new color.

Note the bottom corner is **not** colored 2, because it is not horizontally or vertically connected to the starting pixel.

**Example 2:**

**Input:** image = [[0,0,0],[0,0,0]], sr = 0, sc = 0, color = 0

**Output:** [[0,0,0],[0,0,0]]

**Explanation:**

The starting pixel is already colored with 0, which is the same as the target color. Therefore, no changes are made to the image.

**Constraints:**

  * `m == image.length`
  * `n == image[i].length`
  * `1 <= m, n <= 50`
  * `0 <= image[i][j], color < 2^16`
  * `0 <= sr < m`
  * `0 <= sc < n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0733_FloodFill_Approach1.java`](./Solution0733_FloodFill_Approach1.java)

```java
import java.util.*;

public class Solution0733_FloodFill_Approach1 {
    public int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
        int color = image[sr][sc];
        if (color != newColor) {
            dfs(image, sr, sc, color, newColor);
        }
        return image;
    }
    public void dfs(int[][] image, int r, int c, int color, int newColor) {
        if (image[r][c] == color) {
            image[r][c] = newColor;
            if (r >= 1) {
                dfs(image, r - 1, c, color, newColor);
            }
            if (c >= 1) {
                dfs(image, r, c - 1, color, newColor);
            }
            if (r + 1 < image.length) {
                dfs(image, r + 1, c, color, newColor);
            }
            if (c + 1 < image[0].length) {
                dfs(image, r, c + 1, color, newColor);
            }
        }
    }
}
```

### 💡 Approach 2: 🔥Easy  & Efficient Flood Fill in JAVA || Beats 100% — [`Solution0733_FloodFill_Approach2.java`](./Solution0733_FloodFill_Approach2.java)

#### 📝 Explanation

**💡Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The goal is to replace all connected pixels (4-directionally) that have the same original color (prev) with a new color.
- The algorithm follows a Depth-First Search (DFS) pattern to explore and fill recursively in four directions: up, down, left, and right.

**🧠 Approach**

<!-- Describe your approach to solving the problem. -->
1. Start from a given pixel (i, j) in the image.
2. **Check for boundaries:** If (i, j) is out of the image bounds, stop recursion (return).
3. **Color match check:** If the current pixel doesn't match the target color (prev), it's not part of the region to fill, so return.
4. **Replace color:** Change the color of the current pixel to the new color (color).
5. **Recursive fill:** Call the same function recursively for:
    - Up
    - Down
    - Left
    - Right
6. Repeat steps 2–5 for all valid and connected pixels of the same original color.
7. This continues until all connected, same-colored pixels have been visited and updated.
8. Each pixel is visited only once, making the algorithm efficient in terms of time.

**Complexity**

- Time complexity : $$O(m x n)$$
- As we are visiting each Pixel once
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity : $$O(m × n)$$
- Recursion stack
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/flood-fill/solutions/6998503/)_

```java
import java.util.*;

public class Solution0733_FloodFill_Approach2 {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        // fill(image,sr,sc,color,image[sr][sc]);
        if (image[sr][sc] != color) {
        fill(image, sr, sc, color, image[sr][sc]);
    }
        return image;
    }


    public void fill(int[][] image, int i, int j, int color, int prev){
        // Base case for checking i & j are within the matrix Bounds
        if(i<0 ||j<0 || i>image.length-1 || j>image[0].length-1){
            return;
        }
        // Skiping if the pixels val is diff from intial val or original val
        if(image[i][j]!=prev)return;
         // Changing if the pixels val is same to inital one
        image[i][j] = color;
        // Treversing the whole matrix (Image[][])
        fill(image,i-1,j,color,prev); //Vertically Top pixel
        fill(image,i+1,j,color,prev); //Vertically Down pixel
        fill(image,i,j-1,color,prev); //Horizontally Left pixel
        fill(image,i,j+1,color,prev); //horizontally  Right pixel
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0733_FloodFill_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0733_flood_fill/java/Solution0733_FloodFill_Approach1Test.java)
- [`Solution0733_FloodFill_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0733_flood_fill/java/Solution0733_FloodFill_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
