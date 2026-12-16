[← Back to Binary Search](../../README.md)

# 🧩 #1739 — Building Boxes (Python)

## 📖 Problem Statement

You have a cubic storeroom where the width, length, and height of the room are all equal to `n` units. You are asked to place `n` boxes in this room where each box is a cube of unit side length. There are however some rules to placing the boxes:

  * You can place the boxes anywhere on the floor.
  * If box `x` is placed on top of the box `y`, then each side of the four vertical sides of the box `y` **must** either be adjacent to another box or to a wall.



Given an integer `n`, return _the**minimum** possible number of boxes touching the floor._

**Example 1:**

![](../java/images/lc_1739_building_boxes_img1.png)
    
    
    **Input:** n = 3
    **Output:** 3
    **Explanation:** The figure above is for the placement of the three boxes.
    These boxes are placed in the corner of the room, where the corner is on the left side.
    

**Example 2:**

![](../java/images/lc_1739_building_boxes_img2.png)
    
    
    **Input:** n = 4
    **Output:** 3
    **Explanation:** The figure above is for the placement of the four boxes.
    These boxes are placed in the corner of the room, where the corner is on the left side.
    

**Example 3:**

![](../java/images/lc_1739_building_boxes_img3.png)
    
    
    **Input:** n = 10
    **Output:** 6
    **Explanation:** The figure above is for the placement of the ten boxes.
    These boxes are placed in the corner of the room, where the corner is on the back side.

**Constraints:**

  * `1 <= n <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1739_BuildingBoxes_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1739_building_boxes/Solution1739_BuildingBoxes_Approach1_test.py) · [`Solution1739_BuildingBoxes_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1739_building_boxes/Solution1739_BuildingBoxes_Approach2_test.py)

### 🐍 Python 1: Building Boxes — Mathematical Simulation & Greedy Layer Construction Optimization. — [`Solution1739_BuildingBoxes_Approach1.py`](./Solution1739_BuildingBoxes_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/building-boxes/solutions/8132743/)_

```python
class Solution1739_BuildingBoxes_Approach1:
    def minimumBoxes(self, n: int) -> int:
        x = int((6*n)**(1/3))
        if x*(x+1)*(x+2) > 6*n: x -= 1

        ans = x*(x+1)//2
        n -= x*(x+1)*(x+2)//6
        k = 1
        while n > 0: 
            ans += 1
            n -= k
            k += 1
        return ans
```

### 🐍 Python 2: 1739. Building Boxes — [`Solution1739_BuildingBoxes_Approach2.py`](./Solution1739_BuildingBoxes_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/building-boxes/solutions/6281671/)_

```python
class Solution1739_BuildingBoxes_Approach2:
    def minimumBoxes(self, n: int) -> int:
        height = 0
        while n > 0:
            height += 1
            n -= (height * (height + 1)) // 2

        decrease = 0
        while n < 0:
            decrease += 1
            n += height - decrease + 1

        if n > 0:
            decrease -= 1

        return (height * (height + 1)) // 2 - decrease
```
