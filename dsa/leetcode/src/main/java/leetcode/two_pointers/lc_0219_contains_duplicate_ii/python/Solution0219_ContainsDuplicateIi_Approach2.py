# Problem: Contains Duplicate II
# Approach: Beginner friendly>>single loop used>>easy code
# Source: https://leetcode.com/problems/contains-duplicate-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0219_ContainsDuplicateIi_Approach2:
    def containsNearbyDuplicate(self, nums: List[int], k: int) -> bool:
        window = set()
        for i in range(len(nums)):
            if nums[i] in window:
                return True

            window.add(nums[i])

            if len(window) > k:
                window.remove(nums[i-k])

        return False
