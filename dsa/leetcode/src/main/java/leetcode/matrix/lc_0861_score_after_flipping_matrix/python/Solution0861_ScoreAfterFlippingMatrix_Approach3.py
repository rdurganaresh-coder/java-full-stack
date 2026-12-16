# Problem: Score After Flipping Matrix
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡
# Source: https://leetcode.com/problems/score-after-flipping-matrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0861_ScoreAfterFlippingMatrix_Approach3:
    def calDeci(self, grid):
        rows, cols = len(grid), len(grid[0])
        totalSum = 0

        for i in range(rows):
            x = 1
            for j in range(cols - 1, -1, -1):
                if grid[i][j] == 1:
                    totalSum += x
                x *= 2
        return totalSum

    def flipCol(self, grid, col):
        rows = len(grid)
        for i in range(rows):
            grid[i][col] ^= 1

    def matrixScore(self, grid):
        rows, cols = len(grid), len(grid[0])

        for i in range(rows):
            if grid[i][0] == 0:
                for j in range(cols):
                    grid[i][j] ^= 1

        for i in range(cols):
            count0 = count1 = 0
            for j in range(rows):
                if grid[j][i] == 0:
                    count0 += 1
                else:
                    count1 += 1
            if count0 > count1:
                self.flipCol(grid, i)

        return self.calDeci(grid)
