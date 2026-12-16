[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1401 — Circle and Rectangle Overlapping (Python)

## 📖 Problem Statement

You are given a circle represented by its radius `radius` and center coordinates `(xCenter, yCenter)`. You are also given an axis-aligned rectangle represented by `(x1, y1, x2, y2)`, where `(x1, y1)` is the bottom-left corner and `(x2, y2)` is the top-right corner of the rectangle.

Return `true` if the circle and rectangle overlap; otherwise, return `false`.

Two shapes overlap if they share at least one point. Points on the boundaries are included, so touching at a single point also counts as overlapping.

**Example 1:**

![](../java/images/lc_1401_circle_and_rectangle_overlapping_img1.png)

**Input:** radius = 1, xCenter = 0, yCenter = 0, x1 = 1, y1 = -1, x2 = 3, y2 = 1

**Output:** true

**Explanation:**

  * The circle is centered at `(0, 0)` with radius `1`, and the rectangle extends from `(1, -1)` to `(3, 1)`.
  * The circle and rectangle touch at the point `(1, 0)`, which lies on the circle's boundary and the rectangle's left edge.
  * Since they share at least one point, they overlap. Therefore, return `true`.



**Example 2:**

**Input:** radius = 1, xCenter = 1, yCenter = 1, x1 = 1, y1 = -3, x2 = 2, y2 = -1

**Output:** false

**Explanation:**

  * The circle is centered at `(1, 1)` with radius `1`, while the rectangle extends from `(1, -3)` to `(2, -1)`.
  * The closest point on the rectangle to the circle's center is `(1, -1)`. The distance between these points is `2`, which is greater than the circle's radius of `1`.
  * Since the circle cannot reach the rectangle, they do not overlap. Therefore, return `false`.



**Example 3:**

![](../java/images/lc_1401_circle_and_rectangle_overlapping_img2.png)

**Input:** radius = 1, xCenter = 0, yCenter = 0, x1 = -1, y1 = 0, x2 = 0, y2 = 1

**Output:** true

**Explanation:**

  * The circle is centered at `(0, 0)` with radius `1`, and the rectangle extends from `(-1, 0)` to `(0, 1)`.
  * The point `(0, 0)` is both the center of the circle and the bottom-right corner of the rectangle.
  * Since this point belongs to both shapes, they overlap. Therefore, return `true`.



**Constraints:**

  * `1 <= radius <= 2000`
  * `-10^4 <= xCenter, yCenter <= 10^4`
  * `-10^4 <= x1 < x2 <= 10^4`
  * `-10^4 <= y1 < y2 <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1401_CircleAndRectangleOverlapping_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1401_circle_and_rectangle_overlapping/Solution1401_CircleAndRectangleOverlapping_Approach1_test.py) · [`Solution1401_CircleAndRectangleOverlapping_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1401_circle_and_rectangle_overlapping/Solution1401_CircleAndRectangleOverlapping_Approach2_test.py) · [`Solution1401_CircleAndRectangleOverlapping_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1401_circle_and_rectangle_overlapping/Solution1401_CircleAndRectangleOverlapping_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1401_CircleAndRectangleOverlapping_Approach1.py`](./Solution1401_CircleAndRectangleOverlapping_Approach1.py)

