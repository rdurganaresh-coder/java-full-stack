# Problem: Minimum Swaps to Arrange a Binary Grid
# Approach: ⭐ Understand in 2 Minutes | Count → Find → Swap | 100% Beats
# Source: https://leetcode.com/problems/minimum-swaps-to-arrange-a-binary-grid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach2:
    def minSwaps(self, grid):
        n = len(grid)
        zeros = []

        for row in grid:
            count = 0
            for j in range(n - 1, -1, -1):
                if row[j] == 0:
                    count += 1
                else:
                    break
            zeros.append(count)

        swaps = 0

        for i in range(n):
            needed = n - i - 1
            j = i
            while j < n and zeros[j] < needed:
                j += 1
            if j == n:
                return -1
            while j > i:
                zeros[j], zeros[j - 1] = zeros[j - 1], zeros[j]
                j -= 1
                swaps += 1

        return swaps
