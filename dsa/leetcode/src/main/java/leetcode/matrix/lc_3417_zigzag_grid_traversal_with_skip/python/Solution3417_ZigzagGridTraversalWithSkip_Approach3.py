# Problem: Zigzag Grid Traversal With Skip
# Approach: Simple Python code
# Source: https://leetcode.com/problems/zigzag-grid-traversal-with-skip/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3417_ZigzagGridTraversalWithSkip_Approach3:
    def zigzagTraversal(self, grid: List[List[int]]) -> List[int]:
        m, n = len(grid), len(grid[0]) 
        result = []


        for i in range(m):
            if i % 2 == 0: 
                row = grid[i][::2]  
            else:  
                row = grid[i][::-1][n%2::2]  
            result.extend(row)

        return result
