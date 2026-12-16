<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3030 — Find the Grid of Region Average

### *Matrices & Grids · Array, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3030** | 🟡 Medium | Array, Matrix | [`Solution3030_FindTheGridOfRegionAverage.java`](./Solution3030_FindTheGridOfRegionAverage.java) | [Open Problem](https://leetcode.com/problems/find-the-grid-of-region-average/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given `m x n` grid `image` which represents a grayscale image, where `image[i][j]` represents a pixel with intensity in the range `[0..255]`. You are also given a **non-negative** integer `threshold`.

Two pixels are **adjacent** if they share an edge.

A **region** is a `3 x 3` subgrid where the **absolute difference** in intensity between any two **adjacent** pixels is **less than or equal to** `threshold`.

All pixels in a region belong to that region, note that a pixel can belong to **multiple** regions.

You need to calculate a `m x n` grid `result`, where `result[i][j]` is the **average** intensity of the regions to which `image[i][j]` belongs, **rounded down** to the nearest integer. If `image[i][j]` belongs to multiple regions, `result[i][j]` is the **average** of the**rounded-down average** intensities of these regions, **rounded down** to the nearest integer. If `image[i][j]` does**not** belong to any region, `result[i][j]` is **equal to** `image[i][j]`.

Return the grid `result`.

**Example 1:**

**Input:** image = [[5,6,7,10],[8,9,10,10],[11,12,13,10]], threshold = 3

**Output:** [[9,9,9,9],[9,9,9,9],[9,9,9,9]]

**Explanation:**

![](./images/lc_3030_find_the_grid_of_region_average_img1.png)

There are two regions as illustrated above. The average intensity of the first region is 9, while the average intensity of the second region is 9.67 which is rounded down to 9. The average intensity of both of the regions is (9 + 9) / 2 = 9. As all the pixels belong to either region 1, region 2, or both of them, the intensity of every pixel in the result is 9.

Please note that the rounded-down values are used when calculating the average of multiple regions, hence the calculation is done using 9 as the average intensity of region 2, not 9.67.

**Example 2:**

**Input:** image = [[10,20,30],[15,25,35],[20,30,40],[25,35,45]], threshold = 12

**Output:** [[25,25,25],[27,27,27],[27,27,27],[30,30,30]]

**Explanation:**

![](./images/lc_3030_find_the_grid_of_region_average_img2.png)

There are two regions as illustrated above. The average intensity of the first region is 25, while the average intensity of the second region is 30. The average intensity of both of the regions is (25 + 30) / 2 = 27.5 which is rounded down to 27.

All the pixels in row 0 of the image belong to region 1, hence all the pixels in row 0 in the result are 25. Similarly, all the pixels in row 3 in the result are 30. The pixels in rows 1 and 2 of the image belong to region 1 and region 2, hence their assigned value is 27 in the result.

**Example 3:**

**Input:** image = [[5,6,7],[8,9,10],[11,12,13]], threshold = 1

**Output:** [[5,6,7],[8,9,10],[11,12,13]]

**Explanation:**

There is only one `3 x 3` subgrid, while it does not have the condition on difference of adjacent pixels, for example, the difference between `image[0][0]` and `image[1][0]` is `|5 - 8| = 3 > threshold = 1`. None of them belong to any valid regions, so the `result` should be the same as `image`.

**Constraints:**

  * `3 <= n, m <= 500`
  * `0 <= image[i][j] <= 255`
  * `0 <= threshold <= 255`

---

## ☕ Java Solutions

### 💡 Approach 1: Straight approach, following the problem statement line by line — [`Solution3030_FindTheGridOfRegionAverage.java`](./Solution3030_FindTheGridOfRegionAverage.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Just followed the problem statement, check for validity (i.e. all neighbours less than threshhold)
If so, compute region average and put into cell. Problem says the same

**Approach**

<!-- Describe your approach to solving the problem. -->
- Check if region is valid
- Compute it's total (and avg= total/9)
- Add that avg to overall sum and increase count. Use this later to compute avg of avg

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->O(m · n)
 — there are O(m·n) candidate 3×3 windows, each checked and summed in constant work (at most 12 adjacency checks + 9 sums) thus making individuals )(1).

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(m x n)

_Explanation source: [original post](https://leetcode.com/problems/find-the-grid-of-region-average/solutions/8606602/)_

```java
import java.util.*;

public class Solution3030_FindTheGridOfRegionAverage {
    public int[][] resultGrid(int[][] image, int threshold) {
        int m = image.length, n = image[0].length;
        int[][] sum = new int[m][n];   // sum of regionional averages
        int[][] cnt = new int[m][n];   // number of regions covering this cell (post validity)

        for (int i = 0; i + 3 <= m; i++) {
            for (int j = 0; j + 3 <= n; j++) {
                if (isRegion(image, i, j, threshold)) {
                    int total = 0;
                    for (int r = i; r < i + 3; r++) {
                        for (int c = j; c < j + 3; c++) {
                            total += image[r][c];
                        }
                    }
                    int avg = total / 9;  //regional avg
                    for (int r = i; r < i + 3; r++) {
                        for (int c = j; c < j + 3; c++) {
                            sum[r][c] += avg;
                            cnt[r][c]++;
                        }
                    }
                }
            }
        }

        int[][] result = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                //if no valid region present then retun image value itself else the overall avg
                result[i][j] = (cnt[i][j] == 0) ? image[i][j] : sum[i][j] / cnt[i][j];
            }
        }
        return result;
    }

    private boolean isRegion(int[][] image, int i, int j, int threshold) {
        // horizontal adjacent pairs, check validity here
        for (int r = i; r < i + 3; r++) {
            for (int c = j; c < j + 2; c++) {
                if (Math.abs(image[r][c] - image[r][c + 1]) > threshold) return false;
            }
        }
        // vertical adjacent pairs, check validity here
        for (int r = i; r < i + 2; r++) {
            for (int c = j; c < j + 3; c++) {
                if (Math.abs(image[r][c] - image[r + 1][c]) > threshold) return false;
            }
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3030_FindTheGridOfRegionAverageTest.java`](../../../../../../test/java/leetcode/matrix/lc_3030_find_the_grid_of_region_average/java/Solution3030_FindTheGridOfRegionAverageTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
