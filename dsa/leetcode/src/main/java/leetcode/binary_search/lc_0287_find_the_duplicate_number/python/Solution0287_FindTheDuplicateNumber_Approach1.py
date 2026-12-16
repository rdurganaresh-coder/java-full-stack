# Problem: Find the Duplicate Number
# Approach: Interview Approach | 7 Approaches
# Source: https://leetcode.com/problems/find-the-duplicate-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0287_FindTheDuplicateNumber_Approach1:
    def findDuplicate(self, nums: List[int]) -> int:
        for i in range(len(nums)):
            ind = abs(nums[i])
            if nums[ind] < 0:
                return ind
            nums[ind] = -nums[ind]
        return -1
