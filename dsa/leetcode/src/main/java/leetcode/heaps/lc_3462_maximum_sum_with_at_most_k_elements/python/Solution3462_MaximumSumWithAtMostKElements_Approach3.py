# Problem: Maximum Sum With at Most K Elements
# Approach: Python3 || 4 lines,  sorts || T/S: 96% / 59%
# Source: https://leetcode.com/problems/maximum-sum-with-at-most-k-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3462_MaximumSumWithAtMostKElements_Approach3:
    def maxSum(self, grid: List[List[int]], limits: List[int], k: int) -> int:

        arr = []

        for row, lim in zip(grid, limits):
            arr.extend(sorted(row, reverse = True)[:lim])

        return sum(sorted(arr, reverse = True)[:k])
