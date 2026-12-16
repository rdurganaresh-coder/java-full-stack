# Problem: Find the Grid of Region Average
# Approach: Prefix-Sum Increasing Order
# Source: https://leetcode.com/problems/find-the-grid-of-region-average/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3030_FindTheGridOfRegionAverage_Approach1:
    def resultGrid(self, image: List[List[int]], threshold: int) -> List[List[int]]:
        m, n = len(image), len(image[0])

        rows = [[1 for _ in range(n)] for _ in range(m)]

        cols = [[1 for _ in range(n)] for _ in range(m)]

        prefix = [[0 for _ in range(n)] for _ in range(m)]

        regions = [[[0, 0] for _ in range(n)] for _ in range(m)]

        for i in range(m):
            for j in range(n):
                prefix[i][j] = image[i][j]

                if i > 0:
                    prefix[i][j] += prefix[i-1][j]

                if j > 0:
                    prefix[i][j] += prefix[i][j-1]

                if i > 0 and j > 0:
                    prefix[i][j] -= prefix[i-1][j-1]

                if j > 0 and abs(image[i][j] - image[i][j-1]) <= threshold:
                    rows[i][j] = rows[i][j-1] + 1

                if i > 0 and abs(image[i][j] - image[i-1][j]) <= threshold:
                    cols[i][j] = cols[i-1][j] + 1

                if j >= 2 and i >= 2:

                    if rows[i][j] >= 3 and rows[i-1][j] >= 3 and rows[i-2][j] >= 3:
                        if cols[i][j] >= 3 and cols[i][j-1] >= 3 and cols[i][j-2] >= 3:
                            total = prefix[i][j]

                            if i >= 3:
                                total -= prefix[i-3][j]

                            if j >= 3:
                                total -= prefix[i][j-3]

                            if i >= 3 and j >= 3:
                                total += prefix[i-3][j-3]

                            for k in range(i-2, i+1):
                                for t in range(j-2, j+1):
                                    regions[k][t][0] += (total // 9)
                                    regions[k][t][1] += 1


        output = [[image[i][j] for j in range(n)] for i in range(m)]

        for i in range(m):
            for j in range(n):
                if regions[i][j][1] == 0:
                    continue

                output[i][j] = regions[i][j][0] // regions[i][j][1]

        return output
