# Problem: Maximum Sum With at Most K Elements
# Approach: 94% Beats - C++||Python Solution for Maximizing Grid Sum
# Source: https://leetcode.com/problems/maximum-sum-with-at-most-k-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3462_MaximumSumWithAtMostKElements_Approach1:
    def maxSum(self, grid: List[List[int]], limits: List[int], k: int) -> int:
        a = []

        # For each row in the grid
        for i in range(len(grid)):
            # Sort the row in descending order
            s = sorted(grid[i], reverse=True)

            # Select top elements based on limits
            a.extend(s[:limits[i]])

        # Sort all selected elements in ascending order
        a.sort()

        s = 0

        # Pick the largest k elements and sum them up
        for i in range(k):
            s += a.pop()

        return s
