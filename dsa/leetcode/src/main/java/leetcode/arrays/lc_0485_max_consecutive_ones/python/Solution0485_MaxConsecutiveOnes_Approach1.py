# Problem: Max Consecutive Ones
# Approach: 【Video】Simple counting and Sliding Window - 2 solutions
# Source: https://leetcode.com/problems/max-consecutive-ones/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0485_MaxConsecutiveOnes_Approach1:
    def findMaxConsecutiveOnes(self, nums: List[int]) -> int:
        res = 0
        count = 0

        for n in nums:
            if n == 0:
                count = 0
            else:
                count += 1

            if res < count:
                res = count

        return res
