# Problem: Difference of Number of Distinct Values on Diagonals
# Approach: Very easy solution O(m*n)
# Source: https://leetcode.com/problems/difference-of-number-of-distinct-values-on-diagonals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach1:
    def differenceOfDistinctValues(self, grid: List[List[int]]) -> List[List[int]]:
        ROW=len(grid)
        COL=len(grid[0])
        answer=[[0]*COL for _ in range(ROW)]

        diagonal=collections.defaultdict(set)

        for i in range(ROW):
            for j in range(COL):

                answer[i][j]=len(diagonal[i-j])
                diagonal[i-j].add(grid[i][j])

        diagonal=collections.defaultdict(set)

        for i in range(ROW-1, -1, -1):
            for j in range(COL-1, -1,-1):
                right=len(diagonal[i-j])
                diagonal[i-j].add(grid[i][j])
                answer[i][j]=abs(answer[i][j]-right)
        return answer
