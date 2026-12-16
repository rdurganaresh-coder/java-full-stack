# Problem: Count Subarrays With Fixed Bounds
# Approach: Beats 100% || 📊 Count Subarrays with Fixed Bounds 📏📐
# Source: https://leetcode.com/problems/count-subarrays-with-fixed-bounds/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2444_CountSubarraysWithFixedBounds_Approach2:
    def countSubarrays(self, nums: List[int], minK: int, maxK: int) -> int:
        total = 0
        last_invalid = last_min = last_max = -1

        for i, num in enumerate(nums):
            if num < minK or num > maxK:
                last_invalid = i
            if num == minK:
                last_min = i
            if num == maxK:
                last_max = i

            valid_start = min(last_min, last_max)
            total += max(0, valid_start - last_invalid)

        return total
