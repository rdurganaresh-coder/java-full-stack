# Problem: Longest Strictly Increasing or Strictly Decreasing Subarray
# Approach: ✅ Keep the Streak Alive | One Pass
# Source: https://leetcode.com/problems/longest-strictly-increasing-or-strictly-decreasing-subarray/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach3:
    def longestMonotonicSubarray(self, nums: list[int]) -> int:
        best = up = down = 1
        for a, b in pairwise(nums):
            up = up + 1 if a < b else 1  # increasing streak ending at b
            down = down + 1 if a > b else 1  # decreasing streak ending at b
            best = max(best, up, down)
        return best
