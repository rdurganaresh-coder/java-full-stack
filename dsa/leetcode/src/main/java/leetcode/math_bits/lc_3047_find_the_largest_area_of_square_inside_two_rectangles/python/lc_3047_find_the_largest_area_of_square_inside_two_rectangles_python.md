[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3047 — Find the Largest Area of Square Inside Two Rectangles (Python)

## 📖 Problem Statement

There exist `n` rectangles in a 2D plane with edges parallel to the x and y axis. You are given two 2D integer arrays `bottomLeft` and `topRight` where `bottomLeft[i] = [a_i, b_i]` and `topRight[i] = [c_i, d_i]` represent the **bottom-left** and **top-right** coordinates of the `i^th` rectangle, respectively.

You need to find the **maximum** area of a **square** that can fit inside the intersecting region of at least two rectangles. Return `0` if such a square does not exist.

**Example 1:**

![](../java/images/lc_3047_find_the_largest_area_of_square_inside_two_rectangles_img1.png)

**Input:** bottomLeft = [[1,1],[2,2],[3,1]], topRight = [[3,3],[4,4],[6,6]]

**Output:** 1

**Explanation:**

A square with side length 1 can fit inside either the intersecting region of rectangles 0 and 1 or the intersecting region of rectangles 1 and 2. Hence the maximum area is 1. It can be shown that a square with a greater side length can not fit inside any intersecting region of two rectangles.

**Example 2:**

![](../java/images/lc_3047_find_the_largest_area_of_square_inside_two_rectangles_img2.png)

**Input:** bottomLeft = [[1,1],[1,3],[1,5]], topRight = [[5,5],[5,7],[5,9]]

**Output:** 4

**Explanation:**

A square with side length 2 can fit inside either the intersecting region of rectangles 0 and 1 or the intersecting region of rectangles 1 and 2. Hence the maximum area is `2 * 2 = 4`. It can be shown that a square with a greater side length can not fit inside any intersecting region of two rectangles.

**Example 3:**

` ![](../java/images/lc_3047_find_the_largest_area_of_square_inside_two_rectangles_img3.png) `

**Input:** bottomLeft = [[1,1],[2,2],[1,2]], topRight = [[3,3],[4,4],[3,4]]

**Output:** 1

**Explanation:**

A square with side length 1 can fit inside the intersecting region of any two rectangles. Also, no larger square can, so the maximum area is 1. Note that the region can be formed by the intersection of more than 2 rectangles.

**Example 4:**

` ![](../java/images/lc_3047_find_the_largest_area_of_square_inside_two_rectangles_img4.png) `

**Input:** bottomLeft = [[1,1],[3,3],[3,1]], topRight = [[2,2],[4,4],[4,2]]

**Output:** 0

**Explanation:**

No pair of rectangles intersect, hence, the answer is 0.

**Constraints:**

  * `n == bottomLeft.length == topRight.length`
  * `2 <= n <= 10^3`
  * `bottomLeft[i].length == topRight[i].length == 2`
  * `1 <= bottomLeft[i][0], bottomLeft[i][1] <= 10^7`
  * `1 <= topRight[i][0], topRight[i][1] <= 10^7`
  * `bottomLeft[i][0] < topRight[i][0]`
  * `bottomLeft[i][1] < topRight[i][1]`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3047_find_the_largest_area_of_square_inside_two_rectangles/Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach1_test.py) · [`Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3047_find_the_largest_area_of_square_inside_two_rectangles/Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach2_test.py) · [`Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3047_find_the_largest_area_of_square_inside_two_rectangles/Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach1.py`](./Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach1.py)

```python
class Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach1:
    def largestSquareArea(
        self, bottomLeft: List[List[int]], topRight: List[List[int]]
    ) -> int:
        max_size = 0

        for (bottom_left_i, top_right_i), (
            bottom_left_j,
            top_right_j,
        ) in combinations(zip(bottomLeft, topRight), 2):
            w = min(top_right_i[0], top_right_j[0]) - max(
                bottom_left_i[0], bottom_left_j[0]
            )
            h = min(top_right_i[1], top_right_j[1]) - max(
                bottom_left_i[1], bottom_left_j[1]
            )

            max_size = max(max_size, min(w, h))

        return max_size * max_size
```

### 🐍 Python 2: Python 3 || 8 lines,  iteration || T/S: 98% / 22% — [`Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach2.py`](./Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach2.py)

#### 📝 Explanation

[https://leetcode.com/problems/find-the-largest-area-of-square-inside-two-rectangles/submissions/1887277730/](https://leetcode.com/problems/find-the-largest-area-of-square-inside-two-rectangles/submissions/1887277730/)

I could be wrong, but I think that time complexity is *O*(*N*^2) and space complexity is *O*(*N*^2), in which *N* ~ `len(bottomleft)`.

_Explanation source: [original post](https://leetcode.com/problems/find-the-largest-area-of-square-inside-two-rectangles/solutions/4779237/)_

```python
class Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach2:
    def largestSquareArea(self, bottomLeft: List[List[int]], 
              topRight  : List[List[int]], res = 0) -> int:

        arr = list(zip(bottomLeft,topRight))

        for (((xb1, yb1), (xt1, yt1)), 
             ((xb2, yb2), (xt2, yt2))) in combinations(arr, 2):

            if all((xb1 < xt2, xb2 < xt1, 
                    yb1 < yt2, yb2 < yt1)):

                xSide = min(xt1, xt2) - max(xb1, xb2)
                ySide = min(yt1, yt2) - max(yb1, yb2)

                res = max(res, min(xSide, ySide))

        return res*res
```

### 🐍 Python 3: ✅ Two Simple Lines of Code — [`Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach3.py`](./Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach3.py)

#### 📝 Explanation

(Disclaimer: it is not an example to follow in a real project - it is written for fun and training)

_Explanation source: [original post](https://leetcode.com/problems/find-the-largest-area-of-square-inside-two-rectangles/solutions/7496538/)_

```python
class Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach3:
    def largestSquareArea(self, a: List[List[int]], b: List[List[int]]) -> int:
        return max(0,max(min(min(x2,i2)-max(x1,i1),min(y2,j2)-max(y1,j1))
            for ((x1,y1),(x2,y2)),((i1,j1),(i2,j2)) in combinations(zip(a,b),2)))**2
```
