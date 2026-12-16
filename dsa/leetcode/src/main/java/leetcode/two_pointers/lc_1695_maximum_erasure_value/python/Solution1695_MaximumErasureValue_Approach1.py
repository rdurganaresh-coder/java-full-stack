# Problem: Maximum Erasure Value
# Approach: Maximum Erasure Value || Beats 100% 
# Source: https://leetcode.com/problems/maximum-erasure-value/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1695_MaximumErasureValue_Approach1:
    def maximumUniqueSubarray(self, nums: List[int]) -> int:
        res = 0
        cur_sum = 0
        start = 0
        seen = set()

        for end in range(len(nums)):
            while nums[end] in seen:
                seen.remove(nums[start])
                cur_sum -= nums[start]
                start += 1

            cur_sum += nums[end]
            seen.add(nums[end])

            res = max(res, cur_sum)

        return res
