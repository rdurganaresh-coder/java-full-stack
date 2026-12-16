# Problem: Contains Duplicate II
# Approach: 【Video】2 solutions - HashMap & Set
# Source: https://leetcode.com/problems/contains-duplicate-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0219_ContainsDuplicateIi_Approach1:
    def containsNearbyDuplicate(self, nums: List[int], k: int) -> bool:
        seen = {}

        for i, val in enumerate(nums):
            if val in seen and i - seen[val] <= k:
                return True
            else:
                seen[val] = i

        return False
