# Problem: Divide Array Into Equal Pairs
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/divide-array-into-equal-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2206_DivideArrayIntoEqualPairs_Approach1:
    def divideArray(self, nums: List[int]) -> bool:
        # Sort array to group equal elements together
        nums.sort()
        # Check consecutive pairs in sorted array
        return all(nums[i] == nums[i + 1] for i in range(0, len(nums), 2))
