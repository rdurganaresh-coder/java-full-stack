# Problem: Optimal Division
# Approach: Optimal Division — Greedy Expression Construction & Mathematical Optimization.
# Source: https://leetcode.com/problems/optimal-division/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0553_OptimalDivision:
    def optimalDivision(self, nums: List[int]) -> str:
        n = len(nums)
        if n == 1:
            return str(nums[0])
        elif n == 2:
            return f"{nums[0]}/{nums[1]}"
        else:
            return f"{nums[0]}/({'/'.join(map(str, nums[1:]))})"
