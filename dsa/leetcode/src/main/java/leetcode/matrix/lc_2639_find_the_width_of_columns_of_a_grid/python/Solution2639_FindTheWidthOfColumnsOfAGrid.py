# Problem: Find the Width of Columns of a Grid
# Approach: leetcodedaybyday - Beats 62.27% C++ -  95.05% Python3 - 83.64% Java - 20.64% JS - 36.00% TS
# Source: https://leetcode.com/problems/find-the-width-of-columns-of-a-grid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2639_FindTheWidthOfColumnsOfAGrid:
    def findColumnWidth(self, grid: List[List[int]]) -> List[int]:
        col = len(grid[0])
        res = []
        for i in range(col):
            temp = []
            for row in grid:
                temp.append(len(str(row[i])))
            res.append(max(temp))
        return res
