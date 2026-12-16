# Problem: Find the Maximum Factor Score of Array
# Approach: Easiest Solution || Python || 
# Source: https://leetcode.com/problems/find-the-maximum-factor-score-of-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import math
from functools import reduce

class Solution3334_FindTheMaximumFactorScoreOfArray_Approach2:
    def maxScore(self, nums: list[int]) -> int:
        if len(nums) == 1:
            return nums[0] * nums[0]
        if len(nums) == 0:
            return 0

        max_score = reduce(math.lcm, nums) * reduce(math.gcd, nums)
        lcm = gcd = 1

        for i in range(len(nums)):
            lcm = reduce(math.lcm, nums[:i] + nums[i+1:])
            gcd = reduce(math.gcd, nums[:i] + nums[i+1:])

            if lcm * gcd > max_score:
                max_score = lcm * gcd

        return max_score
