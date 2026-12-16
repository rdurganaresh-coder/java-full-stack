# Problem: Find All Groups of Farmland
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/find-all-groups-of-farmland/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1992_FindAllGroupsOfFarmland_Approach3:
    def findFarmland(self, land: List[List[int]]) -> List[List[int]]:
        m, n = len(land), len(land[0])
        res = []

        for row1 in range(m):
            for col1 in range(n):
                if land[row1][col1]:
                    x, y = row1, col1

                    while x < m and land[x][col1]:
                        y = col1
                        while y < n and land[x][y]:
                            land[x][y] = 0
                            y += 1
                        x += 1

                    res.append([row1, col1, x - 1, y - 1])

        return res
