# Problem: Count Increasing Quadruplets
# Approach: Count quadruplets function [USED MEET-IN-THE-MIDDLE, O(N**2)] - Python3
# Source: https://leetcode.com/problems/count-increasing-quadruplets/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2552_CountIncreasingQuadruplets_Approach3 :
    def countQuadruplets( self, nums : List[int] ) -> int :
        length = len(nums)
        total = 0
        less = [0] * length
        for jndex in range(length) :
            prevSmall = 0
            for kndex in range(jndex) :
                if nums[kndex] < nums[jndex] :
                    prevSmall += 1
                    total += less[kndex]
                elif nums[kndex] > nums[jndex] :
                    less[kndex] += prevSmall
        return total
