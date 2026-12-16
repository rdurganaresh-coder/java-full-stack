# Problem: Grid Teleportation Traversal
# Approach: ✅BFS + 0-1 Deque 🔥 C++ || Java || Python
# Source: https://leetcode.com/problems/grid-teleportation-traversal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque, defaultdict

class Solution3552_GridTeleportationTraversal_Approach3:
    def minMoves(self, matrix: list[str]) -> int:
        m = len(matrix)
        if m == 0:
            return -1
        n = len(matrix[0])

        mp = defaultdict(list)
        for i in range(m):
            for j in range(n):
                c = matrix[i][j]
                if 'A' <= c <= 'Z':
                    mp[c].append((i, j))

        return self.solve(0, 0, matrix, mp)

    def solve(self, sx, sy, grid, mp):
        m, n = len(grid), len(grid[0])
        INF = float('inf')
        dist = [[INF] * n for _ in range(m)]
        used = [False] * 26
        dq = deque()

        dist[sx][sy] = 0
        dq.append((sx, sy))

        d4 = [(-1,0), (0,1), (1,0), (0,-1)]

        while dq:
            x, y = dq.popleft()
            d = dist[x][y]
            c = grid[x][y]

            if 'A' <= c <= 'Z' and not used[ord(c) - ord('A')]:
                used[ord(c) - ord('A')] = True
                for nx, ny in mp[c]:
                    if dist[nx][ny] > d:
                        dist[nx][ny] = d
                        dq.appendleft((nx, ny))

            for dx, dy in d4:
                nx, ny = x + dx, y + dy
                if 0 <= nx < m and 0 <= ny < n and grid[nx][ny] != '#':
                    if dist[nx][ny] > d + 1:
                        dist[nx][ny] = d + 1
                        dq.append((nx, ny))

        return -1 if dist[m-1][n-1] == INF else dist[m-1][n-1]
