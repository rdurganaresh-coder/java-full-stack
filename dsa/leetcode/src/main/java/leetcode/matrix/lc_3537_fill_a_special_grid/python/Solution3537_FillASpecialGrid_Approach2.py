# Problem: Fill a Special Grid
# Approach: Simple ✅| Easy to understand❤️| Detailed Approach
# Source: https://leetcode.com/problems/fill-a-special-grid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3537_FillASpecialGrid_Approach2:
    def __init__(self):
        self.grid = []

    def fillGrid(self, x, y, size, offset):
        if size == 1:
            self.grid[x][y] = offset
            return

        half = size // 2
        blockSize = half * half

        self.fillGrid(x, y, half, offset + 3 * blockSize)          # Q0
        self.fillGrid(x, y + half, half, offset)                    # Q1
        self.fillGrid(x + half, y + half, half, offset + blockSize) # Q2
        self.fillGrid(x + half, y, half, offset + 2 * blockSize)   # Q3

    def specialGrid(self, N: int) -> List[List[int]]:
        size = 1 << N  # 2^N
        self.grid = [[0] * size for _ in range(size)]  # Initialize the grid with 0s
        self.fillGrid(0, 0, size, 0)
        return self.grid
