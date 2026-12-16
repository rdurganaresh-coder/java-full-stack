# Problem: Minimum Operations to Make Columns Strictly Increasing
# Approach: simple approach
# Source: https://leetcode.com/problems/minimum-operations-to-make-columns-strictly-increasing/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach3:
    def minimumOperations(self, grid: List[List[int]]) -> int:
        result=0
        for i in range(1,len(grid)):
            for j in range(len(grid[0])):
                if grid[i][j]<=grid[i-1][j]:
                    value=grid[i-1][j]-grid[i][j]+1
                    result+=value
                    grid[i][j]+=value
        return result
