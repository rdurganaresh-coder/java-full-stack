# Problem: Design Neighbor Sum Service
# Approach: Matrix Intelligence: Designing a Smart NeighborSum Grid Analyzer
# Source: https://leetcode.com/problems/design-neighbor-sum-service/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class NeighborSum:

    def __init__(self, grid: List[List[int]]):
        self.grid = grid
        self.length = len(grid)
        self.positions = {grid[i][j] :(i,j) for i in range(self.length) for j in range(self.length) }

    def adjacentSum(self, value: int) -> int:
        result = 0
        i,j = self.positions[value]
        track = [[i+1,j],[i-1,j],[i,j+1],[i,j-1]]
        for x,y in track:
            if 0<=x<self.length and 0<=y<self.length:
                result+=self.grid[x][y]
        return result

    def diagonalSum(self, value: int) -> int:
        i,j = self.positions[value]
        track = [[i-1,j-1],[i+1,j+1],[i-1,j+1],[i+1,j-1]]
        result = 0
        for x,y in track:
            if 0<=x<self.length and 0<=y<self.length:
                result+=self.grid[x][y]
        return result
