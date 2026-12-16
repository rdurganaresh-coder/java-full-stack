# Problem: Escape the Spreading Fire
# Approach: Two BFS | O(M × N) | No Binary Search | Shortest Path Predecessors
# Source: https://leetcode.com/problems/escape-the-spreading-fire/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque

class Solution2258_EscapeTheSpreadingFire_Approach3:
    def maximumMinutes(self, grid: list[list[int]]) -> int:
        manDq = deque([(0, 0, 0, 0, 0)])

        manTime, manNodes = self.getDistance(
            manDq, grid, True
        )

        fireDq = deque([
            (row, col, row, col, 0)
            for row, rowVal in enumerate(grid)
            for col, value in enumerate(rowVal)
            if value == 1
        ])

        fireTime, fireNodes = self.getDistance(
            fireDq, grid, False
        )

        if not manNodes or manTime > fireTime:
            return -1

        if not fireNodes:
            return 10**9

        wait = fireTime - manTime

        return wait if manNodes - fireNodes else wait - 1

    def getDistance(self, pos, grid, isMan):
        M, N = len(grid), len(grid[0])

        visited = set()
        lastNodes = set()
        minTime = float("inf")

        while pos:
            row, col, prevRow, prevCol, distance = pos.popleft()

            if distance > minTime:
                break

            key = (row, col)

            if row == M - 1 and col == N - 1:
                minTime = distance
                lastNodes.add((prevRow, prevCol))
                continue

            if key in visited:
                continue

            visited.add(key)

            for nr, nc in [(0, 1), (1, 0), (-1, 0), (0, -1)]:
                new_r, new_c = row + nr, col + nc

                if 0 <= new_r < M and 0 <= new_c < N:

                    if (new_r, new_c) in visited:
                        continue

                    if grid[new_r][new_c] == 2:
                        continue

                    if isMan and grid[new_r][new_c] == 1:
                        continue

                    pos.append((
                        new_r, new_c,
                        row, col,
                        distance + 1
                    ))

        return minTime, lastNodes
