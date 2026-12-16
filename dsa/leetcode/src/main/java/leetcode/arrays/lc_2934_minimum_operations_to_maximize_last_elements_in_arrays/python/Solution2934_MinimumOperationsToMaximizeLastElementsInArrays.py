# Problem: Minimum Operations to Maximize Last Elements in Arrays
# Approach: Easy beautiful code
# Source: https://leetcode.com/problems/minimum-operations-to-maximize-last-elements-in-arrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2934_MinimumOperationsToMaximizeLastElementsInArrays:
    def minOperations(self, nums1: List[int], nums2: List[int]) -> int:
        swap1 = 0
        swap2 = 1 # first we change last values

        for i in range(len(nums1) - 1):
            inv1 = nums1[i] > nums1[-1] or nums2[i] > nums2[-1]
            inv2 = nums1[i] > nums2[-1] or nums2[i] > nums1[-1]

            if inv1 and inv2:
                return -1

            if inv1:
                swap1 += 1
            if inv2:
                swap2 += 1

        return min(swap1, swap2)
