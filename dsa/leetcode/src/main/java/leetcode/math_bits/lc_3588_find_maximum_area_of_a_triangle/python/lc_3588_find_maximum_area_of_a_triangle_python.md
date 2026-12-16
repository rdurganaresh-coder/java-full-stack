[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3588 — Find Maximum Area of a Triangle (Python)

## 📖 Problem Statement

You are given a 2D array `coords` of size `n x 2`, representing the coordinates of `n` points in an infinite Cartesian plane.

Find **twice** the **maximum** area of a triangle with its corners at _any_ three elements from `coords`, such that at least one side of this triangle is **parallel** to the x-axis or y-axis. Formally, if the maximum area of such a triangle is `A`, return `2 * A`.

If no such triangle exists, return -1.

**Note** that a triangle _cannot_ have zero area.

**Example 1:**

**Input:** coords = [[1,1],[1,2],[3,2],[3,3]]

**Output:** 2

**Explanation:**

![](../java/images/lc_3588_find_maximum_area_of_a_triangle_img1.png)

The triangle shown in the image has a base 1 and height 2. Hence its area is `1/2 * base * height = 1`.

**Example 2:**

**Input:** coords = [[1,1],[2,2],[3,3]]

**Output:** -1

**Explanation:**

The only possible triangle has corners `(1, 1)`, `(2, 2)`, and `(3, 3)`. None of its sides are parallel to the x-axis or the y-axis.

**Constraints:**

  * `1 <= n == coords.length <= 10^5`
  * `1 <= coords[i][0], coords[i][1] <= 10^6`
  * All `coords[i]` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3588_FindMaximumAreaOfATriangle_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3588_find_maximum_area_of_a_triangle/Solution3588_FindMaximumAreaOfATriangle_Approach1_test.py) · [`Solution3588_FindMaximumAreaOfATriangle_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3588_find_maximum_area_of_a_triangle/Solution3588_FindMaximumAreaOfATriangle_Approach2_test.py) · [`Solution3588_FindMaximumAreaOfATriangle_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3588_find_maximum_area_of_a_triangle/Solution3588_FindMaximumAreaOfATriangle_Approach3_test.py)

### 🐍 Python 1: Simple Geometry + Hash Map Solution for Max Triangle Area — [`Solution3588_FindMaximumAreaOfATriangle_Approach1.py`](./Solution3588_FindMaximumAreaOfATriangle_Approach1.py)

#### 📝 Explanation

**Intuition**

We are given a list of coordinates and asked to find the largest triangle (in terms of 2 × area) such that **at least one side is parallel to the x-axis or y-axis**.

Our first thought is:
- If two points share the same x or y coordinate, they form a **base or height** of a triangle that is axis-aligned.
- To complete the triangle, we need a third point that connects horizontally or vertically to one of those two points.

We can optimize this by only considering the **first and last points** (in sorted order) on the same x or y line to maximize potential base/height.

**Area Formula for Three Points**

To compute the area of a triangle given three points (x1, y1), (x2, y2), (x3, y3), we use the **shoelace formula**:

Area = 1/2 * |x1*(y2 - y3) + x2*(y3 - y1) + x3*(y1 - y2)|

In the code, we skip the division by 2 because the problem asks for **twice the area**.

**Approach**

1. Group all points by x-coordinate and by y-coordinate using a dictionary.
2. For each group (having ≥2 points), pick:
   - The lowest and highest y values for a given x (vertical alignment).
   - The lowest and highest x values for a given y (horizontal alignment).
3. Try combining these vertical or horizontal pairs with the farthest x or y coordinates from other groups to form valid triangles.
4. Use the **shoelace formula** (based on 3 points) to calculate the area.
5. Keep track of the maximum non-zero area encountered.
6. If no valid triangle is found, return -1.

**Complexity**

- Time complexity:
  $$O(n \log n)$$
  for sorting coordinates and group key processing.

- Space complexity:
  $$O(n)$$
  for storing grouped x and y mappings using dictionaries.

