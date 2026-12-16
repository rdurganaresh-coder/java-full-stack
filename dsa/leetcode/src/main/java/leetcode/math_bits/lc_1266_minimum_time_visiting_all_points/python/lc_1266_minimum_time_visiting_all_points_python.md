[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1266 — Minimum Time Visiting All Points (Python)

## 📖 Problem Statement

On a 2D plane, there are `n` points with integer coordinates `points[i] = [x_i, y_i]`. Return _the**minimum time** in seconds to visit all the points in the order given by _`points`.

You can move according to these rules:

  * In `1` second, you can either: 
    * move vertically by one unit,
    * move horizontally by one unit, or
    * move diagonally `sqrt(2)` units (in other words, move one unit vertically then one unit horizontally in `1` second).
  * You have to visit the points in the same order as they appear in the array.
  * You are allowed to pass through points that appear later in the order, but these do not count as visits.



**Example 1:**

![](../java/images/lc_1266_minimum_time_visiting_all_points_img1.png)
    
    
    **Input:** points = [[1,1],[3,4],[-1,0]]
    **Output:** 7
    **Explanation:** One optimal path is **[1,1]** -> [2,2] -> [3,3] -> **[3,4]** -> [2,3] -> [1,2] -> [0,1] -> **[-1,0]**   
    Time from [1,1] to [3,4] = 3 seconds 
    Time from [3,4] to [-1,0] = 4 seconds
    Total time = 7 seconds

**Example 2:**
    
    
    **Input:** points = [[3,2],[-2,2]]
    **Output:** 5
    

**Constraints:**

  * `points.length == n`
  * `1 <= n <= 100`
  * `points[i].length == 2`
  * `-1000 <= points[i][0], points[i][1] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1266_MinimumTimeVisitingAllPoints_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1266_minimum_time_visiting_all_points/Solution1266_MinimumTimeVisitingAllPoints_Approach1_test.py) · [`Solution1266_MinimumTimeVisitingAllPoints_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1266_minimum_time_visiting_all_points/Solution1266_MinimumTimeVisitingAllPoints_Approach2_test.py) · [`Solution1266_MinimumTimeVisitingAllPoints_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1266_minimum_time_visiting_all_points/Solution1266_MinimumTimeVisitingAllPoints_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1266_MinimumTimeVisitingAllPoints_Approach1.py`](./Solution1266_MinimumTimeVisitingAllPoints_Approach1.py)

```python
class Solution1266_MinimumTimeVisitingAllPoints_Approach1:
    def minTimeToVisitAllPoints(self, points: List[List[int]]) -> int:
        ans = 0
        for i in range(len(points) - 1):
            curr_x, curr_y = points[i]
            target_x, target_y = points[i + 1]
            ans += max(abs(target_x - curr_x), abs(target_y - curr_y))

        return ans
```

### 🐍 Python 2: Simple Graph Digram — [`Solution1266_MinimumTimeVisitingAllPoints_Approach2.py`](./Solution1266_MinimumTimeVisitingAllPoints_Approach2.py)

#### 📝 Explanation

**Intuition**

We are given a sequence of points on a 2D grid and must visit them **in order**.
At every second, we are allowed to move in **three possible ways**:

- One unit horizontally
- One unit vertically
- One unit diagonally (one horizontal + one vertical together)

The diagonal move is crucial because it allows us to reduce **both x and y distances at the same time**.
So the key question becomes:

> Given two points, how many seconds are *minimally required* to move from one to the next using these rules?

Instead of thinking in terms of directions or quadrants, we focus only on **how far apart the points are** along the x-axis and y-axis.

---

**Approach**

Consider two consecutive points:

(x1, y1) → (x2, y2)

Compute:
- `dx = |x2 - x1|`
- `dy = |y2 - y1|`

**Step 1: Use diagonal moves optimally**

A diagonal move reduces both `dx` and `dy` by `1` in **one second**.
So we should use diagonal moves as much as possible.

