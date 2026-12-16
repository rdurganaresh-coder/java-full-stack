# Problem: Check if it is Possible to Split Array
# Approach: Easy O(n) single condition | Greedy approach
# Source: https://leetcode.com/problems/check-if-it-is-possible-to-split-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2811_CheckIfItIsPossibleToSplitArray_Approach2:
    def canSplitArray(self, nums: List[int], m: int) -> bool:
        n = len(nums)
        if n <= 2:
            return True

        for i in range(n - 1):
            if nums[i] + nums[i + 1] >= m:
                return True

        return False
