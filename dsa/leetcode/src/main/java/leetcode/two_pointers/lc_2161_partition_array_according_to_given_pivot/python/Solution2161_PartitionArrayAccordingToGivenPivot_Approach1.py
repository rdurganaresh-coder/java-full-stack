# Problem: Partition Array According to Given Pivot
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/partition-array-according-to-given-pivot/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2161_PartitionArrayAccordingToGivenPivot_Approach1:
    def pivotArray(self, nums: List[int], pivot: int) -> List[int]:
        less = []
        equal = []
        greater = []

        for num in nums:
            if num < pivot:
                less.append(num)
            elif num > pivot:
                greater.append(num)
            else:
                equal.append(num)

        less.extend(equal)
        less.extend(greater)

        return less
