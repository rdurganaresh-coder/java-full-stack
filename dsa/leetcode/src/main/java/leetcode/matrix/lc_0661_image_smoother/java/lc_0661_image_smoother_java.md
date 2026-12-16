<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #661 — Image Smoother

### *Matrices & Grids · Array, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#661** | 🟢 Easy | Array, Matrix | [`Solution0661_ImageSmoother_Approach1.java`](./Solution0661_ImageSmoother_Approach1.java) · [`Solution0661_ImageSmoother_Approach2.java`](./Solution0661_ImageSmoother_Approach2.java) · [`Solution0661_ImageSmoother_Approach3.java`](./Solution0661_ImageSmoother_Approach3.java) | [Open Problem](https://leetcode.com/problems/image-smoother/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An **image smoother** is a filter of the size `3 x 3` that can be applied to each cell of an image by rounding down the average of the cell and the eight surrounding cells (i.e., the average of the nine cells in the blue smoother). If one or more of the surrounding cells of a cell is not present, we do not consider it in the average (i.e., the average of the four cells in the red smoother).

![](./images/lc_0661_image_smoother_img1.jpg)

Given an `m x n` integer matrix `img` representing the grayscale of an image, return _the image after applying the smoother on each cell of it_.

**Example 1:**

![](./images/lc_0661_image_smoother_img2.jpg)
    
    
    **Input:** img = [[1,1,1],[1,0,1],[1,1,1]]
    **Output:** [[0,0,0],[0,0,0],[0,0,0]]
    **Explanation:**
    For the points (0,0), (0,2), (2,0), (2,2): floor(3/4) = floor(0.75) = 0
    For the points (0,1), (1,0), (1,2), (2,1): floor(5/6) = floor(0.83333333) = 0
    For the point (1,1): floor(8/9) = floor(0.88888889) = 0
    

**Example 2:**

![](./images/lc_0661_image_smoother_img3.jpg)
    
    
    **Input:** img = [[100,200,100],[200,50,200],[100,200,100]]
    **Output:** [[137,141,137],[141,138,141],[137,141,137]]
    **Explanation:**
    For the points (0,0), (0,2), (2,0), (2,2): floor((100+200+200+50)/4) = floor(137.5) = 137
    For the points (0,1), (1,0), (1,2), (2,1): floor((200+200+50+200+100+100)/6) = floor(141.666667) = 141
    For the point (1,1): floor((50+200+200+200+200+100+100+100+100)/9) = floor(138.888889) = 138
    

**Constraints:**

  * `m == img.length`
  * `n == img[i].length`
  * `1 <= m, n <= 200`
  * `0 <= img[i][j] <= 255`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0661_ImageSmoother_Approach1.java`](./Solution0661_ImageSmoother_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

---

**Example Explanation**

**Original Image Matrix:**

**Resulting Image Matrix:**

**Explanation:**
1. For each cell in the original matrix, apply the 3x3 smoother filter.
2. Calculate the average of the cell and its eight surrounding cells, considering only valid neighbors.
3. Set the value of the corresponding cell in the result matrix as the floor of the average.

Now, let\'s take an example for one cell in the middle of the matrix:

**Example:**
Consider the cell (1, 1) in the original matrix:

Here, X represents the current cell. Calculate the sum of X and its eight neighbors: 1 + 0 + 1 + 1 + 0 + 1 + 1 + 0 + 1 = 6.

Count the valid neighbors (excluding the ones outside the matrix): 8.

Calculate the floor of the average: floor(6 / 8) = 0.

Set the value of the corresponding cell in the result matrix (1, 1) as 0.

Repeat this process for each cell, and you get the resulting image matrix.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires applying a 3x3 smoother filter to each cell of a grayscale image. The smoother calculates the floor of the average of the current cell and its eight surrounding cells. If a surrounding cell is not present, it is not considered in the average.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Iterate through each cell in the image matrix.
2. For each cell, calculate the sum of the values of the cell and its eight surrounding cells.
3. Count the number of valid cells included in the sum.
4. Set the value of the corresponding cell in the result matrix as the floor of the sum divided by the count.
5. Return the result matrix.

**Complexity**

- Time Complexity: `O(m * n)`, where m and n are the dimensions of the image matrix. We iterate through each cell once.
- Space Complexity: `O(m * n)`, the space required for the result matrix.

_Explanation source: [original post](https://leetcode.com/problems/image-smoother/solutions/4423344/)_

```java
import java.util.*;

