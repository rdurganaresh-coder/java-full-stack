[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1453 — Maximum Number of Darts Inside of a Circular Dartboard (Python)

## 📖 Problem Statement

Alice is throwing `n` darts on a very large wall. You are given an array `darts` where `darts[i] = [x_i, y_i]` is the position of the `i^th` dart that Alice threw on the wall.

Bob knows the positions of the `n` darts on the wall. He wants to place a dartboard of radius `r` on the wall so that the maximum number of darts that Alice throws lie on the dartboard.

Given the integer `r`, return _the maximum number of darts that can lie on the dartboard_.

**Example 1:**

![](../java/images/lc_1453_maximum_number_of_darts_inside_of_a_circular_dartboard_img1.png)
    
    
    **Input:** darts = [[-2,0],[2,0],[0,2],[0,-2]], r = 2
    **Output:** 4
    **Explanation:** Circle dartboard with center in (0,0) and radius = 2 contain all points.
    

**Example 2:**

![](../java/images/lc_1453_maximum_number_of_darts_inside_of_a_circular_dartboard_img2.png)
    
    
    **Input:** darts = [[-3,0],[3,0],[2,6],[5,4],[0,9],[7,8]], r = 5
    **Output:** 5
    **Explanation:** Circle dartboard with center in (0,4) and radius = 5 contain all points except the point (7,8).
    

**Constraints:**

  * `1 <= darts.length <= 100`
  * `darts[i].length == 2`
  * `-10^4 <= x_i, y_i <= 10^4`
  * All the `darts` are unique
  * `1 <= r <= 5000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1453_maximum_number_of_darts_inside_of_a_circular_dartboard/Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach1_test.py) · [`Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1453_maximum_number_of_darts_inside_of_a_circular_dartboard/Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach2_test.py)

### 🐍 Python 1: Maximum Number of Darts Inside of a Circular Dartboard-Computational Geometry. — [`Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach1.py`](./Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-darts-inside-of-a-circular-dartboard/solutions/8044184/)_

```python
class Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach1:
    def numPoints(self, points: List[List[int]], r: int) -> int:
        ans = 1
        for x, y in points: 
            angles = []
            for x1, y1 in points: 
                if (x1 != x or y1 != y) and (d:=sqrt((x1-x)**2 + (y1-y)**2)) <= 2*r: 
                    angle = atan2(y1-y, x1-x)
                    delta = acos(d/(2*r))
                    angles.append((angle-delta, +1)) #entry
                    angles.append((angle+delta, -1)) #exit
            angles.sort(key=lambda x: (x[0], -x[1]))
            val = 1
            for _, entry in angles: 
                ans = max(ans, val := val+entry)
        return ans
```

### 🐍 Python 2: ✅ EASY || PYTHON || SOLUTION || Beginner Friendly🔥🔥🔥 — [`Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach2.py`](./Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach2.py)

```python
import math

class Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach2:
    def numPoints(self, darts: List[List[int]], r: int) -> int:
        def distance(p1, p2):
            return math.sqrt((p1[0] - p2[0]) ** 2 + (p1[1] - p2[1]) ** 2)

        def count_darts_in_circle(cx, cy):
            return sum(distance((cx, cy), (x, y)) <= r for x, y in darts)

        max_darts = 0
        n = len(darts)

        for i in range(n):
            for j in range(i + 1, n):
                p1, p2 = darts[i], darts[j]
                dist = distance(p1, p2)

                if dist > 2 * r:
                    continue

                mid_x = (p1[0] + p2[0]) / 2
                mid_y = (p1[1] + p2[1]) / 2

                half_dist = dist / 2
                h = math.sqrt(r**2 - half_dist**2)

                dx = p2[1] - p1[1]
                dy = p1[0] - p2[0]

                norm = math.sqrt(dx ** 2 + dy ** 2)
                dx /= norm
                dy /= norm

                cx1 = mid_x + h * dx
                cy1 = mid_y + h * dy
                cx2 = mid_x - h * dx
                cy2 = mid_y - h * dy

                max_darts = max(max_darts, count_darts_in_circle(cx1, cy1))
                max_darts = max(max_darts, count_darts_in_circle(cx2, cy2))

        for p in darts:
            max_darts = max(max_darts, count_darts_in_circle(p[0], p[1]))

        return max_darts
```
