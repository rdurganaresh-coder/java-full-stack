# Problem: Minimum Operations to Exceed Threshold Value I
# Approach: 😼 O(n) Direct Counting; Beginner Friendly; Brute Force, Sorting; Java | Python | Javascript | C++
# Source: https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3065_MinimumOperationsToExceedThresholdValueI_Approach2:
    def minOperations(self, nums, k):
        # Intuition: repeatedly remove the current smallest element until all remaining are >= k
        removed = [False] * len(nums)
        count = 0

        while True:
            minIdx = -1
            for i in range(len(nums)):
                if removed[i]:
                    continue
                if minIdx == -1 or nums[i] < nums[minIdx]:
                    minIdx = i
            if nums[minIdx] >= k:
                break
            removed[minIdx] = True
            count += 1

        return count