public class Solution0661_ImageSmoother_Approach1 {
    public int[][] imageSmoother(int[][] img) {
        // Save the dimensions of the image.
        int m = img.length;
        int n = img[0].length;

        // Create a new image of the same dimension as the input image.
        int[][] smoothImg = new int[m][n];

        // Iterate over the cells of the image.
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // Initialize the sum and count
                int sum = 0;
                int count = 0;

                // Iterate over all plausible nine indices.
                for (int x = i - 1; x <= i + 1; x++) {
                    for (int y = j - 1; y <= j + 1; y++) {
                        // If the indices form valid neighbor
                        if (0 <= x && x < m && 0 <= y && y < n) {
                            sum += img[x][y];
                            count += 1;
                        }
                    }
                }

                // Store the rounded down value in smoothImg[i][j].
                smoothImg[i][j] = sum / count;
            }
        }

        // Return the smooth image.
        return smoothImg;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0661_ImageSmoother_Approach2.java`](./Solution0661_ImageSmoother_Approach2.java)

```java
import java.util.*;

public class Solution0661_ImageSmoother_Approach2 {
    public int[][] imageSmoother(int[][] img) {
        // Save the dimensions of the image.
        int m = img.length;
        int n = img[0].length;

        // Create temp array of size n.
        int[] temp = new int[n];
        int prevVal = 0;

        // Iterate over the cells of the image.
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // Initialize the sum and count
                int sum = 0;
                int count = 0;

                // Bottom neighbors
                if (i + 1 < m) {
                    if (j - 1 >= 0) {
                        sum += img[i + 1][j - 1];
                        count += 1;
                    }
                    sum += img[i + 1][j];
                    count += 1;
                    if (j + 1 < n) {
                        sum += img[i + 1][j + 1];
                        count += 1;
                    }
                }

                // Next neighbor
                if (j + 1 < n) {
                    sum += img[i][j + 1];
                    count += 1;
                }

                // This cell
                sum += img[i][j];
                count += 1;

                // Previous neighbor
                if (j - 1 >= 0) {
                    sum += temp[j - 1];
                    count += 1;
                }

                // Top neighbors
                if (i - 1 >= 0) {
                    // Left-top corner-sharing neighbor.
                    if (j - 1 >=  0) {
                        sum += prevVal;
                        count += 1;
                    }

                    // Top edge-sharing neighbor.
                    sum += temp[j];
                    count += 1;

                    // Right-top corner-sharing neighbor.
                    if (j + 1 < n) {
                        sum += temp[j + 1];
                        count += 1;
                    }
                }

                // Store the original value of temp[j], which represents
                // original value of img[i - 1][j].
                if (i - 1 >= 0) {
                    prevVal = temp[j];
                }

                // Save current value of img[i][j] in temp[j].
                temp[j] = img[i][j];

                // Overwrite with smoothed value.
                img[i][j] = sum / count;
            }
        }

        // Return the smooth image.
        return img;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0661_ImageSmoother_Approach3.java`](./Solution0661_ImageSmoother_Approach3.java)

```java
import java.util.*;

public class Solution0661_ImageSmoother_Approach3 {
    public int[][] imageSmoother(int[][] img) {
        // Save the dimensions of the image.
        int m = img.length;
        int n = img[0].length;

        // Iterate over the cells of the image.
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // Initialize the sum and count
                int sum = 0;
                int count = 0;

                // Iterate over all plausible nine indices.
                for (int x = i - 1; x <= i + 1; x++) {
                    for (int y = j - 1; y <= j + 1; y++) {
                        // If the indices form valid neighbor
                        if (0 <= x && x < m && 0 <= y && y < n) {
                            // Extract the original value of img[x][y].
                            sum += img[x][y] % 256;
                            count += 1;
                        }
                    }
                }

                // Encode the smoothed value in img[i][j].
                img[i][j] += (sum / count) * 256;
            }
        }

        // Extract the smoothed value from encoded img[i][j].
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                img[i][j] /= 256;
            }
        }

        // Return the smooth image.
        return img;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0661_ImageSmoother_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0661_image_smoother/java/Solution0661_ImageSmoother_Approach1Test.java)
- [`Solution0661_ImageSmoother_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0661_image_smoother/java/Solution0661_ImageSmoother_Approach2Test.java)
- [`Solution0661_ImageSmoother_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_0661_image_smoother/java/Solution0661_ImageSmoother_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
