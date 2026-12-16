# Problem: Difference Between Ones and Zeros in Row and Column
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/difference-between-ones-and-zeros-in-row-and-column/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn:
    def onesMinusZeros(self, grid: List[List[int]]) -> List[List[int]]:
        m , n = len(grid), len(grid[0])
        rowCount = [[0, 0] for _ in range(m)] # (zeros, ones)
        colCount = [[0, 0] for _ in range(n)]
        res = []
        for r in range(m):
            for c in range(n):
                if grid[r][c] == 1:
                    rowCount[r][1] += 1
                    colCount[c][1] += 1
                else:
                    rowCount[r][0] += 1
                    colCount[c][0] += 1
        for r in range(m):
            row =[]
            for c in range(n):
                row.append(rowCount[r][1] + colCount[c][1] - 
                            rowCount[r][0] - colCount[c][0])
            res.append(row)
        return res
