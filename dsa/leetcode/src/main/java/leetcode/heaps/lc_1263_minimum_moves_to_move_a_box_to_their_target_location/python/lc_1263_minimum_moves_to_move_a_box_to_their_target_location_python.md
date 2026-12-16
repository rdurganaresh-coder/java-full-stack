[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1263 — Minimum Moves to Move a Box to Their Target Location (Python)

## 📖 Problem Statement

A storekeeper is a game in which the player pushes boxes around in a warehouse trying to get them to target locations.

The game is represented by an `m x n` grid of characters `grid` where each element is a wall, floor, or box.

Your task is to move the box `'B'` to the target position `'T'` under the following rules:

  * The character `'S'` represents the player. The player can move up, down, left, right in `grid` if it is a floor (empty cell).
  * The character `'.'` represents the floor which means a free cell to walk.
  * The character `'#'` represents the wall which means an obstacle (impossible to walk there).
  * There is only one box `'B'` and one target cell `'T'` in the `grid`.
  * The box can be moved to an adjacent free cell by standing next to the box and then moving in the direction of the box. This is a **push**.
  * The player cannot walk through the box.



Return _the minimum number of**pushes** to move the box to the target_. If there is no way to reach the target, return `-1`.

**Example 1:**

![](../java/images/lc_1263_minimum_moves_to_move_a_box_to_their_target_location_img1.png)
    
    
    **Input:** grid = [["#","#","#","#","#","#"],
                   ["#","T","#","#","#","#"],
                   ["#",".",".","B",".","#"],
                   ["#",".","#","#",".","#"],
                   ["#",".",".",".","S","#"],
                   ["#","#","#","#","#","#"]]
    **Output:** 3
    **Explanation:** We return only the number of times the box is pushed.

**Example 2:**
    
    
    **Input:** grid = [["#","#","#","#","#","#"],
                   ["#","T","#","#","#","#"],
                   ["#",".",".","B",".","#"],
                   ["#","#","#","#",".","#"],
                   ["#",".",".",".","S","#"],
                   ["#","#","#","#","#","#"]]
    **Output:** -1
    

**Example 3:**
    
    
    **Input:** grid = [["#","#","#","#","#","#"],
                   ["#","T",".",".","#","#"],
                   ["#",".","#","B",".","#"],
                   ["#",".",".",".",".","#"],
                   ["#",".",".",".","S","#"],
                   ["#","#","#","#","#","#"]]
    **Output:** 5
    **Explanation:** push the box down, left, left, up and up.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 20`
  * `grid` contains only characters `'.'`, `'#'`, `'S'`, `'T'`, or `'B'`.
  * There is only one character `'S'`, `'B'`, and `'T'` in the `grid`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation_test.py`](../../../../../../test/python/heaps/lc_1263_minimum_moves_to_move_a_box_to_their_target_location/Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation_test.py)

### 🐍 Python 1: python3 — [`Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation.py`](./Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation.py)

```python
class Solution1263_MinimumMovesToMoveABoxToTheirTargetLocation:
    def minPushBox(self, grid: List[List[str]]) -> int:
        m, n = len(grid), len(grid[0])
        for r in range(m):
            for c in range(n):
                if grid[r][c] == "T": target = (r, c)
                if grid[r][c] == "B": start_box = (r, c)
                if grid[r][c] == "S": start_person = (r, c)

        def heuristic(box: tuple) -> int:
            return abs(target[0] - box[0]) + abs(target[1] - box[1])

        def out_bounds(location: tuple) -> bool:
            r, c = location
            return not (0 <= r < m and 0 <= c < n and grid[r][c] != "#")

        pq = [(heuristic(start_box), 0, start_person, start_box)]
        visited = set()
        while pq:
            _, moves, person, box = heapq.heappop(pq)
            if box == target: return moves
            if (person, box) in visited: continue
            visited.add((person, box))
            for dr, dc in [(0, 1), (1, 0), (-1, 0), (0, -1)]:
                new_person = (person[0] + dr, person[1] + dc)
                if out_bounds(new_person): continue
                if new_person == box:
                    new_box = (box[0] + dr, box[1] + dc)
                    if out_bounds(new_box): continue
                    heapq.heappush(pq, (heuristic(new_box) + moves + 1, moves + 1, new_person, new_box))
                else: heapq.heappush(pq, (heuristic(box) + moves, moves, new_person, box))
        return -1
```
