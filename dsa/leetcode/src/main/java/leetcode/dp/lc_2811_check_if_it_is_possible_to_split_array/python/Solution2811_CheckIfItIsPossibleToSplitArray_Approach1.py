# Problem: Check if it is Possible to Split Array
# Approach: simple solution
# Source: https://leetcode.com/problems/check-if-it-is-possible-to-split-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2811_CheckIfItIsPossibleToSplitArray_Approach1:
    def canSplitArray(self, nums: List[int], m: int) -> bool:

        if len(nums) <= 2:
            return True

        for i in range(len(nums)-1):
            if nums[i] + nums[i+1] >= m:
                return True

        return False