```python
class Solution1401_CircleAndRectangleOverlapping_Approach1:
    def checkOverlap(
        self,
        radius: int,
        xCenter: int,
        yCenter: int,
        x1: int,
        y1: int,
        x2: int,
        y2: int,
    ) -> bool:

        def distance(ux, uy, vx, vy):
            return (ux - vx) ** 2 + (uy - vy) ** 2

        """
        The center of the circle is inside the rectangle
        """
        if x1 <= xCenter <= x2 and y1 <= yCenter <= y2:
            return True

        """
        The center of the circle is above the rectangle
        """
        if x1 <= xCenter <= x2 and y2 <= yCenter <= y2 + radius:
            return True

        """
        The center of the circle is below the rectangle
        """
        if x1 <= xCenter <= x2 and y1 - radius <= yCenter <= y1:
            return True

        """
        The center of the circle is to the left of the rectangle
        """
        if x1 - radius <= xCenter <= x1 and y1 <= yCenter <= y2:
            return True

        """
        The center of the circle is to the right of the rectangle
        """
        if x2 <= xCenter <= x2 + radius and y1 <= yCenter <= y2:
            return True

        """
        The upper-left corner of the rectangle
        """
        if distance(xCenter, yCenter, x1, y2) <= radius**2:
            return True

        """
        The lower-left corner of the rectangle
        """
        if distance(xCenter, yCenter, x1, y1) <= radius**2:
            return True

        """
        The upper-right corner of the rectangle
        """
        if distance(xCenter, yCenter, x2, y2) <= radius**2:
            return True

        """
        The lower-right corner of the rectangle
        """
        if distance(xCenter, yCenter, x2, y1) <= radius**2:
            return True

        """
        No intersection
        """
        return False
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1401_CircleAndRectangleOverlapping_Approach2.py`](./Solution1401_CircleAndRectangleOverlapping_Approach2.py)

```python
class Solution1401_CircleAndRectangleOverlapping_Approach2:
    def checkOverlap(
        self,
        radius: int,
        xCenter: int,
        yCenter: int,
        x1: int,
        y1: int,
        x2: int,
        y2: int,
    ) -> bool:
        dist = 0
        if xCenter < x1 or xCenter > x2:
            dist += min((x1 - xCenter) ** 2, (x2 - xCenter) ** 2)
        if yCenter < y1 or yCenter > y2:
            dist += min((y1 - yCenter) ** 2, (y2 - yCenter) ** 2)
        return dist <= radius**2
```

### 🐍 Python 3: ᯓ★ 100% Beats ⚡︎ O(1) • Hate Geometry? Just Find the Closest Point with Diagram! ✈︎ — [`Solution1401_CircleAndRectangleOverlapping_Approach3.py`](./Solution1401_CircleAndRectangleOverlapping_Approach3.py)

#### 📝 Explanation

**[ᯓ★ Jump To Code!](#code)**

**⧉ Intuition**

We have a **circle** and a **rectangle**, and we need to know whether they overlap.

Instead of checking infinitely many points, find just one: the **closest point of the rectangle to the circle's center**.

If that single closest point lies inside the circle, the two shapes overlap. If even the *closest* point is too far away, nothing else can be closer so they don't.

**⧉ Approach With Visualization!**

*The steps below follow the code from top to bottom.*

**Step 1 : Clamp `x` Into the Rectangle's Range**

The rectangle spans `x1 → x2` horizontally. We want the x-coordinate nearest to `xCenter`, but it must stay within that range  this is called **clamping**.

**Case A : center is inside the range:** the closest x is the center's own x.

**Case B : center is to the left:** the closest x is the left edge.

**Case C : center is to the right:** the closest x is the right edge.

**Step 2 : Clamp `y` the Same Way**

Identical logic on the vertical axis:

After both clamps, `(closestX, closestY)` is the point in or on the rectangle nearest to the circle's center.

**Step 3 : Measure the Distance (Squared)**

We never need the real distance  comparing **squared** distances avoids `sqrt` entirely and keeps everything in integers:

**Step 4 : Compare Against the Radius**

The closest point is inside or on the circle exactly when:

**Overlap:**

**No overlap:**

**ᯓ★ Complexity**

**Time complexity:**

**Space complexity:**

---

***If you found this article helpful!***

***follow for more HighQuality articles!***

_Explanation source: [original post](https://leetcode.com/problems/circle-and-rectangle-overlapping/solutions/8528848/)_

```python
class Solution1401_CircleAndRectangleOverlapping_Approach3:
    def checkOverlap(self, radius, xCenter, yCenter, x1, y1, x2, y2):

        # Find the closest point of rectangle to circle center
        closestX = max(x1, min(xCenter, x2))
        closestY = max(y1, min(yCenter, y2))

        # Calculate squared distance
        dx = xCenter - closestX
        dy = yCenter - closestY

        # Check if closest point is inside/on circle
        return dx * dx + dy * dy <= radius * radius
```
