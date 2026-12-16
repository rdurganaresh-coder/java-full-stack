[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1610 — Maximum Number of Visible Points (Python)

## 📖 Problem Statement

You are given an array `points`, an integer `angle`, and your `location`, where `location = [pos_x, pos_y]` and `points[i] = [x_i, y_i]` both denote **integral coordinates** on the X-Y plane.

Initially, you are facing directly east from your position. You **cannot move** from your position, but you can **rotate**. In other words, `pos_x` and `pos_y` cannot be changed. Your field of view in **degrees** is represented by `angle`, determining how wide you can see from any given view direction. Let `d` be the amount in degrees that you rotate counterclockwise. Then, your field of view is the **inclusive** range of angles `[d - angle/2, d + angle/2]`.

Your browser does not support the video tag or this video format.

You can **see** some set of points if, for each point, the **angle** formed by the point, your position, and the immediate east direction from your position is **in your field of view**.

There can be multiple points at one coordinate. There may be points at your location, and you can always see these points regardless of your rotation. Points do not obstruct your vision to other points.

Return _the maximum number of points you can see_.

**Example 1:**

![](../java/images/lc_1610_maximum_number_of_visible_points_img1.png)
    
    
    **Input:** points = [[2,1],[2,2],[3,3]], angle = 90, location = [1,1]
    **Output:** 3
    **Explanation:** The shaded region represents your field of view. All points can be made visible in your field of view, including [3,3] even though [2,2] is in front and in the same line of sight.
    

**Example 2:**
    
    
    **Input:** points = [[2,1],[2,2],[3,4],[1,1]], angle = 90, location = [1,1]
    **Output:** 4
    **Explanation:** All points can be made visible in your field of view, including the one at your location.
    

**Example 3:**

![](../java/images/lc_1610_maximum_number_of_visible_points_img2.png)
    
    
    **Input:** points = [[1,0],[2,1]], angle = 13, location = [1,1]
    **Output:** 1
    **Explanation:** You can only see one of the two points, as shown above.
    

**Constraints:**

  * `1 <= points.length <= 10^5`
  * `points[i].length == 2`
  * `location.length == 2`
  * `0 <= angle < 360`
  * `0 <= pos_x, pos_y, x_i, y_i <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1610_MaximumNumberOfVisiblePoints_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1610_maximum_number_of_visible_points/Solution1610_MaximumNumberOfVisiblePoints_Approach1_test.py) · [`Solution1610_MaximumNumberOfVisiblePoints_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1610_maximum_number_of_visible_points/Solution1610_MaximumNumberOfVisiblePoints_Approach2_test.py)

### 🐍 Python 1: Readable Solution, Well Documented Code - O(nlogn) — [`Solution1610_MaximumNumberOfVisiblePoints_Approach1.py`](./Solution1610_MaximumNumberOfVisiblePoints_Approach1.py)

#### 📝 Explanation

**Intuition**

This problem is quite difficult if you don't know geometry. I had to go back and read up on how to find the angle between two points, as well as consider conversions from radians to degrees. This isn't something I'd be expected to know for an interview, surely.

**Approach**

There are a few key steps to getting this problem completed. Note that I will be referring to the location coordinate as "you", as that makes the most sense when explaining.

1) Reduce every point to an angle relative to your coordiantes.
2) Sort the angles (most expensive operation in terms of time complexity).
3) Extend the angles array to include another revolution (+360).
4) Slide a window (size = angle) over this array of angles.
5) If this window is greater than the angle, we shift the window (by popping).
6) Keep track of a max # of points (length of window) as you go.
7) Return the max # of points + all points at your exact location.

Take a look at my comments if anything from this in unclear!

**Complexity**

- Time complexity: O(nlogn)

- Space complexity: O(n)

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-visible-points/solutions/7257180/)_

```python
class Solution1610_MaximumNumberOfVisiblePoints_Approach1:
    def visiblePoints(self, points: List[List[int]], angle: int, location: List[int]) -> int:
        Lx, Ly = location
        angles = []
        same = 0
        # populate the angles array with angles relative to our position
        for x, y in points:
            # my current location is the same as this point
            if Lx - x == 0 and Ly - y == 0:
                same += 1
                continue
            # atan2 gives you a result in radians - convert to degrees
            angle_radians = math.atan2(y-Ly, x-Lx)
            angle_degrees = math.degrees(angle_radians)
            # make sure the angle is positive
            if angle_degrees < 0:
                angle_degrees += 360
            # add this angle (in deegrees, >0)
            angles.append(angle_degrees)

        # case 1: no angles, meaning all points were at same location
        if not angles:
            return same

        # in order to do this with a sliding window, we must sort
        angles.sort()

        # extend the angles array to consider full circle (not arc)
        # this is to handle a special wrap around case
        extended = angles + [a + 360 for a in angles]

        window = deque()
        maxPoints = float('-inf')

        # go through angles with a sliding window approach
        for a in extended:
            window.append(a)
            # if the current window is wider than the angle, adjust
            while (window[-1] - window[0]) > angle:
                window.popleft()
            # at this point we have a valid window, calculate max
            maxPoints = max(maxPoints, len(window))

        # if this is true, we know the max window includes every point
        if maxPoints > len(angles):
            maxPoints = len(angles)

        return maxPoints + same
```

### 🐍 Python 2: Maximum Number of Visible Points. — [`Solution1610_MaximumNumberOfVisiblePoints_Approach2.py`](./Solution1610_MaximumNumberOfVisiblePoints_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-visible-points/solutions/8098322/)_

```python
import numpy as np

class Solution1610_MaximumNumberOfVisiblePoints_Approach2:
    def visiblePoints(self, points: List[List[int]], angle: int, location: List[int]) -> int:
        pts = np.array(points)
        loc = np.array(location)

        # 1. Vectorized Radial Projection
        # Translate points to origin (observer location)
        diff = pts - loc

        # Identify points at the same location (Singularities)
        is_same = np.all(diff == 0, axis=1)
        same_pos_count = np.sum(is_same)

        # Filter out singularities for angular calculation
        valid_diff = diff[~is_same]
        if valid_diff.size == 0:
            return int(same_pos_count)

        # 2. Coordinate Transformation (Atan2 SIMD)
        # Calculate degrees for all points in a single vectorized call
        angles = np.degrees(np.arctan2(valid_diff[:, 1], valid_diff[:, 0]))
        angles.sort()

        # 3. Manifold Linearization (Circular Wrap)
        # Duplicate the manifold to handle the 360° boundary
        full_manifold = np.concatenate([angles, angles + 360])

        # 4. Vectorized Sliding Window (The Search Partition)
        # For every starting angle, find the furthest 'right' index 
        # where angle_right <= angle_start + field_of_view
        n = len(angles)
        # searchsorted performs a vectorized binary search for every element
        right_indices = np.searchsorted(full_manifold, angles + angle, side='right')

        # Visibility counts = right_index - current_index
        left_indices = np.arange(n)
        max_visible = np.max(right_indices - left_indices)

        return int(max_visible + same_pos_count)
```
