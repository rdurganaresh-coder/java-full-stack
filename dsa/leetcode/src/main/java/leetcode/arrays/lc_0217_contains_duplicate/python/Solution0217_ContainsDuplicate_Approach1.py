# Problem: Contains Duplicate
# Approach: 【Video】3 solutions with sorting, set and length
# Source: https://leetcode.com/problems/contains-duplicate/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0217_ContainsDuplicate_Approach1:
    def containsDuplicate(self, nums: List[int]) -> bool:
        nums.sort()

        for i in range(1, len(nums)):
            if nums[i] == nums[i - 1]:
                return True

        return False
