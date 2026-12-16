# Problem: Find the Grid of Region Average
# Approach:  valid 3×3 regions
# Source: https://leetcode.com/problems/find-the-grid-of-region-average/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import List

class Solution3030_FindTheGridOfRegionAverage_Approach2:
    def resultGrid(self, image: List[List[int]], threshold: int) -> List[List[int]]:
        m, n = len(image), len(image[0])
        result = [[[] for _ in range(n)] for _ in range(m)]

        def valid_region(i, j):
            for x in range(i, i+3):
                for y in range(j, j+3):
                    for dx, dy in [(1,0),(-1,0),(0,1),(0,-1)]:
                        nx, ny = x+dx, y+dy
                        if i <= nx < i+3 and j <= ny < j+3:
                            if abs(image[x][y] - image[nx][ny]) > threshold:
                                return False
            return True

        # Scan all possible 3x3 regions
        for i in range(m-2):
            for j in range(n-2):
                if valid_region(i, j):
                    avg = sum(image[x][y] for x in range(i, i+3) for y in range(j, j+3)) // 9
                    for x in range(i, i+3):
                        for y in range(j, j+3):
                            result[x][y].append(avg)

        # Build final result grid
        ans = [[0]*n for _ in range(m)]
        for i in range(m):
            for j in range(n):
                if result[i][j]:
                    ans[i][j] = sum(result[i][j]) // len(result[i][j])
                else:
                    ans[i][j] = image[i][j]
        return ans
