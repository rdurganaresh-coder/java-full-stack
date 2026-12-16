# Problem: Rotting Oranges
# Approach: Python BFS: Easy-to-understand with Explanation
# Source: https://leetcode.com/problems/rotting-oranges/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0994_RottingOranges_Approach1:
    def orangesRotting(self, grid: List[List[int]]) -> int:
        visit, curr = set(), deque()
		# find all fresh and rotten oranges
        for i, j in product(range(len(grid)), range(len(grid[0]))):
            if grid[i][j] == 1:
                visit.add((i, j))
            elif grid[i][j] == 2:
                curr.append((i, j))

        result = 0
        while visit and curr:
			# BFS iteration
            for _ in range(len(curr)):
                i, j = curr.popleft()  # obtain recent rotten orange
                for coord in ((i - 1, j), (i + 1, j), (i, j - 1), (i, j + 1)):
                    if coord in visit:  # check if adjacent orange is fresh
                        visit.remove(coord)
                        curr.append(coord)
            result += 1

		# check if fresh oranges remain and return accordingly
        return -1 if visit else result
