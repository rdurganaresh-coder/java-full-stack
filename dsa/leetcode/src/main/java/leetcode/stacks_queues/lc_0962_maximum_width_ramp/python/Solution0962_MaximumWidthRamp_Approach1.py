# Problem: Maximum Width Ramp
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-width-ramp/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0962_MaximumWidthRamp_Approach1:
    def maxWidthRamp(self, nums: List[int]) -> int:
        n = len(nums)
        max_width = 0
        for i in range(n):
            for j in range(i + 1, n):
                if nums[i] <= nums[j]:
                    max_width = max(max_width, j - i)
        return max_width
