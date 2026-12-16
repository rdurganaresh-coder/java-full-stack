# Problem: Divide an Array Into Subarrays With Minimum Cost I
# Approach: Loop->nth_element-> nsmallest 1 line|beats 100%
# Source: https://leetcode.com/problems/divide-an-array-into-subarrays-with-minimum-cost-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach3:
    def minimumCost(self, nums: List[int]) -> int:
        return nums[0]+sum(heapq.nsmallest(2, nums[1:]))
