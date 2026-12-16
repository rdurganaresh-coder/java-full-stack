[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #223 — Rectangle Area (Python)

## 📖 Problem Statement

Given the coordinates of two **rectilinear** rectangles in a 2D plane, return _the total area covered by the two rectangles_.

The first rectangle is defined by its **bottom-left** corner `(ax1, ay1)` and its **top-right** corner `(ax2, ay2)`.

The second rectangle is defined by its **bottom-left** corner `(bx1, by1)` and its **top-right** corner `(bx2, by2)`.

**Example 1:**

![Rectangle Area](../java/images/lc_0223_rectangle_area_img1.png)
    
    
    **Input:** ax1 = -3, ay1 = 0, ax2 = 3, ay2 = 4, bx1 = 0, by1 = -1, bx2 = 9, by2 = 2
    **Output:** 45
    

**Example 2:**
    
    
    **Input:** ax1 = -2, ay1 = -2, ax2 = 2, ay2 = 2, bx1 = -2, by1 = -2, bx2 = 2, by2 = 2
    **Output:** 16
    

**Constraints:**

  * `-10^4 <= ax1 <= ax2 <= 10^4`
  * `-10^4 <= ay1 <= ay2 <= 10^4`
  * `-10^4 <= bx1 <= bx2 <= 10^4`
  * `-10^4 <= by1 <= by2 <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0223_RectangleArea_test.py`](../../../../../../test/python/math_bits/lc_0223_rectangle_area/Solution0223_RectangleArea_test.py)

### 🐍 Python 1: Python | C++ Geometry — [`Solution0223_RectangleArea.py`](./Solution0223_RectangleArea.py)

#### 📝 Explanation

**Complexity**

- Time complexity: O(1)

- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/rectangle-area/solutions/8640676/)_

```python
class Solution0223_RectangleArea:
    def computeArea(self, ax1: int, ay1: int, ax2: int, ay2: int, bx1: int, by1: int, bx2: int, by2: int) -> int:
        return (ax2 - ax1) * (ay2 - ay1) + (bx2 - bx1) * (by2 - by1) - (max(0, min(ax2, bx2) - max(ax1, bx1)) * max(0, min(ay2, by2) - max(ay1, by1)))
```