The maximum number of diagonal moves we can make is:

min(dx, dy)

After these diagonal moves:
- One direction becomes zero
- The other direction has remaining distance `|dx - dy|`

---

**Step 2: Finish remaining distance**

Once either x or y distance becomes zero, we can only move:
- Horizontally **or**
- Vertically

Each such move reduces the remaining distance by `1` and costs `1 second`.

---

**Step 3: Total time for one segment**

Putting it together:

time = diagonal_moves + remaining_moves
= min(dx, dy) + |dx - dy|
= max(dx, dy)

So the **minimum time to move between two points** is simply:

max(|x2 - x1|, |y2 - y1|)

---

**Step 4: Visit all points in order**

Since we must visit the points sequentially:
- Compute the required time for each consecutive pair
- Add all of them together

This guarantees the minimum total time.

---

**Complexity**

- **Time complexity:**
  O(n)
  We process each pair of consecutive points exactly once.

- **Space complexity:**
  O(1)
  Only a few variables are used regardless of input size.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-visiting-all-points/solutions/7487631/)_

```python
class Solution1266_MinimumTimeVisitingAllPoints_Approach2:
    def minTimeToVisitAllPoints(self, p: List[List[int]]) -> int:
        Ans = 0
        for i in range(1, len(p)):
            Ans += max(
                abs(p[i][0] - p[i - 1][0]),
                abs(p[i][1] - p[i - 1][1])
            )
        return Ans
```

### 🐍 Python 3: B K's Solution (Single Pass[O(n) Solution]🎯|| 100% Beats🚀|| All Languages😎) — [`Solution1266_MinimumTimeVisitingAllPoints_Approach3.py`](./Solution1266_MinimumTimeVisitingAllPoints_Approach3.py)

#### 📝 Explanation

**Intuition**

1. From one point to the next, we can move in **three ways**:

    * Horizontally (x changes)

    * Vertically (y changes)

    * Diagonally (both x and y change at the same time)

2. A **diagonal move** reduces both the x-distance and y-distance by 1 in a single second, making it the **most efficient move** whenever possible.

3. So, to go from point
    * (x1, y1) → (x2, y2):

    * We can use diagonal moves for min(|x2−x1|, |y2−y1|) seconds

    * The remaining distance (if any) must be covered using horizontal or vertical moves

4. The **minimum time required** is therefore determined by the **maximum of the two distances**.

**Approach**

1. Initialize a variable **ans** to store the total time.

2. Traverse through the points starting from the second point.

3. For each pair of consecutive points:

    * Compute the horizontal distance: **|x2 - x1|**

    * Compute the vertical distance: **|y2 - y1|**

4. Add **max(horizontal distance, vertical distance) to ans**.

5. Return the total accumulated time.

> This works because diagonal movement allows us to reduce both coordinates simultaneously, and once one coordinate aligns, the remaining distance must be covered straight.
**Note**

> **Number of diagonal moves = min(|x2 − x1|, |y2 − y1|)**

> **Total time required = max(|x2 − x1|, |y2 − y1|)**

This is because
* Move diagonally as much as possible because it is the fastest way.

* Diagonal movement stops when either x or y is aligned.

* The longer distance determines how long the entire journey takes.
**Virtual Example**

$$From (1,1) → (4,6)$$

> So, If it is not diagonal then you wanted to move either horizontally or vertically to cover the distance. So that it takes the maximum among the distances covered by x axis and y axis.
**Complexity**

- Time complexity:
**O(n)**

- Space complexity:
**O(1)**

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-visiting-all-points/solutions/7487513/)_

```python
class Solution1266_MinimumTimeVisitingAllPoints_Approach3(object):
    def minTimeToVisitAllPoints(self, points):
        ans = 0
        for i in range(1,len(points)):
            ans += max(abs(points[i][0] - points[i - 1][0]), abs(points[i][1] - points[i - 1][1]))
        return ans
```
