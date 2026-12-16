# Problem: Difference of Number of Distinct Values on Diagonals
# Approach: ✅ Diagonal Traverse | O(mn)
# Source: https://leetcode.com/problems/difference-of-number-of-distinct-values-on-diagonals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach2:
    def differenceOfDistinctValues(self, grid: List[List[int]]) -> List[List[int]]:
        rows, cols = len(grid), len(grid[0])
        result = [[0] * cols for _ in range(rows)]

        # diagonals start points
        starts = [(0, c) for c in range(cols)] + [(r, 0) for r in range(1, rows)]
        for r0, c0 in starts:
            # Build right_below
            diag_len = min(rows - r0, cols - c0)
            right_below = Counter(grid[r0 + i][c0 + i] for i in range(diag_len))

            # Calculate result using window
            left_above = Counter()
            for i in range(diag_len):
                val = grid[r0 + i][c0 + i]
                right_below[val] -= 1
                if right_below[val] == 0:
                    del right_below[val]
                result[r0 + i][c0 + i] = abs(len(left_above) - len(right_below))
                left_above[val] += 1

        return result
