[← Back to Binary Search](../../README.md)

# 🧩 #2271 — Maximum White Tiles Covered by a Carpet (Python)

## 📖 Problem Statement

You are given a 2D integer array `tiles` where `tiles[i] = [l_i, r_i]` represents that every tile `j` in the range `l_i <= j <= r_i` is colored white.

You are also given an integer `carpetLen`, the length of a single carpet that can be placed **anywhere**.

Return _the**maximum** number of white tiles that can be covered by the carpet_.

**Example 1:**

![](../java/images/lc_2271_maximum_white_tiles_covered_by_a_carpet_img1.png)
    
    
    **Input:** tiles = [[1,5],[10,11],[12,18],[20,25],[30,32]], carpetLen = 10
    **Output:** 9
    **Explanation:** Place the carpet starting on tile 10. 
    It covers 9 white tiles, so we return 9.
    Note that there may be other places where the carpet covers 9 white tiles.
    It can be shown that the carpet cannot cover more than 9 white tiles.
    

**Example 2:**

![](../java/images/lc_2271_maximum_white_tiles_covered_by_a_carpet_img2.png)
    
    
    **Input:** tiles = [[10,11],[1,1]], carpetLen = 2
    **Output:** 2
    **Explanation:** Place the carpet starting on tile 10. 
    It covers 2 white tiles, so we return 2.
    

**Constraints:**

  * `1 <= tiles.length <= 5 * 10^4`
  * `tiles[i].length == 2`
  * `1 <= l_i <= r_i <= 10^9`
  * `1 <= carpetLen <= 10^9`
  * The `tiles` are **non-overlapping**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2271_MaximumWhiteTilesCoveredByACarpet_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2271_maximum_white_tiles_covered_by_a_carpet/Solution2271_MaximumWhiteTilesCoveredByACarpet_Approach1_test.py) · [`Solution2271_MaximumWhiteTilesCoveredByACarpet_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2271_maximum_white_tiles_covered_by_a_carpet/Solution2271_MaximumWhiteTilesCoveredByACarpet_Approach2_test.py)

### 🐍 Python 1: Maximum Tiles Coverage using Prefix Sum and Binary Search — [`Solution2271_MaximumWhiteTilesCoveredByACarpet_Approach1.py`](./Solution2271_MaximumWhiteTilesCoveredByACarpet_Approach1.py)

#### 📝 Explanation

**Intuition**

The key insight is that the optimal placement of the carpet will always start at either the beginning or end of some tile. We can use prefix sums to quickly calculate the number of tiles covered between any two points, and binary search to find where our carpet ends/starts.

**Approach**

1. Sort the tiles and create three arrays:
    - starts: containing starting points of tiles
    - ends: containing ending points of tiles
    - prefix: sum array to store cumulative number of tiles

2. We try two strategies:
    - Place carpet at the start of each tile and extend right
    - Place carpet at the end of each tile and extend left

3. For each strategy:
    - Use binary search to find where carpet ends/starts
    - Calculate covered tiles using prefix sums
    - Handle partial overlaps at the edges
    - Keep track of maximum coverage

**Complexity**

Time complexity: $$O(nlogn)$$
- Sorting takes: $$O(nlogn)$$
- Two loops with binary search each iteration: $$O(nlogn)$$

Space complexity: $$O(n)$$
- Three arrays of size n for starts, ends, and prefix sums

Code:

_Explanation source: [original post](https://leetcode.com/problems/maximum-white-tiles-covered-by-a-carpet/solutions/6282235/)_

```python
class Solution2271_MaximumWhiteTilesCoveredByACarpet_Approach1:
    def maximumWhiteTiles(self, tiles: List[List[int]], carpetLen: int) -> int:
        # Sort tiles by start position
        tiles.sort()
        n = len(tiles)

        # Create arrays for starts, ends and prefix sums
        starts = [tile[0] for tile in tiles]
        ends = [tile[1] for tile in tiles]
        prefix = [0] * (n + 1)

        # Calculate prefix sums
        for i in range(n):
            prefix[i + 1] = prefix[i] + (tiles[i][1] - tiles[i][0] + 1)

        ans = 0

        # Try placing carpet from start of each tile
        for i in range(n):
            curr = 0
            start = tiles[i][0]
            target = start + carpetLen - 1

            # Binary search to find where carpet ends
            j = bisect_left(ends, target)
            curr += prefix[j] - prefix[i]

            # Handle partial overlap
            if j < n:
                curr += max(0, target - tiles[j][0] + 1)
            ans = max(ans, curr)

        # Try placing carpet from end of each tile
        for i in range(n):
            curr = 0
            start = tiles[i][1]
            target = start - carpetLen + 1

            # Binary search to find where carpet starts
            j = bisect_left(starts, target)
            curr += prefix[i + 1] - prefix[j]

            # Handle partial overlap
            if j > 0:
                curr += max(0, tiles[j-1][1] - target + 1)
            ans = max(ans, curr)

        return ans
```

### 🐍 Python 2: Easy Python Solution — [`Solution2271_MaximumWhiteTilesCoveredByACarpet_Approach2.py`](./Solution2271_MaximumWhiteTilesCoveredByACarpet_Approach2.py)

```python
from bisect import bisect_left

class Solution2271_MaximumWhiteTilesCoveredByACarpet_Approach2:
    def maximumWhiteTiles(self, tiles: list[list[int]], carpetLen: int) -> int:
        N = len(tiles)
        tiles.sort()

        prefix = [(r-l)+1 for l, r in tiles]
        for i in range(1, N):
            prefix[i] += prefix[i-1]

        tiles_end = [i[1] for i in tiles]

        def _covered_count(index, start):
            left, right = 0, N-1
            end = start + carpetLen
            insertion_point = bisect_left(tiles_end, end, 0, N)
            sumi = 0
            if insertion_point > 0:
                sumi += prefix[insertion_point-1] - (prefix[index-1] if index > 0 else 0)
            if insertion_point < N:
                sumi += max(0, end-tiles[insertion_point][0])
            return sumi

        answer = 0

        for index in range(N):
            answer = max(answer, _covered_count(index, tiles[index][0]))
        return answer
```