_Explanation source: [original post](https://leetcode.com/problems/find-maximum-area-of-a-triangle/solutions/6869659/)_

```python
class Solution3588_FindMaximumAreaOfATriangle_Approach1:
    def maxArea(self, coords):
        coords.sort()
        from collections import defaultdict

        def area(p1, p2, p3):
            x1, y1 = p1
            x2, y2 = p2
            x3, y3 = p3
            return abs(x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2))

        d = defaultdict(list)
        for x, y in coords:
            d[x].append(y)
        key = sorted(d.keys())
        max_value = float('-inf')

        for i in key:
            if len(d[i]) >= 2:
                d[i].sort()
                a1 = area([i, d[i][0]], [i, d[i][-1]], [key[-1], d[key[-1]][-1]])
                if a1 > 0:
                    max_value = max(max_value, a1)
                if i != key[0]:
                    a2 = area([i, d[i][0]], [i, d[i][-1]], [key[0], d[key[0]][0]])
                    if a2 > 0:
                        max_value = max(max_value, a2)

        dy = defaultdict(list)
        for x, y in coords:
            dy[y].append(x)
        key_y = sorted(dy.keys())

        for j in key_y:
            if len(dy[j]) >= 2:
                dy[j].sort()
                if j != key_y[-1]:
                    a3 = area([dy[j][0], j], [dy[j][-1], j], [dy[key_y[-1]][-1], key_y[-1]])
                    if a3 > 0:
                        max_value = max(max_value, a3)
                if j != key_y[0]:
                    a4 = area([dy[j][0], j], [dy[j][-1], j], [dy[key_y[0]][0], key_y[0]])
                    if a4 > 0:
                        max_value = max(max_value, a4)
        return max_value if max_value != float('-inf') else -1
```

### 🐍 Python 2: Python O(n) solution, simple concept of dictionaries — [`Solution3588_FindMaximumAreaOfATriangle_Approach2.py`](./Solution3588_FindMaximumAreaOfATriangle_Approach2.py)

#### 📝 Explanation

By using hashmaps, we can store the minimum and maximum values of coordinates in each case for y and x.

`count_x` for the number of coordinates having the same `x` values and `count_y` for the number of coordinates having the same `y` values.

`max_x_same_y` and `min_x_same_y` for the maximum and minimum `x` values for the coordinates with the same `y` value. Similarly, `max_y_same_x` and `min_y_same_x` for the maximum and minimum `y` values for the coordinates with the same `x` value.

`min_x` and `max_x` are the overall minimum and maximum values of `x` coordiantes. `min_y` and `max_y` are the overall minimum and maximum values of `y` coordiantes.

Now, all we need to do is, lineraly go through each coordinate in the given array of `coords` and update each of the above values or dictionaries. In the end, we consider both cases of taking same x and same y. In the case of same x, i.e. parallel to y axis, the maximum area would be
 `(max_y_same_x[i] - min_y_same_x[i]) * max(i-min_x, max_x-i)`
and in case of same y, i.e parallel to x axis, the maximum area would be
`(max_x_same_y[i] - min_x_same_y[i]) * max(i-min_y, max_y-i))`

We keep updating area to it's maximum version in each iteration of both the cases, and return -1 if it is still 0.

_Explanation source: [original post](https://leetcode.com/problems/find-maximum-area-of-a-triangle/solutions/6869893/)_

```python
class Solution3588_FindMaximumAreaOfATriangle_Approach2:
    def maxArea(self, coords: List[List[int]]) -> int:
        count_x,count_y = {},{}
        max_x_same_y, min_x_same_y = {}, {}
        max_y_same_x, min_y_same_x = {}, {}
        min_x, min_y = float('inf'), float('inf')
        max_x, max_y = -float('inf'), -float('inf')
        area = 0

        for i in coords:
            min_x = min(min_x, i[0])
            max_x = max(max_x, i[0])
            min_y = min(min_y, i[1])
            max_y = max(max_y, i[1])

            if i[0] in count_x:
                max_y_same_x[i[0]] = max(i[1],max_y_same_x[i[0]])
                min_y_same_x[i[0]] = min(i[1],min_y_same_x[i[0]])
                count_x[i[0]] += 1
            else:
                max_y_same_x[i[0]] = i[1]
                min_y_same_x[i[0]] = i[1]
                count_x[i[0]] = 1

            if i[1] in count_y:
                max_x_same_y[i[1]] = max(i[0],max_x_same_y[i[1]])
                min_x_same_y[i[1]] = min(i[0],min_x_same_y[i[1]])
                count_y[i[1]] += 1
            else:
                max_x_same_y[i[1]] = i[0]
                min_x_same_y[i[1]] = i[0]
                count_y[i[1]] = 1

        for i in count_x:
            if count_x[i] >= 2:
                area = max(area, (max_y_same_x[i]-min_y_same_x[i])*max(i-min_x,max_x-i))

        for i in count_y:
            if count_y[i] >= 2:
                area = max(area, (max_x_same_y[i]-min_x_same_y[i])*max(i-min_y,max_y-i))

        return area if area>0 else -1
```

### 🐍 Python 3: Python, linear solution with explanation  — [`Solution3588_FindMaximumAreaOfATriangle_Approach3.py`](./Solution3588_FindMaximumAreaOfATriangle_Approach3.py)

#### 📝 Explanation

**Intuition**

Lets consider just one axis. For example `x` so for a triangle you need to have 2 points on the x axis. Once you know how to do it, you can do the same for `y`.

You need to points that share x axis. You can do this with dictionary which maps x to all y values so `int -> List[int]`. You also need to know the biggest and smallest position of `x`. Now later you iterate over all values of `x` inside of that dictionary. If you have more than 1 values `y`, you can take any two points there. But of course the best one would be to take points with the biggest distance. So `max(values_y) - min(values_y)`. Now that you fixed two points on `x` axis. You need to find third point which is the has the maximum differentce in `abs(x - point)`. This is why we needed to find `max_x` and `min_x`. You try both and check which distance is bigger.

Now you do the same thing for `y` axis. Of course you can notice that you do not necessarily need to store `int -> List[int]` in a dictionary (like I do in a code). You can just store max/min value there as well.

**Complexity**

- Time complexity: $O(n)$
- Space complexity: $O(n)$

_Explanation source: [original post](https://leetcode.com/problems/find-maximum-area-of-a-triangle/solutions/6968948/)_

```python
class Solution3588_FindMaximumAreaOfATriangle_Approach3:
  def maxArea(self, coords: List[List[int]]) -> int:
    x_data, y_data = defaultdict(list), defaultdict(list)
    x_max, y_max, x_min, y_min = 0, 0, float('inf'), float('inf')
    for x, y in coords:
      x_max, y_max = max(x, x_max), max(y, y_max)
      x_min, y_min = min(x, x_min), min(y, y_min)
      x_data[x].append(y)
      y_data[y].append(x)

    res = 0
    for x, ys in x_data.items():
      if len(ys) > 1:
        t = (max(ys) - min(ys)) * max(x_max - x, x - x_min)
        res = max(t, res)

    for y, xs in y_data.items():
      if len(xs) > 1:
        t = (max(xs) - min(xs)) * max(y_max - y, y - y_min)
        res = max(t, res)

    return res if res != 0 else -1
```
