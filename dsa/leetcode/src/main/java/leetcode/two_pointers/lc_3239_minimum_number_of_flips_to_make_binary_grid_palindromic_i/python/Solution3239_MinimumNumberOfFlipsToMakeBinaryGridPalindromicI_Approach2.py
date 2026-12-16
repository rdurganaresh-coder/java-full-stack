# Problem: Minimum Number of Flips to Make Binary Grid Palindromic I
# Approach: Easy Python Solution
# Source: https://leetcode.com/problems/minimum-number-of-flips-to-make-binary-grid-palindromic-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI_Approach2:
    def minFlips(self, grid: List[List[int]]) -> int:
        def minFlipsToPalindrome(arr):
            flips = 0
            left, right = 0, len(arr) - 1
            while left < right:
                if arr[left] != arr[right]:
                    flips += 1
                left += 1
                right -= 1
            return flips

        m, n = len(grid), len(grid[0])
        row_flips = sum(minFlipsToPalindrome(grid[i]) for i in range(m))
        col_flips = sum(minFlipsToPalindrome([grid[i][j] for i in range(m)]) for j in range(n))

        return min(row_flips, col_flips)
