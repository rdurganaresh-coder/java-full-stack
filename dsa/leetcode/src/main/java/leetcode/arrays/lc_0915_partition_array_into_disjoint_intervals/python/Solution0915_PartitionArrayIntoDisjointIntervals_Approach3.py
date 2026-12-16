# Problem: Partition Array into Disjoint Intervals
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/partition-array-into-disjoint-intervals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0915_PartitionArrayIntoDisjointIntervals_Approach3:
    def partitionDisjoint(self, nums: List[int]) -> int:
        curr_max = nums[0]
        possible_max = nums[0]
        length = 1

        for i in range(1, len(nums)):
            if nums[i] < curr_max:
                length = i + 1
                curr_max = possible_max
            else:
                possible_max = max(possible_max, nums[i])

        return length
