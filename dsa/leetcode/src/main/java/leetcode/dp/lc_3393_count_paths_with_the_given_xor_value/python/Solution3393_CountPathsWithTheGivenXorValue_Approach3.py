# Problem: Count Paths With the Given XOR Value
# Approach: Memoization
# Source: https://leetcode.com/problems/count-paths-with-the-given-xor-value/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3393_CountPathsWithTheGivenXorValue_Approach3:
    def countPathsWithXorValue(self, grid: List[List[int]], k: int) -> int:
        mod=10**9+7
        n = len(grid)
        m = len(grid[0])
        memo = {}


        def solve(i, j, curr_xor):
            if i == n - 1 and j == m - 1:
                if (grid[i][j] ^curr_xor) ==k:
                    return 1
                else:
                    return 0

            if i >= n or j >= m:
                return 0

            if (i, j, curr_xor) in memo:
                return memo[(i, j, curr_xor)]

            down = solve(i + 1, j, (curr_xor ^ grid[i][j]) )

            right = solve(i, j + 1, (curr_xor ^ grid[i][j]) )
            memo[(i, j, curr_xor)] = (down + right) % mod

            return memo[(i, j, curr_xor)]

        return solve(0, 0, 0)
