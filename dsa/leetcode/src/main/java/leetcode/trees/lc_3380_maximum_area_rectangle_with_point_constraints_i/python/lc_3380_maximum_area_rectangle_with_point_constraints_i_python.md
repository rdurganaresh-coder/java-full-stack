[← Back to Trees & Tries](../../README.md)

# 🧩 #3380 — Maximum Area Rectangle With Point Constraints I (Python)

## 📖 Problem Statement

You are given an array `points` where `points[i] = [x_i, y_i]` represents the coordinates of a point on an infinite plane.

Your task is to find the **maximum** area of a rectangle that:

  * Can be formed using **four** of these points as its corners.
  * Does **not** contain any other point inside or on its border.
  * Has its edges **parallel** to the axes.



Return the **maximum area** that you can obtain or -1 if no such rectangle is possible.

**Example 1:**

**Input:** points = [[1,1],[1,3],[3,1],[3,3]]

**Output:** 4

**Explanation:**

**![Example 1 diagram](../java/images/lc_3380_maximum_area_rectangle_with_point_constraints_i_img1.png)**

We can make a rectangle with these 4 points as corners and there is no other point that lies inside or on the border. Hence, the maximum possible area would be 4.

**Example 2:**

**Input:** points = [[1,1],[1,3],[3,1],[3,3],[2,2]]

**Output:****** -1

**Explanation:**

**![Example 2 diagram](../java/images/lc_3380_maximum_area_rectangle_with_point_constraints_i_img2.png)**

There is only one rectangle possible is with points `[1,1], [1,3], [3,1]` and `[3,3]` but `[2,2]` will always lie inside it. Hence, returning -1.

**Example 3:**

**Input:** points = [[1,1],[1,3],[3,1],[3,3],[1,2],[3,2]]

**Output:** 2

**Explanation:**

**![Example 3 diagram](../java/images/lc_3380_maximum_area_rectangle_with_point_constraints_i_img3.png)**

The maximum area rectangle is formed by the points `[1,3], [1,2], [3,2], [3,3]`, which has an area of 2. Additionally, the points `[1,1], [1,2], [3,1], [3,2]` also form a valid rectangle with the same area.

**Constraints:**

  * `1 <= points.length <= 10`
  * `points[i].length == 2`
  * `0 <= x_i, y_i <= 100`
  * All the given points are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3380_MaximumAreaRectangleWithPointConstraintsI_Approach1_test.py`](../../../../../../test/python/trees/lc_3380_maximum_area_rectangle_with_point_constraints_i/Solution3380_MaximumAreaRectangleWithPointConstraintsI_Approach1_test.py) · [`Solution3380_MaximumAreaRectangleWithPointConstraintsI_Approach2_test.py`](../../../../../../test/python/trees/lc_3380_maximum_area_rectangle_with_point_constraints_i/Solution3380_MaximumAreaRectangleWithPointConstraintsI_Approach2_test.py)

### 🐍 Python 1: python solns (1. hashset + brute force check pts inside rect 2. Sweep Line + BIT/Fenwick Tree — [`Solution3380_MaximumAreaRectangleWithPointConstraintsI_Approach1.py`](./Solution3380_MaximumAreaRectangleWithPointConstraintsI_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-i/solutions/8598320/)_

```python
class Solution3380_MaximumAreaRectangleWithPointConstraintsI_Approach1:
    def maxRectangleArea(self, points: List[List[int]]) -> int:
        res = -inf
        table = set((x, y) for x, y in points)

        for x1, y1 in points:
            for x2, y2 in points:
                if x1 < x2 and y1 < y2:
                    if (x1, y2) in table and (x2, y1) in table:
                        # found a rectangle
                        valid = True
                        # check if any point lies within rectangle
                        for point in table:
                            if point == (x1, y1) or point == (x2, y2) or point == (x1, y2) or point == (x2, y1):
                                continue

                            if x1 <= point[0] <= x2 and y1 <= point[1] <= y2:
                                valid = False
                                break
                        if valid:
                            res = max(res, (x2 - x1)*(y2 - y1))

        return res if res > -inf else -1
```

### 🐍 Python 2: [Python] Intuitive approach based on basic geometry — [`Solution3380_MaximumAreaRectangleWithPointConstraintsI_Approach2.py`](./Solution3380_MaximumAreaRectangleWithPointConstraintsI_Approach2.py)

#### 📝 Explanation

**Intuition**

We try every pair of points as a potential diagonal of an axis-aligned rectangle.

If two points can be opposite corners, we can directly determine the other two corners and check whether they exist using a hash set.

Once all four corners are confirmed, we verify that no other point lies inside or on the boundary of the rectangle.

If both conditions hold, we compute the area and update the maximum.

**Complexity Analysis**

Let n = number of points

- Sorting n points: O(n logn)

- Outer Double Loop w.r.t i, j = $$O(n^2)$$

- Set checks for missing corners

This is a set based lookup. It's O(1)

- Validation function: O(n)

**Total Time Complexity:**

Space Complexity = ?
Sorting is in-place in Python (Timsort)
Space Complexity = O(n) due to usage of set() of points

_Explanation source: [original post](https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-i/solutions/8258475/)_

```python
class Solution3380_MaximumAreaRectangleWithPointConstraintsI_Approach2:

    def is_valid_rectangle(self, points: list[list[int]], x1: int, y1: int, x2: int, y2: int) -> bool:

        corners: set[tuple[int, int]] = {(x1,y1),(x1,y2),(x2,y1),(x2,y2)}

        # check condition for every point
        for point in points:
            x = point[0]
            y = point[1]

            if (x,y) in corners:
                # we should skip points that are corners of rectangle. Validation shouldn't happen on corner points because we know they are part of rectangle. We want to make sure other points don't lie inside the rectangle or on the border of rectangle
                continue

            if x >= x1 and x <= x2 and y >= y1 and y <= y2:
                # validation condition for points that fall on the border or inside the rectangle
                return False

        return True

    def maxRectangleArea(self, points: List[List[int]]) -> int:
        if not points:
            return 0

        max_rectangle_area: int = -1 # keeping -1 and not 0 since if we cannot find a valid rectangle, we have to return -1 and not 0

        current_rectangle_area: int = 0

        n = len(points)

        # Sort by x-coordinate, then y-coordinate
        points.sort()

        # create a set of point tuples
        points_set: set[tuple[int, int]] = set()
        for point in points:
            points_set.add((point[0],point[1]))

        # consider ith point as bottom left point, and find rest of the 3 points to form a valid rectangle
        for i in range(n):
            # consider ith point as bottom left point
            x1 = points[i][0]
            y1 = points[i][1]

            # consider jth point to be top right point of rectangle
            for j in range(i+1, n):
                x2 = points[j][0]
                y2 = points[j][1]

                # top right point must be diagonal (not same row/col)
                if x1 == x2 or y1 == y2:
                    continue

                '''
                    Concept:
                        If we know bottom-left and top-right points of rectangle, we know all the 4 corner points

                        If bottom-left = (x1, y1)
                        and top-right = (x2, y2)

                        Then, bottom-right = (x2, y1) and top-left = (x1, y2)
                '''
                if (x2,y1) in points_set and (x1,y2) in points_set:
                    # We can make a rectangle whose edges are parallel to axes, but ensure no other points lie inside or on its order
                    if self.is_valid_rectangle(points, x1, y1, x2, y2):
                        current_rectangle_area = (x2-x1) * (y2-y1)
                        max_rectangle_area = max(max_rectangle_area, current_rectangle_area)

        return max_rectangle_area
```
