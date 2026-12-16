[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2943 — Maximize Area of Square Hole in Grid (Python)

## 📖 Problem Statement

You are given the two integers, `n` and `m` and two integer arrays, `hBars` and `vBars`. The grid has `n + 2` horizontal and `m + 2` vertical bars, creating 1 x 1 unit cells. The bars are indexed starting from `1`.

You can **remove** some of the bars in `hBars` from horizontal bars and some of the bars in `vBars` from vertical bars. Note that other bars are fixed and cannot be removed.

Return an integer denoting the **maximum area** of a _square-shaped_ hole in the grid, after removing some bars (possibly none).

**Example 1:**

![](../java/images/lc_2943_maximize_area_of_square_hole_in_grid_img1.png)

**Input:** n = 2, m = 1, hBars = [2,3], vBars = [2]

**Output:** 4

**Explanation:**

The left image shows the initial grid formed by the bars. The horizontal bars are `[1,2,3,4]`, and the vertical bars are `[1,2,3]`.

One way to get the maximum square-shaped hole is by removing horizontal bar 2 and vertical bar 2.

**Example 2:**

![](../java/images/lc_2943_maximize_area_of_square_hole_in_grid_img2.png)

**Input:** n = 1, m = 1, hBars = [2], vBars = [2]

**Output:** 4

**Explanation:**

To get the maximum square-shaped hole, we remove horizontal bar 2 and vertical bar 2.

**Example 3:**

![](../java/images/lc_2943_maximize_area_of_square_hole_in_grid_img3.png)

**Input:** n = 2, m = 3, hBars = [2,3], vBars = [2,4]

**Output:** 4

**Explanation:**

One way to get the maximum square-shaped hole is by removing horizontal bar 3, and vertical bar 4.

**Constraints:**

  * `1 <= n <= 10^9`
  * `1 <= m <= 10^9`
  * `1 <= hBars.length <= 100`
  * `2 <= hBars[i] <= n + 1`
  * `1 <= vBars.length <= 100`
  * `2 <= vBars[i] <= m + 1`
  * All values in `hBars` are distinct.
  * All values in `vBars` are distinct.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach1_test.py`](../../../../../../test/python/arrays/lc_2943_maximize_area_of_square_hole_in_grid/Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach1_test.py) · [`Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach2_test.py`](../../../../../../test/python/arrays/lc_2943_maximize_area_of_square_hole_in_grid/Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach2_test.py) · [`Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach3_test.py`](../../../../../../test/python/arrays/lc_2943_maximize_area_of_square_hole_in_grid/Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach1.py`](./Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach1.py)

```python
class Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach1:
    def maximizeSquareHoleArea(
        self, n: int, m: int, hBars: List[int], vBars: List[int]
    ) -> int:
        hBars.sort()
        vBars.sort()
        hmax, vmax = 1, 1
        hcur, vcur = 1, 1
        for i in range(1, len(hBars)):
            if hBars[i] == hBars[i - 1] + 1:
                hcur += 1
            else:
                hcur = 1
            hmax = max(hmax, hcur)
        for i in range(1, len(vBars)):
            if vBars[i] == vBars[i - 1] + 1:
                vcur += 1
            else:
                vcur = 1
            vmax = max(vmax, vcur)
        side = min(hmax, vmax) + 1
        return side * side
```

### 🐍 Python 2: B K's Solution (Happy Pongal Tamil Nanbargale❤️) — [`Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach2.py`](./Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach2.py)

#### 📝 Explanation

**Intuition**

Remove continuous bars to get maximum area.

**Approach**

1. Sort the arrays
2. See the maximum count of continuous numbers in both horizontal and vertical bars
3. Take the minimum count from both
4. We know that removing one bar make the size by 2 units
5. To get area square the count [Area of a square = side * side]

**Complexity**

- Time complexity:
**O(nlogn + mlogm)**

- Space complexity:
**O(1)**

_Explanation source: [original post](https://leetcode.com/problems/maximize-area-of-square-hole-in-grid/solutions/7495860/)_

```python
class Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach2:
    def maximizeSquareHoleArea(self, n: int, m: int, hBars: List[int], vBars: List[int]) -> int:
        def maxLen(Bars: List[int]):
            count,length = 2,2
            for i in range(1,len(Bars)):
                if Bars[i] - Bars[i-1] == 1: count += 1
                else: count = 2
                length = max(length, count)
            return length
        hBars.sort(), vBars.sort()
        side = min(maxLen(hBars), maxLen(vBars))
        return side * side
```

### 🐍 Python 3: ✅ Beats 100% | Simple Sort + Scan — [`Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach3.py`](./Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach3.py)

#### 📝 Explanation

**Intuition**

The problem asks for the maximum area of a square hole we can form by removing fences. A "hole" is created by the gap between the remaining fences.
To maximize the hole, we need to maximize the gap between fences. A gap is formed by consecutive removed fence positions.
If we have a sequence of $k$ consecutive fence bars (e.g., bars at positions 3, 4, 5), removing them creates a contiguous open space that spans $k+1$ units (from position 2 to 6). Therefore, the problem reduces to finding the longest sequence of consecutive integers in both the horizontal (hBars) and vertical (vBars) arrays. The largest square side we can form is limited by the shorter of the maximum contiguous gaps found in either direction.

**Approach**

1. **Sort the Inputs:** First, sort hBars and vBars. This allows us to easily check for consecutive positions in a single pass.
2. **Find Max Consecutive Horizontal Bars:** Iterate through the sorted hBars. Count how many bars appear consecutively (i.e., current == previous + 1). Keep track of the maximum count found (maxiH).
3. **Find Max Consecutive Vertical Bars:** Similarly, iterate through the sorted vBars to find the maximum count of consecutive bars (maxiV).
4. **Calculate Gap Sizes:** A sequence of $k$ consecutive bars results in a gap of size $k + 1$. Thus, the maximum vertical gap is maxiH + 1 and the maximum horizontal gap is maxiV + 1.
5. **Determine Square Side:** The side length of the largest possible square is the minimum of the two gap sizes: $\min(\text{maxiH} + 1, \text{maxiV} + 1)$.
6. **Return Area:** Return side * side.

**Complexity**

- Time complexity: $$O(H \log H + V \log V)$$
We sort both the hBars (length $H$) and vBars (length $V$) arrays. The subsequent linear scans take $O(H + V)$. Thus, the sorting step dominates the complexity.

- Space complexity: $$O(1)$$
The space complexity is $O(1)$ auxiliary space (ignoring the space required for sorting, which depends on the language implementation, typically $O(N)$ or $O(\log N)$). We only use a few variables to store counts and maximums.

_Explanation source: [original post](https://leetcode.com/problems/maximize-area-of-square-hole-in-grid/solutions/7495603/)_

```python
class Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach3:
    def maximizeSquareHoleArea(self, n: int, m: int, hBars: List[int], vBars: List[int]) -> int:
        hBars.sort()
        vBars.sort()

        maxiH, maxiV, maxi = 1, 1, 1

        for i in range(1, len(hBars)):
            if hBars[i] - hBars[i-1] == 1:
                maxi += 1
            else:
                maxiH = max(maxiH, maxi)
                maxi = 1
        maxiH = max(maxiH, maxi)

        maxi = 1
        for i in range(1, len(vBars)):
            if vBars[i] - vBars[i-1] == 1:
                maxi += 1
            else:
                maxiV = max(maxiV, maxi)
                maxi = 1
        maxiV = max(maxiV, maxi)

        side = min(maxiH+1, maxiV+1)
        return side * side
```
