# Problem: Zero Array Transformation IV
# Approach: Python3 || 14 lines, iteration || T/S: 98% / 87%
# Source: https://leetcode.com/problems/zero-array-transformation-iv/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3489_ZeroArrayTransformationIv_Approach1:
    def minZeroArray(self, nums: List[int], queries: List[List[int]]) -> int:

        if max(nums) == 0: return 0    
        ans = -1

        for idx, num in enumerate(nums):
            cnts = {num}

            for pos, (beg, end, val) in enumerate(queries):
                if beg <= idx <= end:
                    shift = {x - val for x in cnts if x >= val}
                    cnts|= shift

                if 0 in cnts:
                    ans = max(ans, pos + 1)
                    break

            if 0 not in cnts:
                return -1

        return ans
