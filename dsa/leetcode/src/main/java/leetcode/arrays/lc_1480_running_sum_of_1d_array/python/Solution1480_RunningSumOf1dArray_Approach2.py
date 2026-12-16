# Problem: Running Sum of 1d Array
# Approach: 😼 O(n) 3 Approaches from Worst to Best fully explained
# Source: https://leetcode.com/problems/running-sum-of-1d-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1480_RunningSumOf1dArray_Approach2:
    def runningSum(self, nums):
        # Intuition: recalculate each prefix
        n = len(nums)
        r = [0] * n

        for i in range(n):
            for j in range(i + 1):
                r[i] += nums[j]
        return r
