# Problem: Maximum Ascending Subarray Sum
# Approach: 1 pass-> 1 liner||C++ Py3 beats 100%
# Source: https://leetcode.com/problems/maximum-ascending-subarray-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1800_MaximumAscendingSubarraySum_Approach3:
    def maxAscendingSum(self, nums: List[int]) -> int:
        maxSum=Sum=nums[0]
        for x, y in pairwise(nums):
            Sum=y if y<=x else Sum+y
            maxSum=max(maxSum, Sum)
        return maxSum
