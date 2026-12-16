[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #149 — Max Points on a Line (Python)

## 📖 Problem Statement

Given an array of `points` where `points[i] = [x_i, y_i]` represents a point on the **X-Y** plane, return _the maximum number of points that lie on the same straight line_.

**Example 1:**

![](../java/images/lc_0149_max_points_on_a_line_img1.jpg)
    
    
    **Input:** points = [[1,1],[2,2],[3,3]]
    **Output:** 3
    

**Example 2:**

![](../java/images/lc_0149_max_points_on_a_line_img2.jpg)
    
    
    **Input:** points = [[1,1],[3,2],[5,3],[4,1],[2,3],[1,4]]
    **Output:** 4
    

**Constraints:**

  * `1 <= points.length <= 300`
  * `points[i].length == 2`
  * `-10^4 <= x_i, y_i <= 10^4`
  * All the `points` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0149_MaxPointsOnALine_test.py`](../../../../../../test/python/math_bits/lc_0149_max_points_on_a_line/Solution0149_MaxPointsOnALine_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0149_MaxPointsOnALine.py`](./Solution0149_MaxPointsOnALine.py)

```python
class Solution0149_MaxPointsOnALine:
    def maxPoints(self, points: List[List[int]]) -> int:
        # 1. For each pt determine if it lies on the longest line
        # 2. Count all pts with same slope
        # 3. Update result with max

        res = 1
        for i in range(len(points)):
            p1 = points[i]
            count = collections.defaultdict(int)
            for j in range(i + 1, len(points)):
                p2 = points[j]
                if p2[0] == p1[0]:
                    slope = float("inf")
                else:
                    slope = (p2[1] - p1[1]) / (p2[0] - p1[0])
                count[slope] += 1
                res = max(res, count[slope] + 1)
        return res
```
