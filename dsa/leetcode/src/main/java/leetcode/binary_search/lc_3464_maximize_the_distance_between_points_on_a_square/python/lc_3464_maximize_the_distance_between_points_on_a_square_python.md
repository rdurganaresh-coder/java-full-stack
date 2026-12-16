[← Back to Binary Search](../../README.md)

# 🧩 #3464 — Maximize the Distance Between Points on a Square (Python)

## 📖 Problem Statement

You are given an integer `side`, representing the edge length of a square with corners at `(0, 0)`, `(0, side)`, `(side, 0)`, and `(side, side)` on a Cartesian plane.

You are also given a **positive** integer `k` and a 2D integer array `points`, where `points[i] = [x_i, y_i]` represents the coordinate of a point lying on the **boundary** of the square.

You need to select `k` elements among `points` such that the **minimum** Manhattan distance between any two points is **maximized**.

Return the **maximum** possible **minimum** Manhattan distance between the selected `k` points.

The Manhattan Distance between two cells `(x_i, y_i)` and `(x_j, y_j)` is `|x_i - x_j| + |y_i - y_j|`.

**Example 1:**

**Input:** side = 2, points = [[0,2],[2,0],[2,2],[0,0]], k = 4

**Output:** 2

**Explanation:**

![](../java/images/lc_3464_maximize_the_distance_between_points_on_a_square_img1.png)

Select all four points.

**Example 2:**

**Input:** side = 2, points = [[0,0],[1,2],[2,0],[2,2],[2,1]], k = 4

**Output:** 1

**Explanation:**

![](../java/images/lc_3464_maximize_the_distance_between_points_on_a_square_img2.png)

Select the points `(0, 0)`, `(2, 0)`, `(2, 2)`, and `(2, 1)`.

**Example 3:**

**Input:** side = 2, points = [[0,0],[0,1],[0,2],[1,2],[2,0],[2,2],[2,1]], k = 5

**Output:** 1

**Explanation:**

![](../java/images/lc_3464_maximize_the_distance_between_points_on_a_square_img3.png)

Select the points `(0, 0)`, `(0, 1)`, `(0, 2)`, `(1, 2)`, and `(2, 2)`.

**Constraints:**

  * `1 <= side <= 10^9`
  * `4 <= points.length <= min(4 * side, 15 * 10^3)`
  * `points[i] == [x_i, y_i]`
  * The input is generated such that: 
    * `points[i]` lies on the boundary of the square.
    * All `points[i]` are **unique**.
  * `4 <= k <= min(25, points.length)`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach1_test.py`](../../../../../../test/python/binary_search/lc_3464_maximize_the_distance_between_points_on_a_square/Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach1_test.py) · [`Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach2_test.py`](../../../../../../test/python/binary_search/lc_3464_maximize_the_distance_between_points_on_a_square/Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach2_test.py) · [`Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach3_test.py`](../../../../../../test/python/binary_search/lc_3464_maximize_the_distance_between_points_on_a_square/Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach1.py`](./Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach1.py)

```python
class Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach1:
    def maxDistance(self, side: int, points: List[List[int]], k: int) -> int:
        arr = []

        for x, y in points:
            if x == 0:
                arr.append(y)
            elif y == side:
                arr.append(side + x)
            elif x == side:
                arr.append(side * 3 - y)
            else:
                arr.append(side * 4 - x)

        arr.sort()

        def check(limit: int) -> bool:
            perimeter = side * 4
            for start in arr:
                end = start + perimeter - limit
                cur = start
                for _ in range(k - 1):
                    idx = bisect_left(arr, cur + limit)
                    if idx == len(arr) or arr[idx] > end:
                        cur = -1
                        break
                    cur = arr[idx]
                if cur >= 0:
                    return True
            return False

        lo, hi = 1, side
        ans = 0

        while lo <= hi:
            mid = (lo + hi) // 2
            if check(mid):
                lo = mid + 1
                ans = mid
            else:
                hi = mid - 1

        return ans
```

