# Problem: Divide an Array Into Subarrays With Minimum Cost I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/divide-an-array-into-subarrays-with-minimum-cost-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach1:
    def minimumCost(self, nums: List[int]) -> int:
        nums[1:] = sorted(nums[1:])
        return sum(nums[:3])
