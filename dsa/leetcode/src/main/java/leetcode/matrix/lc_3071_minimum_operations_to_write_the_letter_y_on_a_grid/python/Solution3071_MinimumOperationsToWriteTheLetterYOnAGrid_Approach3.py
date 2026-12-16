# Problem: Minimum Operations to Write the Letter Y on a Grid
# Approach: Simple loops and counters in python
# Source: https://leetcode.com/problems/minimum-operations-to-write-the-letter-y-on-a-grid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach3:
    def minimumOperationsToWriteY(self, grid: List[List[int]]) -> int:
        # initialize variables & counters
        ops = []
        end = len(grid)-1
        mid = end / 2

        fill_dict = {0: 0, 1: 0, 2: 0} 
        y_dict = {0: 0, 1: 0, 2: 0}

        # traverse grid and count occurrence
        for r in range(len(grid)):
            for c in range(len(grid)):
                # Y antlers
                if ((r==c or r==end-c) and r<mid):
                    y_dict[grid[r][c]] = y_dict[grid[r][c]] + 1
                # Y stem
                elif c==mid and r>=mid:
                    y_dict[grid[r][c]] = y_dict[grid[r][c]] + 1
                # Fill
                else:
                    fill_dict[grid[r][c]] = fill_dict[grid[r][c]] + 1

        # calculate all possibilities
        for f_key,f_val in fill_dict.items():
            for y_key, y_val in y_dict.items():
                if y_key != f_key:
                    ops.append( sum(fill_dict.values()) - fill_dict[f_key] + sum(y_dict.values()) - y_dict[y_key] )

        # return minimum number of operations 
        return min(ops)
