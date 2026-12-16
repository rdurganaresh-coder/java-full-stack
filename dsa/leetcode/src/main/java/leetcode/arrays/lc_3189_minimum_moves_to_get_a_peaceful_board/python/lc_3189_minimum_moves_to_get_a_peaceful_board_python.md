[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3189 — Minimum Moves to Get a Peaceful Board (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/minimum-moves-to-get-a-peaceful-board/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution3189_MinimumMovesToGetAPeacefulBoard_Approach1_test.py`](../../../../../../test/python/arrays/lc_3189_minimum_moves_to_get_a_peaceful_board/Solution3189_MinimumMovesToGetAPeacefulBoard_Approach1_test.py) · [`Solution3189_MinimumMovesToGetAPeacefulBoard_Approach2_test.py`](../../../../../../test/python/arrays/lc_3189_minimum_moves_to_get_a_peaceful_board/Solution3189_MinimumMovesToGetAPeacefulBoard_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3189_MinimumMovesToGetAPeacefulBoard_Approach1.py`](./Solution3189_MinimumMovesToGetAPeacefulBoard_Approach1.py)

```python
class Solution3189_MinimumMovesToGetAPeacefulBoard_Approach1:
    def minMoves(self, rooks):
        min_moves = 0

        rooks.sort(key=lambda x: x[0])
        # Moves required to place rooks in each row
        for i in range(len(rooks)):
            min_moves += abs(i - rooks[i][0])

        rooks.sort(key=lambda x: x[1])
        # Moves required to place rooks in each column
        for i in range(len(rooks)):
            min_moves += abs(i - rooks[i][1])

        return min_moves
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3189_MinimumMovesToGetAPeacefulBoard_Approach2.py`](./Solution3189_MinimumMovesToGetAPeacefulBoard_Approach2.py)

```python
class Solution3189_MinimumMovesToGetAPeacefulBoard_Approach2:
    def minMoves(self, rooks):
        min_moves = 0

        # Store the count of rooks in each row and column.
        row = [0] * len(rooks)
        col = [0] * len(rooks)
        for r in rooks:
            row[r[0]] += 1
            col[r[1]] += 1

        row_min_moves = 0
        col_min_moves = 0
        for i in range(len(rooks)):
            # Difference between the rooks count at row and column and one.
            row_min_moves += row[i] - 1
            col_min_moves += col[i] - 1

            # Moves required for row and column constraints.
            min_moves += abs(row_min_moves) + abs(col_min_moves)

        return min_moves
```
