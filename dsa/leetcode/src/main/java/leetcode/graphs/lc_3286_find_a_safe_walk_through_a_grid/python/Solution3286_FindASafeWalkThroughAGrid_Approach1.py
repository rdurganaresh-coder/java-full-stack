# Problem: Find a Safe Walk Through a Grid
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-a-safe-walk-through-a-grid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3286_FindASafeWalkThroughAGrid_Approach1:
    def findSafeWalk(self, grid: List[List[int]], health: int) -> bool:
        m, n = len(grid), len(grid[0])
        dis = [[-1] * n for _ in range(m)]
        dirs = [(0, 1), (1, 0), (-1, 0), (0, -1)]

        pq = [(grid[0][0], 0, 0)]  # (cost, x, y)
        while pq:
            val, cx, cy = heapq.heappop(pq)
            if dis[cx][cy] >= 0:
                continue
            dis[cx][cy] = val
            for dx, dy in dirs:
                nx, ny = cx + dx, cy + dy
                if 0 <= nx < m and 0 <= ny < n and dis[nx][ny] == -1:
                    heapq.heappush(pq, (val + grid[nx][ny], nx, ny))
        return dis[m - 1][n - 1] < health
