# Problem: Detect Cycles in 2D Grid
# Approach: Python Elegant & Short | DFS vs DSU
# Source: https://leetcode.com/problems/detect-cycles-in-2d-grid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1559_DetectCyclesIn2dGrid_Approach2:
    MOVES = frozenset({
        (0, 1),
        (0, -1),
        (1, 0),
        (-1, 0),
    })

    def containsCycle(self, grid: list[list[str]]) -> bool:
        n, m = len(grid), len(grid[0])
        visited = set()

        def dfs(i: int, j: int, prev_i: int, prev_j: int) -> bool:
            if (i, j) in visited:
                return False

            visited.add((i, j))

            for di, dj in self.MOVES:
                next_i = i + di
                next_j = j + dj

                # Out of bounds case
                if not (0 <= next_i < n and 0 <= next_j < m):
                    continue

                # Different cell values case
                if grid[i][j] != grid[next_i][next_j]:
                    continue

                # Neighbor cells cycle case, not valid
                if prev_i == next_i and prev_j == next_j:
                    continue

                if (next_i, next_j) in visited:
                    return True

                if dfs(next_i, next_j, i, j):
                    return True

            return False

        for row in range(n):
            for col in range(m):
                if dfs(row, col, row, col):
                    return True

        return False
