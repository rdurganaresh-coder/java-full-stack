# Problem: Count Submatrices With Equal Frequency of X and Y
# Approach: solved using 2 - 2d prefix sum and 1 2d prefix sum | reduced space | video solution available
# Source: https://leetcode.com/problems/count-submatrices-with-equal-frequency-of-x-and-y/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach3:
    def numberOfSubmatrices(self, grid):
        m, n = len(grid), len(grid[0])
        ans = 0

        px = [[0] * n for _ in range(m)]
        py = [[0] * n for _ in range(m)]

        for i in range(m):
            for j in range(n):
                px[i][j] = 1 if grid[i][j] == 'X' else 0
                py[i][j] = 1 if grid[i][j] == 'Y' else 0

                if i > 0:
                    px[i][j] += px[i - 1][j]
                    py[i][j] += py[i - 1][j]
                if j > 0:
                    px[i][j] += px[i][j - 1]
                    py[i][j] += py[i][j - 1]
                if i > 0 and j > 0:
                    px[i][j] -= px[i - 1][j - 1]
                    py[i][j] -= py[i - 1][j - 1]

                if px[i][j] == py[i][j] and px[i][j] > 0:
                    ans += 1

        return ans
