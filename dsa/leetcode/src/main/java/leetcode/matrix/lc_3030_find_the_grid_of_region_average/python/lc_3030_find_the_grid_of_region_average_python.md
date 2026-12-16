[← Back to Matrices & Grids](../../README.md)

# 🧩 #3030 — Find the Grid of Region Average (Python)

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

![](../java/images/lc_3030_find_the_grid_of_region_average_img1.png)

There are two regions as illustrated above. The average intensity of the first region is 9, while the average intensity of the second region is 9.67 which is rounded down to 9. The average intensity of both of the regions is (9 + 9) / 2 = 9. As all the pixels belong to either region 1, region 2, or both of them, the intensity of every pixel in the result is 9.

Please note that the rounded-down values are used when calculating the average of multiple regions, hence the calculation is done using 9 as the average intensity of region 2, not 9.67.

**Example 2:**

**Input:** image = [[10,20,30],[15,25,35],[20,30,40],[25,35,45]], threshold = 12

**Output:** [[25,25,25],[27,27,27],[27,27,27],[30,30,30]]

**Explanation:**

![](../java/images/lc_3030_find_the_grid_of_region_average_img2.png)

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

## 🐍 Python Solutions

**Python tests:** [`Solution3030_FindTheGridOfRegionAverage_Approach1_test.py`](../../../../../../test/python/matrix/lc_3030_find_the_grid_of_region_average/Solution3030_FindTheGridOfRegionAverage_Approach1_test.py) · [`Solution3030_FindTheGridOfRegionAverage_Approach2_test.py`](../../../../../../test/python/matrix/lc_3030_find_the_grid_of_region_average/Solution3030_FindTheGridOfRegionAverage_Approach2_test.py)

### 🐍 Python 1: Prefix-Sum Increasing Order — [`Solution3030_FindTheGridOfRegionAverage_Approach1.py`](./Solution3030_FindTheGridOfRegionAverage_Approach1.py)

#### 📝 Explanation

**Intuition**

Maintain 3 types of prefix

1. Prefix for sum
2. Prefix for running adjacent rows count that follows the threshold
3. Same for colunms

Check at any point that if there is any possibility of a region just update the total and count for all indexes in that region as region is only 3x3.

_Explanation source: [original post](https://leetcode.com/problems/find-the-grid-of-region-average/solutions/8374453/)_

```python
class Solution3030_FindTheGridOfRegionAverage_Approach1:
    def resultGrid(self, image: List[List[int]], threshold: int) -> List[List[int]]:
        m, n = len(image), len(image[0])

        rows = [[1 for _ in range(n)] for _ in range(m)]

        cols = [[1 for _ in range(n)] for _ in range(m)]

        prefix = [[0 for _ in range(n)] for _ in range(m)]

        regions = [[[0, 0] for _ in range(n)] for _ in range(m)]

        for i in range(m):
            for j in range(n):
                prefix[i][j] = image[i][j]

                if i > 0:
                    prefix[i][j] += prefix[i-1][j]

                if j > 0:
                    prefix[i][j] += prefix[i][j-1]

                if i > 0 and j > 0:
                    prefix[i][j] -= prefix[i-1][j-1]

                if j > 0 and abs(image[i][j] - image[i][j-1]) <= threshold:
                    rows[i][j] = rows[i][j-1] + 1

                if i > 0 and abs(image[i][j] - image[i-1][j]) <= threshold:
                    cols[i][j] = cols[i-1][j] + 1

                if j >= 2 and i >= 2:

                    if rows[i][j] >= 3 and rows[i-1][j] >= 3 and rows[i-2][j] >= 3:
                        if cols[i][j] >= 3 and cols[i][j-1] >= 3 and cols[i][j-2] >= 3:
                            total = prefix[i][j]

                            if i >= 3:
                                total -= prefix[i-3][j]

                            if j >= 3:
                                total -= prefix[i][j-3]

                            if i >= 3 and j >= 3:
                                total += prefix[i-3][j-3]

                            for k in range(i-2, i+1):
                                for t in range(j-2, j+1):
                                    regions[k][t][0] += (total // 9)
                                    regions[k][t][1] += 1


        output = [[image[i][j] for j in range(n)] for i in range(m)]

        for i in range(m):
            for j in range(n):
                if regions[i][j][1] == 0:
                    continue

                output[i][j] = regions[i][j][0] // regions[i][j][1]

        return output
```

### 🐍 Python 2:  valid 3×3 regions — [`Solution3030_FindTheGridOfRegionAverage_Approach2.py`](./Solution3030_FindTheGridOfRegionAverage_Approach2.py)

#### 📝 Explanation

**Intuition**

We need to identify **valid 3×3 regions** in the image where all adjacent pixels differ by at most `threshold`. Each pixel can belong to multiple regions, and its final value is the average of the rounded-down averages of those regions. If a pixel belongs to no region, it keeps its original intensity.
The key idea is to scan all possible 3×3 subgrids, check validity, compute their average, and then assign that average to all pixels inside the region.

---

**Approach**

1. Iterate over all possible 3×3 subgrids (top-left corner ranges from `(0,0)` to `(m-3,n-3)`).
2. For each subgrid, check validity:
   - Compare each pixel with its neighbors inside the 3×3 block.
   - If all differences ≤ `threshold`, the region is valid.
3. If valid, compute the average intensity of the 9 pixels (rounded down).
4. Store this average for each pixel in the region (since pixels can belong to multiple regions).
5. After processing all regions:
   - For each pixel, if it has region averages, compute the average of those values (rounded down).
   - Otherwise, keep the original pixel value.

---

**Complexity**

- **Time complexity:**
  - Checking each 3×3 region → \(O(m \cdot n)\).
  - Each region check involves constant work (9 cells × 4 neighbors).
  - Overall: \(O(m \cdot n)\).

- **Space complexity:**
  - We store region averages per pixel → \(O(m \cdot n)\).

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-grid-of-region-average/solutions/8303004/)_

```python
from typing import List

class Solution3030_FindTheGridOfRegionAverage_Approach2:
    def resultGrid(self, image: List[List[int]], threshold: int) -> List[List[int]]:
        m, n = len(image), len(image[0])
        result = [[[] for _ in range(n)] for _ in range(m)]

        def valid_region(i, j):
            for x in range(i, i+3):
                for y in range(j, j+3):
                    for dx, dy in [(1,0),(-1,0),(0,1),(0,-1)]:
                        nx, ny = x+dx, y+dy
                        if i <= nx < i+3 and j <= ny < j+3:
                            if abs(image[x][y] - image[nx][ny]) > threshold:
                                return False
            return True

        # Scan all possible 3x3 regions
        for i in range(m-2):
            for j in range(n-2):
                if valid_region(i, j):
                    avg = sum(image[x][y] for x in range(i, i+3) for y in range(j, j+3)) // 9
                    for x in range(i, i+3):
                        for y in range(j, j+3):
                            result[x][y].append(avg)

        # Build final result grid
        ans = [[0]*n for _ in range(m)]
        for i in range(m):
            for j in range(n):
                if result[i][j]:
                    ans[i][j] = sum(result[i][j]) // len(result[i][j])
                else:
                    ans[i][j] = image[i][j]
        return ans
```
