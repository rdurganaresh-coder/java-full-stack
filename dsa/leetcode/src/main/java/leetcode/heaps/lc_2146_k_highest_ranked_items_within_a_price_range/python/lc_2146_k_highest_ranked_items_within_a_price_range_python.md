[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2146 — K Highest Ranked Items Within a Price Range (Python)

## 📖 Problem Statement

You are given a **0-indexed** 2D integer array `grid` of size `m x n` that represents a map of the items in a shop. The integers in the grid represent the following:

  * `0` represents a wall that you cannot pass through.
  * `1` represents an empty cell that you can freely move to and from.
  * All other positive integers represent the price of an item in that cell. You may also freely move to and from these item cells.



It takes `1` step to travel between adjacent grid cells.

You are also given integer arrays `pricing` and `start` where `pricing = [low, high]` and `start = [row, col]` indicates that you start at the position `(row, col)` and are interested only in items with a price in the range of `[low, high]` (**inclusive**). You are further given an integer `k`.

You are interested in the **positions** of the `k` **highest-ranked** items whose prices are **within** the given price range. The rank is determined by the **first** of these criteria that is different:

  1. Distance, defined as the length of the shortest path from the `start` (**shorter** distance has a higher rank).
  2. Price (**lower** price has a higher rank, but it must be **in the price range**).
  3. The row number (**smaller** row number has a higher rank).
  4. The column number (**smaller** column number has a higher rank).



Return _the_`k` _highest-ranked items within the price range**sorted** by their rank (highest to lowest)_. If there are fewer than `k` reachable items within the price range, return _**all** of them_.

**Example 1:**

![](../java/images/lc_2146_k_highest_ranked_items_within_a_price_range_img1.png)
    
    
    **Input:** grid = [[1,2,0,1],[1,3,0,1],[0,2,5,1]], pricing = [2,5], start = [0,0], k = 3
    **Output:** [[0,1],[1,1],[2,1]]
    **Explanation:** You start at (0,0).
    With a price range of [2,5], we can take items from (0,1), (1,1), (2,1) and (2,2).
    The ranks of these items are:
    - (0,1) with distance 1
    - (1,1) with distance 2
    - (2,1) with distance 3
    - (2,2) with distance 4
    Thus, the 3 highest ranked items in the price range are (0,1), (1,1), and (2,1).
    

**Example 2:**

![](../java/images/lc_2146_k_highest_ranked_items_within_a_price_range_img2.png)
    
    
    **Input:** grid = [[1,2,0,1],[1,3,3,1],[0,2,5,1]], pricing = [2,3], start = [2,3], k = 2
    **Output:** [[2,1],[1,2]]
    **Explanation:** You start at (2,3).
    With a price range of [2,3], we can take items from (0,1), (1,1), (1,2) and (2,1).
    The ranks of these items are:
    - (2,1) with distance 2, price 2
    - (1,2) with distance 2, price 3
    - (1,1) with distance 3
    - (0,1) with distance 4
    Thus, the 2 highest ranked items in the price range are (2,1) and (1,2).
    

**Example 3:**

![](../java/images/lc_2146_k_highest_ranked_items_within_a_price_range_img3.png)
    
    
    **Input:** grid = [[1,1,1],[0,0,1],[2,3,4]], pricing = [2,3], start = [0,0], k = 3
    **Output:** [[2,1],[2,0]]
    **Explanation:** You start at (0,0).
    With a price range of [2,3], we can take items from (2,0) and (2,1). 
    The ranks of these items are: 
    - (2,1) with distance 5
    - (2,0) with distance 6
    Thus, the 2 highest ranked items in the price range are (2,1) and (2,0). 
    Note that k = 3 but there are only 2 reachable items within the price range.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 10^5`
  * `1 <= m * n <= 10^5`
  * `0 <= grid[i][j] <= 10^5`
  * `pricing.length == 2`
  * `2 <= low <= high <= 10^5`
  * `start.length == 2`
  * `0 <= row <= m - 1`
  * `0 <= col <= n - 1`
  * `grid[row][col] > 0`
  * `1 <= k <= m * n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2146_KHighestRankedItemsWithinAPriceRange_Approach1_test.py`](../../../../../../test/python/heaps/lc_2146_k_highest_ranked_items_within_a_price_range/Solution2146_KHighestRankedItemsWithinAPriceRange_Approach1_test.py) · [`Solution2146_KHighestRankedItemsWithinAPriceRange_Approach2_test.py`](../../../../../../test/python/heaps/lc_2146_k_highest_ranked_items_within_a_price_range/Solution2146_KHighestRankedItemsWithinAPriceRange_Approach2_test.py)

### 🐍 Python 1: Simple python3 solution — [`Solution2146_KHighestRankedItemsWithinAPriceRange_Approach1.py`](./Solution2146_KHighestRankedItemsWithinAPriceRange_Approach1.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(m\cdot n \cdot \log (k))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(m\cdot n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/k-highest-ranked-items-within-a-price-range/solutions/6701602/)_

```python
import heapq

class Solution2146_KHighestRankedItemsWithinAPriceRange_Approach1:
    def highestRankedKItems(self, grid: List[List[int]], pricing: List[int], start: List[int], k: int) -> List[List[int]]:
        m = len(grid)
        n = len(grid[0])

        result = []
        min_price, max_price = pricing        

        x, y = start
        in_progress = {(x, y)}
        q = deque()
        q.append((x, y, 0))
        while q:
            x, y, d = q.pop()
            if min_price <= grid[x][y] <= max_price:
                result.append((d, grid[x][y], x, y))

            for u, v in ((x - 1, y), (x, y - 1),
                         (x + 1, y), (x, y + 1)):
                if (
                    0 <= u < m and 0 <= v < n
                    and (u, v) not in in_progress
                    and grid[u][v] != 0
                ):
                    in_progress.add((u, v))
                    q.appendleft((u, v, d + 1))

        return [
            [x, y]
            for _, _, x, y in heapq.nsmallest(k, result)
        ]
```

### 🐍 Python 2: 2146. K Highest Ranked Items Within a Price Range — [`Solution2146_KHighestRankedItemsWithinAPriceRange_Approach2.py`](./Solution2146_KHighestRankedItemsWithinAPriceRange_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/k-highest-ranked-items-within-a-price-range/solutions/6296670/)_

```python
from typing import List
from collections import deque

class Solution2146_KHighestRankedItemsWithinAPriceRange_Approach2:
    def highestRankedKItems(self, grid: List[List[int]], pricing: List[int], start: List[int], k: int) -> List[List[int]]:
        rows, cols = len(grid), len(grid[0])
        low, high = pricing
        directions = [(0, 1), (1, 0), (0, -1), (-1, 0)]
        queue = deque([(start[0], start[1], 0)])
        visited = set()
        visited.add((start[0], start[1]))
        items = []

        while queue:
            x, y, dist = queue.popleft()
            if low <= grid[x][y] <= high:
                items.append((dist, grid[x][y], x, y))
            for dx, dy in directions:
                nx, ny = x + dx, y + dy
                if 0 <= nx < rows and 0 <= ny < cols and (nx, ny) not in visited and grid[nx][ny] != 0:
                    visited.add((nx, ny))
                    queue.append((nx, ny, dist + 1))

        items.sort(key=lambda item: (item[0], item[1], item[2], item[3]))
        return [[item[2], item[3]] for item in items[:k]]

# Example test cases
solution = Solution2146_KHighestRankedItemsWithinAPriceRange_Approach2()
print(solution.highestRankedKItems([[1,2,0,1],[1,3,0,1],[0,2,5,1]], [2,5], [0,0], 3))  # Output: [[0,1],[1,1],[2,1]]
print(solution.highestRankedKItems([[1,2,0,1],[1,3,3,1],[0,2,5,1]], [2,3], [2,3], 2))  # Output: [[2,1],[1,2]]
print(solution.highestRankedKItems([[1,1,1],[0,0,1],[2,3,4]], [2,3], [0,0], 3))  # Output: [[2,1],[2,0]]
```
