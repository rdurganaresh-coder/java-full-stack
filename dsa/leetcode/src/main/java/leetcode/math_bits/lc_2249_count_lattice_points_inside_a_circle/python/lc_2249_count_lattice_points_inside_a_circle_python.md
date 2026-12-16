[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2249 — Count Lattice Points Inside a Circle (Python)

## 📖 Problem Statement

Given a 2D integer array `circles` where `circles[i] = [x_i, y_i, r_i]` represents the center `(x_i, y_i)` and radius `r_i` of the `i^th` circle drawn on a grid, return _the**number of lattice points** __that are present inside**at least one** circle_.

**Note:**

  * A **lattice point** is a point with integer coordinates.
  * Points that lie **on the circumference of a circle** are also considered to be inside it.



**Example 1:**

![](../java/images/lc_2249_count_lattice_points_inside_a_circle_img1.png)
    
    
    **Input:** circles = [[2,2,1]]
    **Output:** 5
    **Explanation:**
    The figure above shows the given circle.
    The lattice points present inside the circle are (1, 2), (2, 1), (2, 2), (2, 3), and (3, 2) and are shown in green.
    Other points such as (1, 1) and (1, 3), which are shown in red, are not considered inside the circle.
    Hence, the number of lattice points present inside at least one circle is 5.

**Example 2:**

![](../java/images/lc_2249_count_lattice_points_inside_a_circle_img2.png)
    
    
    **Input:** circles = [[2,2,2],[3,4,1]]
    **Output:** 16
    **Explanation:**
    The figure above shows the given circles.
    There are exactly 16 lattice points which are present inside at least one circle. 
    Some of them are (0, 2), (2, 0), (2, 4), (3, 2), and (4, 4).
    

**Constraints:**

  * `1 <= circles.length <= 200`
  * `circles[i].length == 3`
  * `1 <= x_i, y_i <= 100`
  * `1 <= r_i <= min(x_i, y_i)`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2249_CountLatticePointsInsideACircle_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2249_count_lattice_points_inside_a_circle/Solution2249_CountLatticePointsInsideACircle_Approach1_test.py) · [`Solution2249_CountLatticePointsInsideACircle_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2249_count_lattice_points_inside_a_circle/Solution2249_CountLatticePointsInsideACircle_Approach2_test.py)

### 🐍 Python 1: ✅ Don't Test Points, Paint Columns | One Bitset per Column | O(nR) | Beats 100% — [`Solution2249_CountLatticePointsInsideACircle_Approach1.py`](./Solution2249_CountLatticePointsInsideACircle_Approach1.py)

#### 📝 Explanation

**One Run per Column**

A circle covers one continious run of points in every column it touches. In the column  away from the center the run reaches  up and down from .

For the circle with center (2, 2) and :

So there is no need to test points. Each circle just marks its run in each of its columns.

**A Bitset per Column**

Keep one integer per column, where bit  means that the point is inside some circle. A run from  to  is  ones shifted up by , and marking it is one OR.

Column  for :

The answer is the number of set bits in all columns.

**Complexity**

Let $$n$$ be the number of circles and $$R$$ the largest radius.

**Time** $$O(nR)$$
Every circle updates $$2r + 1$$ columns, and an update is one shift and one OR on an integer of at most 201 bits.

**Space** $$O(X)$$
One integer for each of the $$X$$ columns that the circles touch, at most 201.

_Explanation source: [original post](https://leetcode.com/problems/count-lattice-points-inside-a-circle/solutions/8626777/)_

```python
class Solution2249_CountLatticePointsInsideACircle_Approach1:
    def countLatticePoints(self, circles: list[list[int]]) -> int:
        columns = defaultdict(int)  # columns[x]: bit y is set if (x, y) is inside some circle
        for cx, cy, r in set(map(tuple, circles)):
            for dx in range(-r, r + 1):
                h = isqrt(r * r - dx * dx)  # this column reaches from cy - h to cy + h
                columns[cx + dx] |= (2 << 2 * h) - 1 << cy - h
        return sum(map(int.bit_count, columns.values()))
```

### 🐍 Python 2: Most Optimal Solution (Runtime: 26ms | Beats 99.48%, Memory: 20.35MB | Beats 84.90%) — [`Solution2249_CountLatticePointsInsideACircle_Approach2.py`](./Solution2249_CountLatticePointsInsideACircle_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The brute-force approach has a complexity of $$O(nr^2)$$
For larger input sizes, we need a more efficient algorithm.

Instead of checking whether each point is a lattice point for every circle, we can store the range of x-coordinates for each horizontal line (y-line) that passes through a circle.

For example: consider a circle with center $$(x, y)$$ and radius $$r$$.
There will be $$2r + 1$$ horizontal lines passing through the circle (from
$$[y - r, y + r]$$).
For each line, we can compute and store the range of x-coordinates that lie on or inside the circle.

This way, we don’t need to repeatedly check whether a point lies inside the circle. Once we do this for all circles, we sort the x-ranges for each y-line and count the lattice points using a merge interval algorithm. Finally, we sum up the counts across all y-lines to get the answer.

**Approach**

<!-- Describe your approach to solving the problem. -->
First, we create a dictionary intervals to store x-ranges for each y-line that passes through any of the input circles.

For each circle, we iterate over the y-lines in the range $$[y− r, y + r]$$ and compute the corresponding x-range tuple, then store it in the intervals dictionary.

How do we calculate the x-range for each y-line?
By applying the Pythagorean theorem to find the horizontal distance $$dx$$ from the circle’s center.

For each key $$y$$ in the *intervals* dictionary, we will now have a list of tuples $$(x1, x2)$$. We apply the merge interval logic to compute the unique lattice points for that line.

Summing the unique lattice points across all y-lines gives the final answer.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
I believe it will be $$O(nrlog(nr))$$, where $$n$$ is the number of circles and $$r$$ is the maximum radius.

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
The space complexity should be $$O(nr)$$

_Explanation source: [original post](https://leetcode.com/problems/count-lattice-points-inside-a-circle/solutions/7183763/)_

```python
class Solution2249_CountLatticePointsInsideACircle_Approach2:
    def countLatticePoints(self, circles: List[List[int]]) -> int:
        intervals = defaultdict(list)
        for x, y, r in circles:
            for dy in range(-r, r + 1):
                dx = math.floor(math.sqrt(r * r - dy * dy))
                intervals[y + dy].append((x - dx, x + dx))

        ans = sum(self.countPoints(xpoints) for xpoints in intervals.values())

        return ans

    def countPoints(self, intervals: list[tuple[int, int]]) -> int:
        points = 0
        prv = -inf
        for s, e in sorted(intervals):
            if prv >= s:
                points += max(0, e - prv)
                prv = max(prv, e)
            else:
                points += e - s + 1
                prv = e

        return points
```
