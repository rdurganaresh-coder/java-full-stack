# Problem: Find the Maximum Divisibility Score
# Approach: 🌟 Simplest Solution Python3 💯🔥
# Source: https://leetcode.com/problems/find-the-maximum-divisibility-score/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2644_FindTheMaximumDivisibilityScore_Approach2:
    def maxDivScore(self, nums: List[int], divisors: List[int]) -> int:
        res = [-1, -1]
        for i in sorted(divisors):
            c = len([1 for n in nums if n % i == 0])
            if i > res[0] and c > res[1]:
                res[0], res[1] = i, c
        return res[0]
