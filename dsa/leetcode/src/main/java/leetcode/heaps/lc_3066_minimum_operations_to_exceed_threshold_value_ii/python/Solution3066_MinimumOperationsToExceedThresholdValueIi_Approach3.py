# Problem: Minimum Operations to Exceed Threshold Value II
# Approach: Beats 99.59% | PriorityQueue | Solution for LeetCode#3066
# Source: https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach3(object):
    def minOperations(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: int
        """
        heapq.heapify(nums)
        res=0

        for i in range(0, len(nums)):
            x=heapq.heappop(nums)
            if x<k:
                res+=1
                y=heapq.heappop(nums)
                heapq.heappush(nums, x*2+y)
            else:
                break

        return res
