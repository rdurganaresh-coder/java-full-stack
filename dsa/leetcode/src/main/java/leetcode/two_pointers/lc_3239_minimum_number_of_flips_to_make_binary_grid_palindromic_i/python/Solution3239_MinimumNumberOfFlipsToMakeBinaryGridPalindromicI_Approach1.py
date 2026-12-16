# Problem: Minimum Number of Flips to Make Binary Grid Palindromic I
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/minimum-number-of-flips-to-make-binary-grid-palindromic-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI_Approach1:
    def minFlips(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        rowFlips = 0
        for i in range(m):
            for j in range(n//2):
                rowFlips += grid[i][j] ^ grid[i][n-1-j]
        colFlips = 0
        for j in range(n):
            for i in range(m//2):
                colFlips += grid[i][j] ^ grid[m-1-i][j]
        return min(rowFlips, colFlips)
