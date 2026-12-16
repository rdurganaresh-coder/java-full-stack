# Problem: Find Pivot Index
# Approach: 【Video】Calculate left total and right total
# Source: https://leetcode.com/problems/find-pivot-index/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0724_FindPivotIndex_Approach1:
    def pivotIndex(self, nums: List[int]) -> int:
        total = sum(nums)
        left_total = 0

        for i in range(len(nums)):
            right_total = total - left_total - nums[i]

            if right_total == left_total:
                return i

            left_total += nums[i]

        return -1
