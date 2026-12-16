# Problem: Maximum Subarray
# Approach: 【Video】Simple Solution
# Source: https://leetcode.com/problems/maximum-subarray/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0053_MaximumSubarray_Approach1:
    def maxSubArray(self, nums: List[int]) -> int:            
        res = nums[0]
        total = 0

        for n in nums:
            if total < 0:
                total = 0

            total += n
            res = max(res, total)

        return res
