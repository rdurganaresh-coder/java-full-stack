# Problem: Construct Product Matrix
# Approach: solved using prefix and suffix | Space Optimized solution O(1) without answer space | video solution
# Source: https://leetcode.com/problems/construct-product-matrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2906_ConstructProductMatrix_Approach2:
    def constructProductMatrix(self, grid):
        MOD = 12345
        n, m = len(grid), len(grid[0])

        # Flatten grid
        arr = []
        for row in grid:
            for x in row:
                arr.append(x % MOD)

        N = len(arr)

        # Prefix and suffix arrays
        prefix = [1] * N
        suffix = [1] * N

        # Build prefix
        for i in range(1, N):
            prefix[i] = (prefix[i - 1] * arr[i - 1]) % MOD

        # Build suffix
        for i in range(N - 2, -1, -1):
            suffix[i] = (suffix[i + 1] * arr[i + 1]) % MOD

        # Build result
        res = [[0] * m for _ in range(n)]
        idx = 0

        for i in range(n):
            for j in range(m):
                res[i][j] = (prefix[idx] * suffix[idx]) % MOD
                idx += 1

        return res
