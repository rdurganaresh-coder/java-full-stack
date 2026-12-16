# Problem: Removing Minimum and Maximum From Array
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/removing-minimum-and-maximum-from-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2091_RemovingMinimumAndMaximumFromArray_Approach1:
    def minimumDeletions(self, nums: List[int]) -> int:
        minidx = nums.index(min(nums))
        maxidx = nums.index(max(nums))
        l = min(minidx, maxidx)  # The smaller value in the most valuable index
        r = max(minidx, maxidx)  # The bigger value in the most valuable index
        n = len(nums)
        return min(
            r + 1, n - l, l + 1 + n - r
        )  # Calculate the minimum number of deletions in three cases
