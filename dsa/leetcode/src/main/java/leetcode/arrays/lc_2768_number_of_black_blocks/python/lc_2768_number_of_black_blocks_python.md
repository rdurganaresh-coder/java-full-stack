[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2768 — Number of Black Blocks (Python)

## 📖 Problem Statement

You are given two integers `m` and `n` representing the dimensions of a **0-indexed** `m x n` grid.

You are also given a **0-indexed** 2D integer matrix `coordinates`, where `coordinates[i] = [x, y]` indicates that the cell with coordinates `[x, y]` is colored **black**. All cells in the grid that do not appear in `coordinates` are **white**.

A block is defined as a `2 x 2` submatrix of the grid. More formally, a block with cell `[x, y]` as its top-left corner where `0 <= x < m - 1` and `0 <= y < n - 1` contains the coordinates `[x, y]`, `[x + 1, y]`, `[x, y + 1]`, and `[x + 1, y + 1]`.

Return _a**0-indexed** integer array_ `arr` _of size_ `5` _such that_ `arr[i]` _is the number of blocks that contains exactly_ `i` _**black** cells_.

**Example 1:**
    
    
    **Input:** m = 3, n = 3, coordinates = [[0,0]]
    **Output:** [3,1,0,0,0]
    **Explanation:** The grid looks like this:
    ![](../java/images/lc_2768_number_of_black_blocks_img1.png)
    There is only 1 block with one black cell, and it is the block starting with cell [0,0].
    The other 3 blocks start with cells [0,1], [1,0] and [1,1]. They all have zero black cells. 
    Thus, we return [3,1,0,0,0]. 
    

**Example 2:**
    
    
    **Input:** m = 3, n = 3, coordinates = [[0,0],[1,1],[0,2]]
    **Output:** [0,2,2,0,0]
    **Explanation:** The grid looks like this:
    ![](../java/images/lc_2768_number_of_black_blocks_img2.png)
    There are 2 blocks with two black cells (the ones starting with cell coordinates [0,0] and [0,1]).
    The other 2 blocks have starting cell coordinates of [1,0] and [1,1]. They both have 1 black cell.
    Therefore, we return [0,2,2,0,0].
    

**Constraints:**

  * `2 <= m <= 10^5`
  * `2 <= n <= 10^5`
  * `0 <= coordinates.length <= 10^4`
  * `coordinates[i].length == 2`
  * `0 <= coordinates[i][0] < m`
  * `0 <= coordinates[i][1] < n`
  * It is guaranteed that `coordinates` contains pairwise distinct coordinates.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2768_NumberOfBlackBlocks_Approach1_test.py`](../../../../../../test/python/arrays/lc_2768_number_of_black_blocks/Solution2768_NumberOfBlackBlocks_Approach1_test.py) · [`Solution2768_NumberOfBlackBlocks_Approach2_test.py`](../../../../../../test/python/arrays/lc_2768_number_of_black_blocks/Solution2768_NumberOfBlackBlocks_Approach2_test.py)

### 🐍 Python 1: Number of Black Blocks + Complexity Analysis — [`Solution2768_NumberOfBlackBlocks_Approach1.py`](./Solution2768_NumberOfBlackBlocks_Approach1.py)

```python
"""
Complexity Analysis:
    - Time Complexity: O(n)
    - Space Complexity: O(n)
"""

class Solution2768_NumberOfBlackBlocks_Approach1:
    def countBlackBlocks(self, m: int, n: int, coordinates: List[List[int]]) -> List[int]:
        block_counts = defaultdict(int)
        for x, y in coordinates:
            for dx, dy in [(-1,-1), (-1,0), (0,-1), (0,0)]:
                nx, ny = x + dx, y + dy
                if 0 <= nx < m - 1 and 0 <= ny < n - 1:
                    block_counts[(nx, ny)] += 1
        arr = [0] * 5
        for count in block_counts.values():
            arr[count] += 1
        total_blocks = (m - 1) * (n - 1)
        arr[0] = total_blocks - sum(arr[1:])
        return arr
```

### 🐍 Python 2: Beginner Friendly Python Code — [`Solution2768_NumberOfBlackBlocks_Approach2.py`](./Solution2768_NumberOfBlackBlocks_Approach2.py)

```python
class Solution2768_NumberOfBlackBlocks_Approach2:
    def countBlackBlocks(self, m: int, n: int, coordinates: List[List[int]]) -> List[int]:
        hashmap = {}

        for x, y in coordinates:
            dirs = [(0,0), (-1,0), (0,-1), (-1,-1)]
            for i, j in dirs:
                if 0 <= x+i < (m-1)  and 0 <= y+j < (n-1):
                    if (x+i, y+j) in hashmap:
                        hashmap[(x+i, y+j)] += 1
                    else:
                        hashmap[(x+i, y+j)] = 1

        num_blocks = (m-1)*(n-1)
        out = [0]*5

        total = 0
        for key in hashmap:
            out[hashmap[key]] += 1
            total += 1

        out[0] = num_blocks - total
        return out
```
