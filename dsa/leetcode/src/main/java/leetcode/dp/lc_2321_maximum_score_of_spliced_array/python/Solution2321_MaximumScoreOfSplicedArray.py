# Problem: Maximum Score Of Spliced Array
# Approach: Maximum Score After Subarray Swap (Kadane Optimization)
# Source: https://leetcode.com/problems/maximum-score-of-spliced-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2321_MaximumScoreOfSplicedArray:
    def maximumsSplicedArray(self, nums1: List[int], nums2: List[int]) -> int:


        res = max(sum(nums1), sum(nums2))

        gain1 = gain2 = 0
        max1 = max2 = 0

        for num1, num2 in zip(nums1, nums2):

            gain1 += num2 - num1
            gain2 += num1 - num2

            max1 = max(max1, gain1)
            max2 = max(max2, gain2)

            if gain1 < 0:
                gain1 = 0

            if gain2 < 0:
                gain2 = 0

        res = max(res, sum(nums1) + max1)
        res = max(res, sum(nums2) + max2)

        return res
