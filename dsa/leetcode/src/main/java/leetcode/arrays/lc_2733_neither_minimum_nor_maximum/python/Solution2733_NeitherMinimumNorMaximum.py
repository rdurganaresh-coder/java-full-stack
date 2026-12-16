# Problem: Neither Minimum nor Maximum
# Approach: 😼 O(n) 4 Approaches; Beginner Friendly; Beats 💯%
# Source: https://leetcode.com/problems/neither-minimum-nor-maximum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2733_NeitherMinimumNorMaximum:
    def findNonMinOrMax(self, nums):
        # Intuition: check each num against every other num
        if len(nums) <= 2:
            return -1
        for i in range(len(nums)):
            isMin = True
            isMax = True
            for j in range(len(nums)):
                if nums[j] < nums[i]:
                    isMin = False
                if nums[j] > nums[i]:
                    isMax = False
            if not isMin and not isMax:
                return nums[i]
        return -1