### 🐍 Python 2: 100% - [Hard Problem with Easy Approach] 6 Languages | C++ | C | Python3 | Java | JS | TS  — [`Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach2.py`](./Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem involves determining the maximum possible distance between points, ensuring that a certain number of moves (k) is achieved. The main challenge is to ensure that the points are processed in such a way that the distance between them is maximized under the given constraints.

**Approach**

1. **Point Classification**: We first classify the points into four categories based on their positions relative to the four sides of a square (Left, Top, Right, and Bottom).

2. **Sorting Points**: The points are then sorted in a clockwise direction to allow for easier traversal and calculation of distances.

3. **Binary Search**: We use binary search to find the largest possible distance that allows at least `k` valid moves (determined by a check function).

4. **Checking Validity**: The check function validates if it's possible to achieve `k` valid moves with a given distance `m` by comparing the distance between points and checking if we can make enough moves to satisfy the condition.

5. **Updating Result**: During the binary search, the best result (maximum distance) is updated.

**Complexity**

- **Time complexity**:

    - Sorting the points takes \(O(n \log n)\), where \(n\) is the number of points.

    - The binary search takes \(O(\log(\text{side}))\), and for each binary search step, the check function processes all points, making the overall time complexity \(O(n \log n \log(\text{side}))\).

- **Space complexity**:

    - The space complexity is \(O(n)\) due to the storage of points and the deque for processing.

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-distance-between-points-on-a-square/solutions/8096047/)_

```python
class Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach2:
    def maxDistance(self, side: int, points: List[List[int]], k: int) -> int:
        res = []
        for x, y in points:
            if x == 0:
                res.append(y)
            elif y == side:
                res.append(side + x)
            elif x == side:
                res.append(side * 3 - y)
            else:
                res.append(side * 4 - x)
        res.sort()
        def check(n : int) -> bool:
            idx = [0] * k
            curr = res[0]
            for i in range(1, k):
                j = bisect_left(res, curr + n)
                if j == len(res):
                    return False
                idx[i] = j
                curr = res[j]
            if curr - res[0] <= side * 4 - n:
                return True

            for idx[0] in range(1, idx[1]):
                for j in range(1, k):
                    while res[idx[j]] < res[idx[j - 1]] + n:
                        idx[j] += 1
                        if idx[j] == len(res):
                            return False
                if res[idx[-1]] - res[idx[0]] <= side * 4 - n:
                    return True
            return False

        left, right = 1, side + 1
        while left + 1 < right:
            mid = (left + right) // 2
            if check(mid):
                left = mid
            else:
                right = mid
        return left
```

### 🐍 Python 3: Python3 ||  flatten and bisect_left || T/S: 88% / 99% — [`Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach3.py`](./Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach3.py)

#### 📝 Explanation

[https://leetcode.com/problems/maximize-the-distance-between-points-on-a-square/submissions/1557519983/](https://leetcode.com/problems/maximize-the-distance-between-points-on-a-square/submissions/1557519983/)

I could be wrong, but I think that time complexity is *O*(*N* ^2) and space complexity is *O*(*N*), in which *N* ~ `len(points)`.

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-distance-between-points-on-a-square/solutions/6475567/)_

```python
class Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach3:
    def maxDistance(self, side: int, points: List[List[int]], k: int) -> int:

        def flatten(p: list) -> int:            # flattens points to a 1D array
            x, y = p
            if y == 0   : return x              # bottom
            if x == side: return side + y       # right
            if y == side: return 3 * side  - x  # top
            if x == 0   : return 4 * side  - y  # left

        def notValid(mnDist: int) -> bool:      # finds whether dist fails
            for i, num in enumerate(arr):
                ptr, cnt = i, 1

                while cnt < k:
                    j = bisect_left(arr, arr[ptr] + mnDist)
                    if j == len(points): break

                    ptr = j
                    cnt += 1

                    if mnDist + arr[ptr] > num + 4 * side:
                        cnt = 0
                        break

                if cnt == k:
                    return False

            return True

        arr = sorted(map(flatten, points))
        firstFalse = bisect_left(range(0, side + 1), True, key = notValid)
        return firstFalse - 1           # the max min is one less than 
                                        # the min failure
```
